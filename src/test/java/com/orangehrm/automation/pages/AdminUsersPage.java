package com.orangehrm.automation.pages;

import com.orangehrm.automation.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class AdminUsersPage extends BasePage {

    @FindBy(css = "button.oxd-button.oxd-button--medium.oxd-button--secondary")
    private WebElement addButton;

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span")
    private WebElement recordsLabel;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    public AdminUsersPage() { super(); }


    public void waitUntilLoaded() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(addButton));
    }


    public int getRecordsCount() {
        Waiter.waitForVisible(driver, recordsLabel, 10);
        String digits = recordsLabel.getText().replaceAll("\\D+", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }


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
        By row = By.xpath("//div[@class='oxd-table-card']//div[text()='" + username + "']");
        By noData = By.xpath("//span[contains(normalize-space(),'No Records Found')]");
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.or(
                        ExpectedConditions.presenceOfElementLocated(row),
                        ExpectedConditions.presenceOfElementLocated(noData)));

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
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.invisibilityOf(row));
    }

}
