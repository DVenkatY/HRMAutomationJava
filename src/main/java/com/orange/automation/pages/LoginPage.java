package com.orange.automation.pages;

import org.openqa.selenium.remote.RemoteWebDriver;
import com.orange.automation.utilities.ActionEngine;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Provides login-screen actions for the OrangeHRM application. */
public class LoginPage extends ActionEngine {

    private static Logger logger = LogManager.getLogger(LoginPage.class);

    /**
     * Creates a login page object connected to the active browser session.
     *
     * @param driver Selenium driver used for login form interactions
     */
    public LoginPage(RemoteWebDriver driver) {
        super(driver);
    }

    /**
     * Enters the supplied username into the login form.
     *
     * @param username account name to enter
     * @return {@code true} if the username was entered; otherwise {@code false}
     */
    public boolean enterUsername(String username) {
        try{
            if(setText2("Username", username)){
                logger.info("Username entered successfully.");
                return true;
            }
        } catch (Exception e) {
            logger.error("Error occurred while entering username: " + e.getMessage(), e);
        }
        return false;
    }

    /**
     * Enters the supplied password into the login form.
     *
     * @param password account password to enter
     * @return {@code true} if the password was entered; otherwise {@code false}
     */
    public boolean enterPassword(String password) {
        try{
            if(setText2("Password",password)){
                logger.info("Password entered successfully.");
                return true;
            }
        } catch (Exception e) {
            logger.error("Error occurred while entering password: " + e.getMessage(), e);
        }
        return false;
    }

    /**
     * Clicks the Login button on the form.
     *
     * @return {@code true} if the button was clicked; otherwise {@code false}
     */
    public boolean clickLoginButton() {
        try{
            if (clickButton(" Login ")) {
                logger.info("Login button clicked successfully.");
                return true;
            }
        } catch (Exception e) {
            logger.error("Error occurred while clicking login button: " + e.getMessage(), e);
        }
        return false;
    }

    /**
     * Enters the supplied credentials and clicks the Login button.
     * This reports whether each UI action succeeded; it does not independently
     * verify that the application accepted the credentials.
     *
     * @param username account name to enter
     * @param password account password to enter
     * @return {@code true} if both fields were entered and the button was clicked;
     *         otherwise {@code false}
     */
    public boolean login(String username, String password) {
        try{
            boolean isUsernameEntered = enterUsername(username);
            boolean isPasswordEntered = enterPassword(password);
            boolean isLoginClicked = clickLoginButton();
            if (isUsernameEntered && isPasswordEntered && isLoginClicked) {
                logger.info("Login process completed successfully.");
                return true;
            } else {
                logger.warn("Login process failed. Username entered: " + isUsernameEntered + ", Password entered: " + isPasswordEntered + ", Login button clicked: " + isLoginClicked);
            }
        }catch (Exception e) {
            logger.error("Error occurred during login process: " + e.getMessage(), e);
        }
        return false;
    }
}
