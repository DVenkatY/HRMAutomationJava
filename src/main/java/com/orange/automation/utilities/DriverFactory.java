package com.orange.automation.utilities;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Creates and configures Selenium browser drivers. */
public class DriverFactory {
    private static Logger logger = LogManager.getLogger(DriverFactory.class);
    /** Stores the browser driver created by this factory. */
    public RemoteWebDriver driver=null;

    /**
     * Creates and configures a Selenium driver for the requested browser.
     * Currently, Chrome is the supported browser.
     *
     * @param browser browser name, currently expected to be {@code chrome}
     * @return configured Chrome driver, or {@code null} if initialization fails or
     *         the requested browser is unsupported
     */
    public RemoteWebDriver getDriver(String browser){
        try{
            if(browser.equalsIgnoreCase("chrome")){
                WebDriverManager.chromedriver().setup();
                System.setProperty("webdriver.chrome.silentOutput","true");
                ChromeOptions options=new ChromeOptions();
                HashMap<String,Object> chromePrefs=new HashMap<>();
                chromePrefs.put("profile.default_content_settings.popups",0);
                chromePrefs.put("safebrowsing.enabled", true);
                options.setExperimentalOption("prefs", chromePrefs);
                options.addArguments("--disable-features=InsecureDownloadWarning");
                options.addArguments("--safebrowsing-disable-download-protection");
                driver=new ChromeDriver(options);
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            }
            logger.info("Driver initialized successfully for browser: " + browser);
        }catch(Exception e){
            logger.error("Error occurred while initializing the driver for browser: " + browser, e);
        }
        return driver;
    }
}
