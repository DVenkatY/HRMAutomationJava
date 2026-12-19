package com.orange.automation.base;

import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterClass;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.orange.automation.utilities.ConfigReader;
import com.orange.automation.utilities.DriverFactory;
import com.orange.automation.utilities.SoftAssertion;
import com.orange.automation.utilities.CsvDataReader;
import com.orange.automation.pages.LoginPage;
import com.orange.automation.pages.HomePage;
import com.orange.automation.pages.PIMPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Supplies shared browser, page-object, configuration, and reporting lifecycle
 * management for test classes.
 */
public class Base {

    private  Logger logger = LogManager.getLogger(Base.class);

    /** Reads application configuration values from properties files. */
    public ConfigReader configReader=new ConfigReader();
    /** Stores parameters supplied by the TestNG suite. */
    public static Map<String, String> suiteParams = new HashMap<>();
    /** Stores values loaded from the selected configuration file. */
    public static Map<String, String> configData = new HashMap<>();
    /** Creates the browser driver used by the test suite. */
    public DriverFactory driverFactory=new DriverFactory();
    /** Provides login-page actions. */
    public LoginPage loginPage;
    /** Provides application-header actions. */
    public HomePage homePage;
    /** Provides PIM employee-management actions. */
    public PIMPage pimPage;
    /** Represents the active Selenium browser session. */
    public RemoteWebDriver driver;
    /** Stores the shared ExtentReports instance. */
    public ExtentReports extentReports;
    /** Stores the ExtentReports entry for the current test method. */
    public ExtentTest extentTest;
    /** Provides soft assertions with access to the active browser and report entry. */
    public SoftAssertion softAssertion = new SoftAssertion();
    /** Test-data values selected for the active test method from testdata.csv. */
    public Map<String, String> testData = new HashMap<>();
    /** Reads test-data rows keyed by test method name. */
    private final CsvDataReader csvDataReader = new CsvDataReader();


    /**
     * Creates a base instance for TestNG-managed tests.
     * TestNG uses this constructor when it creates the test class itself.
     */
    public Base() {
    }

    /**
     * Creates a base instance that reuses a browser session created elsewhere.
     *
     * @param driver existing Selenium browser driver to use for page interactions
     */
    public Base(RemoteWebDriver driver) {
        this.driver=driver;
    }

    /**
     * Creates the shared ExtentReports reporter and configures the HTML report.
     * The report is written to the project's {@code extent-reports} directory.
     * Invoked by TestNG once before the test suite starts.
     */
    @BeforeSuite(alwaysRun = true)
    public void initializeExtentReports() {
        File reportDirectory = new File(System.getProperty("user.dir"), "extent-reports");
        if (!reportDirectory.exists() && !reportDirectory.mkdirs()) {
            throw new RuntimeException("Unable to create ExtentReports directory: " + reportDirectory.getAbsolutePath());
        }
        String reportPath = new File(reportDirectory, "ExtentReport.html").getAbsolutePath();
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setReportName("HRM Automation Test Report");
        sparkReporter.config().setDocumentTitle("HRM Automation Results");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);
    }

    /**
     * Loads TestNG suite parameters and application configuration, creates the
     * browser and page objects, and navigates to the configured application URL.
     * Invoked by TestNG before each XML {@code <test>} block.
     *
     * @param testContext TestNG context containing the current XML test and its parameters
     */
    @BeforeTest(alwaysRun = true)
    public void initSetup(ITestContext testContext){
        try{
            logger.info("Initializing test setup...");
            suiteParams=testContext.getCurrentXmlTest().getAllParameters();
            driver=driverFactory.getDriver(suiteParams.get("browser"));
            loginPage=new LoginPage(driver);
            homePage=new HomePage(driver);
            pimPage=new PIMPage(driver);
            String configFileName = System.getProperty("configFileName", suiteParams.get("configFileName"));
            if(configFileName.equalsIgnoreCase("config")){
                String configFilePath=System.getProperty("user.dir")+File.separator+suiteParams.get("configFileName")+".properties";
                configData=configReader.readProperties(configFilePath);
            }
           driver.get(configData.get("url"));
           logger.info("Test setup completed successfully.");
        } catch (Exception e) {
            logger.error("Error during test setup: " + e.getMessage(), e);
            throw e; // Rethrow the exception to fail the test setup
        }
    }

    /**
     * Signs in to the application using credentials loaded during setup.
     * Invoked once before the test methods in each test class.
     */
    @BeforeClass 
    public void beforeClass(){
        try{
            logger.info("Starting login process...");
            boolean loginSuccess = loginPage.login(configData.get("username"), configData.get("password"));
            if (!loginSuccess) {
                throw new RuntimeException("Login failed. Please check the credentials or the application state.");
            }
            logger.info("Login successful.");
        } catch (Exception e) {
            logger.error("Error during login: " + e.getMessage(), e);
            throw e; // Rethrow the exception to fail the test setup
        }
    }

    /**
     * Creates a report entry for the upcoming test method and connects the
     * soft-assertion helper to the current driver and report entry.
     *
     * @param method reflected TestNG test method whose name labels the report entry
     */
    @BeforeMethod 
    public void beforeMethod(Method method){
       logger.info("Starting test method: " + method.getName());
       extentTest = extentReports.createTest(method.getName());
       softAssertion.setDriver(driver);
       softAssertion.setExtentTest(extentTest);
       try {
           testData = csvDataReader.readDataByMethodName(method.getName());
       } catch (Exception e) {
           logger.error("Unable to load test data for method: " + method.getName(), e);
           throw new RuntimeException("Unable to load test data for method: " + method.getName(), e);
       }
    }

    /**
     * TestNG teardown hook invoked after each test method.
     * Currently performs no actions; per-method cleanup can be added here.
     */
    @AfterMethod 
    public void afterMethod(){
        
    }

    /**
     * Signs out of the application after the test methods in the current class
     * have completed.
     */
    @AfterClass 
    public void afterClass(){
        try{
            logger.info("Starting logout process...");
            boolean logoutSuccess = homePage.logout();
            if (!logoutSuccess) {
                throw new RuntimeException("Logout failed. Please check the application state.");
            }
            logger.info("Logout successful.");
        } catch (Exception e) {
            logger.error("Error during logout: " + e.getMessage(), e);
            throw e; // Rethrow the exception to fail the test teardown
        }
    }
   
    /**
     * Writes pending report data to the HTML report and closes the browser
     * session after the suite completes.
     */
    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        try{
            if (extentReports != null) {
                extentReports.flush();
                logger.info("Extent report generated successfully.");
            }
            logger.info("Closing the browser...");
            if (driver != null) {
                driver.quit();
                logger.info("Browser closed successfully.");
            } else {
                logger.warn("Driver is null. No browser to close.");
            }
        } catch (Exception e) {
            logger.error("Error while closing the browser: " + e.getMessage(), e);
        } 
    }
}
