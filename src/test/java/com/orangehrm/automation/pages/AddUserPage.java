package com.orangehrm.automation.pages;

import com.orangehrm.automation.utils.Waiter;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AddUserPage extends BasePage {

    private final By userRoleDropdown   = By.xpath("//label[normalize-space()='User Role']//following::div[contains(@class,'oxd-select-text')][1]");
    private final By statusDropdown     = By.xpath("//label[normalize-space()='Status']//following::div[contains(@class,'oxd-select-text')][1]");
    private final By employeeNameInput  = By.xpath("//label[normalize-space()='Employee Name'] //following::input [1]");
    private final By usernameInput      = By.xpath("//label[normalize-space()='Username']//following::input [1]");
    private final By passwordInput      = By.xpath("//label[normalize-space()='Password']//following::input [1]");
    private final By confirmPassword    = By.xpath("//label[normalize-space()='Confirm Password']//following::input [1]");
    private final By saveButton         = By.xpath("//button[normalize-space()='Save']");
    private final By dropdownOption(String text) {
        return By.xpath("//div[@role='listbox']//span[normalize-space()='"+ text +"']");
    }

    public AddUserPage() { super(); }

    public void createUser(String role, String status, String employee, String username, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(dropdownOption(role))).click();

        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(dropdownOption(status))).click();

        WebElement emp = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameInput));
        emp.click();
        emp.clear();
        emp.sendKeys(employee);
        Waiter.sleep(3000);
        emp.sendKeys(Keys.DOWN);
        emp.sendKeys(Keys.ENTER);
        WebElement u = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        u.click(); u.sendKeys(Keys.chord(Keys.CONTROL, "a")); u.sendKeys(Keys.DELETE); u.sendKeys(username);

        WebElement p = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        p.click(); p.sendKeys(Keys.chord(Keys.CONTROL, "a")); p.sendKeys(Keys.DELETE); p.sendKeys(password);

        WebElement c = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPassword));
        c.click(); c.sendKeys(Keys.chord(Keys.CONTROL, "a")); c.sendKeys(Keys.DELETE); c.sendKeys(password);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(saveButton));
        }

        // wait for confirmation / list to load
        new WebDriverWait(driver, Duration.ofSeconds(25)).until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/admin/viewSystemUsers"),
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-toast--success"))
        ));
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".oxd-table-body")),
                ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(normalize-space(),'No Records Found')]"))
        ));
    }
}
