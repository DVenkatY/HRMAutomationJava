package com.orange.automation.utilities;

import org.testng.asserts.SoftAssert;
import org.testng.asserts.IAssert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentTest;

import java.time.Duration;


public class SoftAssertion extends SoftAssert {
    private static Logger logger = LogManager.getLogger(SoftAssertion.class);
    private static final Duration PAGE_LOAD_TIMEOUT = Duration.ofSeconds(30);
    private RemoteWebDriver driver;
    private ExtentTest extentTest;

    /**
     * Creates a soft-assertion helper without an initially configured driver or report.
     * Use the setters before assertions that need screenshots or ExtentReports logging.
     */
    public SoftAssertion() {
    }

    /**
     * Creates a soft-assertion helper connected to a browser and report entry.
     *
     * @param driver browser driver used for page-load checks and screenshots
     * @param extentTest ExtentReports entry that receives assertion results
     */
    public SoftAssertion(RemoteWebDriver driver, ExtentTest extentTest) {
        this.driver = driver;
        this.extentTest = extentTest;
    }

    /**
     * Sets the browser driver used by screenshot and page-load operations.
     *
     * @param driver active Selenium browser driver
     */
    public void setDriver(RemoteWebDriver driver) {
        this.driver = driver;
    }

    /**
     * Sets the ExtentReports entry used to record assertion outcomes.
     *
     * @param extentTest report entry for the current test method
     */
    public void setExtentTest(ExtentTest extentTest) {
        this.extentTest = extentTest;
    }

    /**
     * Waits for the page to finish loading and captures a screenshot as Base64 data.
     *
     * @param screenshotDriver browser driver from which to capture the screenshot
     * @return screenshot image data encoded as Base64
     * @throws IllegalStateException if the supplied driver does not support screenshots
     */
    public String captureBase64(RemoteWebDriver screenshotDriver) {
        waitForPageLoad();
        if (!(screenshotDriver instanceof TakesScreenshot)) {
            throw new IllegalStateException("WebDriver does not support screenshot capture.");
        }
        return ((TakesScreenshot) screenshotDriver).getScreenshotAs(OutputType.BASE64);
    }

    /** Waits until the configured browser reports that its document is fully loaded. */
    private void waitForPageLoad() {
        WebDriverWait wait = new WebDriverWait(driver, PAGE_LOAD_TIMEOUT);
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState")
                .toString()
                .equals("complete"));
                wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState"));
    }
    
    /**
     * Records a failed soft assertion in ExtentReports and attaches a screenshot
     * when the configured driver supports screenshot capture.
     *
     * @param assertCommand assertion containing the message, actual value, and expected value
     * @param ex assertion error describing the failure
     */
    @Override
    public void onAssertFailure(IAssert<?> assertCommand, AssertionError ex) {
        try {
            String message = assertCommand.getMessage() + "<br/> "
                    + assertCommand.getActual() + "<br/> "
                    + assertCommand.getExpected();

            if (extentTest == null) {
                logger.error("Unable to log soft assertion failure to ExtentReports: extentTest is not initialized.");
                return;
            }
            if (driver instanceof TakesScreenshot) {
                //waitForPageLoad();
                String screenshotBase64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                extentTest.fail(message,
                        MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
            } else {
                extentTest.fail(message);
                logger.warn("Unable to capture screenshot: WebDriver does not support TakesScreenshot.");
            }
        } catch (Exception e) {
            logger.error("Error occurred while logging assertion failure: " + e.getMessage(), e);
        }
    }

    /**
     * Records a successful soft assertion in ExtentReports.
     *
     * @param assertCommand assertion containing the message and actual value
     */
    @Override
    public void onAssertSuccess(IAssert<?> assertCommand) {
        try {
            String message = assertCommand.getMessage() + "<br/> "
                    + assertCommand.getActual();
            if (extentTest == null) {
                logger.error("Unable to log soft assertion success to ExtentReports: extentTest is not initialized.");
                return;
            }
            if (driver instanceof TakesScreenshot) {
                //waitForPageLoad();
                String screenshotBase64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                extentTest.pass(message,
                        MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
            } else {
                extentTest.pass(message);
            }
        } catch (Exception e) {
            logger.error("Error occurred while logging assertion success: " + e.getMessage(), e);
        }
    }
}
