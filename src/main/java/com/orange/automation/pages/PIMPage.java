package com.orange.automation.pages;

import com.orange.automation.utilities.ActionEngine;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;
import java.util.Map;

/** Provides PIM employee-management actions for the OrangeHRM application. */
public class PIMPage extends ActionEngine {

    private static Logger logger = LogManager.getLogger(PIMPage.class);

    /**
     * Creates a PIM page object connected to the active browser session.
     *
     * @param driver Selenium driver used for employee-management interactions
     */
    public PIMPage(RemoteWebDriver driver) {
        super(driver);
    }  

    /**
     * Opens the PIM section from the left navigation menu.
     *
     * @return {@code true} if the menu item was clicked; otherwise {@code false}
     */
    public boolean clickPIM() {
        try{
            logger.info("Clicking on PIM menu.");
            return clickItemOnLeftMenu("PIM");
        } catch (Exception e) {
            logger.error("Error occurred while clicking PIM menu: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Opens the Add Employee page from the top menu.
     *
     * @return {@code true} if the menu item was clicked; otherwise {@code false}
     */
    public boolean clickAddEmployee() {
        try{
            logger.info("Clicking on Add Employee menu.");
            return clickItemOnTopMenu("Add Employee");
        } catch (Exception e) {
            logger.error("Error occurred while clicking Add Employee menu: " + e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Enters the employee's first name in the Add Employee form.
     *
     * @param firstName employee first name to enter
     * @return {@code true} if the name was entered; otherwise {@code false}
     */
    public boolean setFirstName(String firstName) {
        try{
            logger.info("Setting first name: " + firstName);
            return setText2("First Name", firstName);
        } catch (Exception e) {
            logger.error("Error occurred while setting first name: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Enters the employee's last name in the Add Employee form.
     *
     * @param lastName employee last name to enter
     * @return {@code true} if the name was entered; otherwise {@code false}
     */
    public boolean setLastName(String lastName) {
        try{
            logger.info("Setting last name: " + lastName);
            return setText2("Last Name", lastName);
        } catch (Exception e) {
            logger.error("Error occurred while setting last name: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Enters the employee identifier in the Add Employee form.
     *
     * @param employeeId identifier to assign to the employee
     * @return {@code true} if the identifier was entered; otherwise {@code false}
     */
    public boolean setEmployeeId(String employeeId) {
        try{
            logger.info("Setting employee ID: " + employeeId);
            return setText1("Employee Id", employeeId);
        } catch (Exception e) {
            logger.error("Error occurred while setting employee ID: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Saves the employee form.
     *
     * @return {@code true} if the Save button was clicked; otherwise {@code false}
     */
    public boolean clickSaveButton() {
        try{
            logger.info("Clicking on Save button.");
            return clickButton(" Save ");
        } catch (Exception e) {
            logger.error("Error occurred while clicking Save button: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Fills the first name, last name, and employee ID in the Add Employee form.
     * The input map must contain {@code First Name}, {@code Last Name}, and
     * {@code Employee Id} keys.
     *
     * @param employeeData map of employee field names to values
     * @return {@code true} if all three fields were entered; otherwise {@code false}
     */
    public boolean fillEmployee(Map<String, String> employeeData) {
        try{
            boolean isFirstNameSet = setFirstName(employeeData.get("First Name"));
            boolean isLastNameSet = setLastName(employeeData.get("Last Name"));
            boolean isEmployeeIdSet = setEmployeeId(employeeData.get("Employee Id"));
            if (isFirstNameSet && isLastNameSet && isEmployeeIdSet) {
                logger.info("Employee information filled successfully.");
                return true;
            } else {
                logger.warn("Failed to fill employee information. First Name set: " + isFirstNameSet + ", Last Name set: " + isLastNameSet + ", Employee ID set: " + isEmployeeIdSet);
            }
        } catch (Exception e) {
            logger.error("Error occurred during Add Employee process: " + e.getMessage(), e);
        }
        return false;
    }

    /**
     * Checks for the OrangeHRM success toast shown after an employee is saved.
     *
     * @return {@code true} if the "Successfully Saved" toast is visible
     */
    public boolean isEmployeeSavedMessageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                    "//*[normalize-space()='Successfully Saved']")));
            logger.info("Employee saved success message is displayed.");
            return true;
        } catch (Exception e) {
            logger.error("Employee saved success message was not displayed.", e);
            return false;
        }
    }

    /**
     * Checks for the OrangeHRM required-field warning for the last-name input.
     *
     * @return {@code true} if the "Required" warning is visible
     */
    public boolean isLastNameRequiredMessageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                    "//input[@name='lastName']/ancestor::div[contains(@class,'oxd-input-group')][1]//span[normalize-space()='Required']")));
            logger.info("Last name required warning is displayed.");
            return true;
        } catch (Exception e) {
            logger.error("Last name required warning was not displayed.", e);
            return false;
        }
    }
    
}
