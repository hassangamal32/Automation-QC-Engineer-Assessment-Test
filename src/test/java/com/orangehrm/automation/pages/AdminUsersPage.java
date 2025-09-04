package com.orangehrm.automation.pages;

import com.orangehrm.automation.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page object encapsulating interactions with the Admin -> Users page in
 * OrangeHRM.  It allows retrieval of the current record count, adding
 * new users, searching for specific usernames and deleting users.
 */
public class AdminUsersPage extends BasePage {

    @FindBy(css = "button.oxd-button.oxd-button--medium.oxd-button--secondary")
    private WebElement addButton;

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span")
    private WebElement recordsLabel;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    public AdminUsersPage() { super(); }

    /**
     * Waits until the page is fully loaded by waiting for the Add button to
     * appear.  OrangeHRM loads this table asynchronously so tests should
     * call this before interacting with the page.
     */
    public void waitUntilLoaded() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(addButton));
    }

    /**
     * Returns the number of user records currently displayed in the table.
     * A short sleep is inserted to allow the DOM to settle after search or
     * deletion operations.
     *
     * @return the count of visible rows
     */
    public int getRecordsCount() {
        Waiter.waitForVisible(driver, recordsLabel, 10);
        String digits = recordsLabel.getText().replaceAll("\\D+", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }

    /**
     * Clicks the Add button to open the Add User form.
     */
    public void clickAdd() {
        By addBtnXpath = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[2]/div[1]/button");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addBtnXpath));
        btn.click();
        // Ensure navigation to the Add User page before interacting with its elements
        wait.until(ExpectedConditions.urlContains("/admin/saveSystemUser"));
    }


    public void searchByUsername(String username) {
        WebElement usernameField = driver.findElement(By.xpath("//label[text()='Username']/following::input[1]"));
        usernameField.clear();
        usernameField.sendKeys(username);
        searchButton.click();
        Waiter.sleep(700);
    }


    public boolean isUserPresentInTable(String username) {
        return driver.findElements(By.xpath("//div[@class='oxd-table-card']//div[contains(@class,'oxd-table-cell')]//div[text()='" + username + "']")).size() > 0;
    }


    public void deleteUser(String username) {
        WebElement row = driver.findElement(By.xpath("//div[@class='oxd-table-card']//div[text()='" + username + "']/ancestor::div[@class='oxd-table-card']"));
        WebElement deleteBtn = row.findElement(By.xpath(".//button[.//i[contains(@class,'bi-trash')]]"));
        deleteBtn.click();
        WebElement confirm = driver.findElement(By.xpath("//*[@id=\"app\"]/div[3]/div/div/div/div[3]/button[2]"));
        confirm.click();
        Waiter.sleep(1200);
    }

    /**
     * Waits for the header records span to be visible and returns its numeric value.
     * XPath provided by user request. Useful when comparing counts displayed by UI.
     *
     * @return integer parsed from the header span text; 0 if none
     */
    public int getHeaderRecordsCount() {
        By locator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span");
        WebElement span = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
        String digits = span.getText().trim().replaceAll("\\D+", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }
}
