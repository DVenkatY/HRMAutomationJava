package com.orange.automation.pages;

import org.openqa.selenium.remote.RemoteWebDriver;
import com.orange.automation.utilities.ActionEngine;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Provides header-menu actions for the OrangeHRM application. */
public class HomePage extends ActionEngine {

    private static Logger logger = LogManager.getLogger(HomePage.class);

    /**
     * Creates a home page object connected to the active browser session.
     *
     * @param driver Selenium driver used for header interactions
     */
    public HomePage(RemoteWebDriver driver) {
        super(driver);
    }

    /**
     * Opens the profile menu in the application header.
     *
     * @return {@code true} if the profile menu image was clicked; otherwise {@code false}
     */
    public boolean clickProfileMenu() {
        try{
            logger.info("Clicking on profile menu.");
            return clickImage("profile picture");
        } catch (Exception e) {
            logger.error("Error occurred while clicking profile menu: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Clicks the Logout link in the currently open profile menu.
     *
     * @return {@code true} if the link was clicked; otherwise {@code false}
     */
    public boolean clickLogout() {
        try{
            logger.info("Clicking on logout");
            return clickLink("Logout");
        }catch (Exception e) {
            logger.error("Error occurred while clicking logout: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Logs out by opening the profile menu and then clicking its Logout link.
     *
     * @return {@code true} if both actions succeed; otherwise {@code false}
     */
    public boolean logout() {
        try{
            boolean isProfileMenuClicked = clickProfileMenu();
            boolean isLogoutClicked = clickLogout();
            if (isProfileMenuClicked && isLogoutClicked) {
                logger.info("Logout process completed successfully.");
                return true;
            } else {
                logger.error("Logout process failed.");
            }
        } catch (Exception e) {
            logger.error("Error occurred during logout process: " + e.getMessage(), e);
            
        }
        return false;
    }


}
