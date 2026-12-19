package com.orange.automation.utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import com.orange.automation.base.Base;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Provides reusable Selenium waits and element actions for page objects. */
public class ActionEngine extends Base{
   
    private static Logger logger = LogManager.getLogger(ActionEngine.class);

    /**
     * Creates an action engine that performs browser actions through an existing session.
     *
     * @param driver Selenium driver used to locate and interact with page elements
     */
    public ActionEngine(RemoteWebDriver driver) {
        super(driver);
    }

    /**
     * Waits up to 60 seconds for an XPath-selected element to become clickable.
     *
     * @param locator XPath expression identifying the target element
     * @return {@code true} when the element becomes clickable; otherwise {@code false}
     */
    public boolean waitUntilClickable(String locator) {
        // Implementation for waiting until an element is clickable
        try{
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator)));
            logger.info("Element is clickable: " + locator);
            return true;
        }catch(Exception e){
            logger.error("Element not clickable: " + locator, e);
        }
        return false;
    }

    /**
     * Replaces the value in an input located relative to its visible label.
     *
     * @param elementName exact visible label text used to locate the input
     * @param value text to enter in the input
     * @return {@code true} when the text is entered; otherwise {@code false}
     */
    public boolean setText1(String elementName, String value) {
        // Implementation for setting text in an input field
        String locator = "//label[text()='" + elementName + "']/../following-sibling::div//input"; // Assuming elementName is the name attribute for simplicity
        try{
            if(waitUntilClickable(locator)){
                Thread.sleep(5000); // Optional: wait for a short duration to ensure the input is ready
                driver.findElement(By.xpath(locator)).clear();
                Thread.sleep(5000);
                driver.findElement(By.xpath(locator)).sendKeys(value);
                logger.info("Text set successfully for locator: " + elementName);
                return true;
            }else{
                logger.error("Element not clickable for setting text: " + elementName);
            }
        }catch(Exception e){
            logger.error("Error occurred while setting text: " + elementName, e);
        }
        return false;
    }

    /**
     * Replaces the value in an input located by its placeholder text.
     *
     * @param elementName exact placeholder text used to locate the input
     * @param value text to enter in the input
     * @return {@code true} when the text is entered; otherwise {@code false}
     */
    public boolean setText2(String elementName, String value) {
        // Implementation for setting text in an input field
        String locator = "//input[@placeholder='" + elementName + "']"; // Assuming elementName is the name attribute for simplicity
        try{
            if(waitUntilClickable(locator)){
                driver.findElement(By.xpath(locator)).clear();
                driver.findElement(By.xpath(locator)).sendKeys(value);
                logger.info("Text set successfully for locator: " + elementName);
                return true;
            }else{
                logger.error("Element not clickable for setting text: " + elementName);
            }
        }catch(Exception e){
            logger.error("Error occurred while setting text: " + elementName, e);
        }
        return false;
    }

    /**
     * Clicks a button located by its exact visible text.
     *
     * @param elementName exact button text used to locate the button
     * @return {@code true} when the button is clicked; otherwise {@code false}
     */
    public boolean clickButton(String elementName) {
        // Implementation for clicking button
        String locator="//button[text()='" + elementName + "']";
        try{
            if(waitUntilClickable(locator)){
                driver.findElement(By.xpath(locator)).click();
                logger.info("Button clicked successfully: " + elementName);    
                return true;
            }else{
                logger.error("Element not clickable for clicking: " + elementName);
            }
        }catch(Exception e){
            logger.error("Error occurred while clicking: " + elementName, e);
        }
        return false;
    }

    /**
     * Clicks a link within a list-item top-menu entry, located by exact link text.
     *
     * @param elementName exact visible text of the menu link
     * @return {@code true} when the menu item is clicked; otherwise {@code false}
     */
    public boolean clickItemOnTopMenu(String elementName) {
        // Implementation for clicking an link
        String locator="//li//a[text()='" + elementName + "']";
        try{
            if(waitUntilClickable(locator)){
                driver.findElement(By.xpath(locator)).click();
                logger.info("Element clicked successfully: " + elementName);    
                return true;
            }else{
                logger.error("Element not clickable for clicking: " + elementName);
            }
        }catch(Exception e){
            logger.error("Error occurred while clicking: " + elementName, e);
        }
        return false;
    }

    /**
     * Clicks an image located by its {@code alt} attribute.
     *
     * @param elementName exact alt text used to locate the image
     * @return {@code true} when the image is clicked; otherwise {@code false}
     */
    public boolean clickImage(String elementName) {
        // Implementation for clicking an image
        String locator="//img[@alt='" + elementName + "']";
        try{
            if(waitUntilClickable(locator)){
                driver.findElement(By.xpath(locator)).click();
                logger.info("Element clicked successfully: " + elementName);    
                return true;
            }else{
                logger.error("Element not clickable for clicking: " + elementName);
            }
        }catch(Exception e){
            logger.error("Error occurred while clicking: " + elementName, e);
        }
        return false;
    }

    /**
     * Clicks a link located by its exact visible text.
     *
     * @param elementName exact visible text of the link
     * @return {@code true} when the link is clicked; otherwise {@code false}
     */
    public boolean clickLink(String elementName) {
        // Implementation for clicking a link
        String locator="//a[text()='" + elementName + "']";
        try{
            if(waitUntilClickable(locator)){
                driver.findElement(By.xpath(locator)).click();
                logger.info("Element clicked successfully: " + elementName);    
                return true;
            }else{
                logger.error("Element not clickable for clicking: " + elementName);
            }
        }catch(Exception e){
            logger.error("Error occurred while clicking: " + elementName, e);
        }
        return false;
    }

    /**
     * Clicks a left-navigation item using JavaScript after waiting for it to be clickable.
     *
     * @param elementName exact text of the navigation item's span
     * @return {@code true} when the menu item is clicked; otherwise {@code false}
     */
    public boolean clickItemOnLeftMenu(String elementName) {
        String locator="//li//a//span[text()='" + elementName + "']";
        try{
            if(waitUntilClickable(locator)){
                JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
                javascriptExecutor.executeScript("arguments[0].click();", driver.findElement(By.xpath(locator)));
                logger.info("Element clicked successfully: " + elementName);    
                return true;
            }else{
                logger.error("Element not clickable for clicking: " + elementName);
            }
        }catch(Exception e){
            logger.error("Error occurred while clicking: " + elementName, e);
        }
        return false;
    }

    /**
     * Captures the current browser viewport as a Base64-encoded screenshot.
     *
     * @return screenshot image data encoded as Base64
     */
    public String captureBase64() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }
}
