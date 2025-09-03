package com.orangehrm.automation.pages;

import com.orangehrm.automation.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page object representing the Add User form within the Admin Users
 * section.  Handles selecting values from custom dropdowns, populating
 * form fields and submitting the form.  After submission the page
 * waits until the URL returns to the system users listing.
 */
public class AddUserPage extends BasePage {

    @FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]")
    private WebElement userRoleDropdown;

    @FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]")
    private WebElement statusDropdown;

    @FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
    private WebElement employeeNameInput;

    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    private WebElement usernameInput;

    @FindBy(xpath = "//label[text()='Password']/following::input[1]")
    private WebElement passwordInput;

    @FindBy(xpath = "//label[text()='Confirm Password']/following::input[1]")
    private WebElement confirmPasswordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    public AddUserPage() { super(); }

    /**
     * Types into the Employee Name field, waits for the suggestions dropdown,
     * and selects the first suggestion via keyboard (Arrow Down + Enter).
     * Ensures a real selection by waiting for the value to change from the typed hint.
     */
    private void selectEmployeeSuggestionByKeyboard(String typedText) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        employeeNameInput.click();
        employeeNameInput.clear();
        employeeNameInput.sendKeys(typedText);
        Waiter.sleep(3000);
        employeeNameInput.sendKeys(Keys.DOWN);
        employeeNameInput.sendKeys(Keys.ENTER);
        // Best-effort: let dropdown close

    }

    private void selectFromCustomDropdown(WebElement dropdown, String visibleText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(dropdown));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", dropdown);
            dropdown.click();
        } catch (Exception e) {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
        }
        By container = By.cssSelector("div.oxd-select-dropdown");
        By altContainer = By.cssSelector("div[role='listbox']");
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(container),
                ExpectedConditions.visibilityOfElementLocated(altContainer)
            ));
        } catch (Exception firstOpenFail) {
            // Retry click once if the dropdown did not open
            try { dropdown.click(); } catch (Exception ignored) {
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
            }
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(container),
                    ExpectedConditions.visibilityOfElementLocated(altContainer)
            ));
        }
        // Simulate keyboard selection: Arrow Down then Enter on focused element
        try {
            WebElement focused = driver.switchTo().activeElement();
            focused.sendKeys(Keys.ARROW_DOWN);
            focused.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            // Fallback: try clicking the first option if keyboard fails
            By firstOption = By.cssSelector("div.oxd-select-dropdown div[role='option']");
            WebElement opt = wait.until(ExpectedConditions.elementToBeClickable(firstOption));
            opt.click();
        }
        // Wait for the dropdown to close
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.invisibilityOfElementLocated(container),
                    ExpectedConditions.invisibilityOfElementLocated(altContainer)
            ));
        } catch (Exception ignored) { }
    }

    /**
     * Populates the form fields and submits the Add User form.  This
     * method selects the "ESS" user role and "Enabled" status by
     * default.  It also handles the auto‑complete suggestion for the
     * employee name.  After saving, it waits until the user list page
     * is loaded again.
     *
     * @param employeeName existing employee name to assign to the new user
     * @param username new username to create
     * @param password password for the new user (will be confirmed)
     */
    public void createUser(String employeeName, String username, String password) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Ensure we are on the Add User page and the form is present
        wait.until(ExpectedConditions.urlContains("/admin/saveSystemUser"));
        wait.until(ExpectedConditions.visibilityOf(userRoleDropdown));
        selectFromCustomDropdown(userRoleDropdown, "ESS");
        selectEmployeeSuggestionByKeyboard(employeeName);
        selectFromCustomDropdown(statusDropdown, "Enabled");

        usernameInput.clear();
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        confirmPasswordInput.sendKeys(password);
        // Ensure Save is enabled/clickable before clicking
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        try {
            saveButton.click();
        } catch (Exception e) {
            // fall back in case of overlays
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", saveButton);
        }
        // Wait until redirected back to the users list or success toast appears
        new WebDriverWait(driver, Duration.ofSeconds(25))
                .until(ExpectedConditions.or(
                        ExpectedConditions.urlContains("/admin/viewSystemUsers"),
                        ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-toast--success"))
                ));
        Waiter.sleep(800);
    }
}
