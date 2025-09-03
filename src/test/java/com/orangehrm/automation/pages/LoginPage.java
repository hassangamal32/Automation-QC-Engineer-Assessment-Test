package com.orangehrm.automation.pages;

import com.orangehrm.automation.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page object for the OrangeHRM login screen.  Provides methods for
 * navigation to the base URL and for entering credentials.  After
 * login the page waits until either the dashboard URL or the side
 * navigation is present to ensure the subsequent steps interact with
 * a stable state.
 */
public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    /**
     * Navigates to the login page and waits for the username field to be
     * visible.  Call this before attempting to interact with the page.
     *
     * @param baseUrl the URL of the OrangeHRM application
     */
    public void open(String baseUrl) {
        driver.get(baseUrl);
        Waiter.waitForVisible(driver, usernameInput, 15);
    }

    /**
     * Submits the login form using the provided credentials.  This
     * method waits until navigation completes by checking for either a
     * URL change containing "/dashboard" or the presence of the side
     * navigation element.  It does not verify success; callers should
     * perform assertions where appropriate.
     *
     * @param username username text
     * @param password password text
     */
    public void login(String username, String password) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
        passwordInput.clear();
        passwordInput.sendKeys(password);
        loginButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.or(
                        ExpectedConditions.urlContains("/dashboard"),
                        ExpectedConditions.presenceOfElementLocated(By.cssSelector("aside"))
                ));
    }
}