package com.orangehrm.automation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AdminUsersPage extends BasePage {

    private final By addButton        = By.xpath("//button[.//i[contains(@class,'bi-plus')] or .//span[normalize-space()='Add']]");
    private final By searchButton     = By.xpath("//button[normalize-space()='Search']");
    private final By resetButton      = By.xpath("//button[.//span[normalize-space()='Reset']]");
    private final By usernameInput    = By.xpath("//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By recordsHeader    = By.xpath("//span[contains(normalize-space(.),'Records Found') or contains(normalize-space(.),'Record Found')]");
    private final By tableBody        = By.cssSelector(".oxd-table-body");
    private final By noRecordsBanner  = By.xpath("//span[contains(normalize-space(),'No Records Found')]");
    private final By confirmDeleteBtn = By.xpath("//button[normalize-space()='Yes, Delete']");
    private By rowByExactUsername(String username) {
        return By.xpath("//div[contains(@class,'oxd-table-card')]//div[normalize-space()='" + username + "']");
    }
    private By rowCardByUsername(String username) {
        return By.xpath("//div[contains(@class,'oxd-table-card')][.//div[normalize-space()='" + username + "']]");
    }
    private By deleteBtnWithinRow() {
        return By.xpath(".//button[.//i[contains(@class,'bi-trash')]]");
    }


    public AdminUsersPage() {
        super();
    }


    private WebDriverWait waitShort() { return new WebDriverWait(driver, Duration.ofSeconds(5)); }
    private WebDriverWait waitMed()   { return new WebDriverWait(driver, Duration.ofSeconds(10)); }
    private WebDriverWait waitLong()  { return new WebDriverWait(driver, Duration.ofSeconds(15)); }

    private void waitTableSettled() {
        waitMed().until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(tableBody),
                ExpectedConditions.presenceOfElementLocated(noRecordsBanner)
        ));
    }

    public void clickAddUser() {
        waitMed().until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void searchByUsername(String username) {
        WebElement input = waitMed().until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.DELETE);
        input.sendKeys(username);
        waitMed().until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        waitTableSettled();
    }

    public boolean isUserPresent(String username) {
        waitTableSettled();
        return !driver.findElements(rowByExactUsername(username)).isEmpty();
    }

    public void deleteUser(String username) {
        waitTableSettled();
        WebElement row = waitLong().until(ExpectedConditions.presenceOfElementLocated(rowCardByUsername(username)));
        row.findElement(deleteBtnWithinRow()).click();
        waitMed().until(ExpectedConditions.elementToBeClickable(confirmDeleteBtn)).click();
        waitLong().until(ExpectedConditions.invisibilityOfElementLocated(rowCardByUsername(username)));
        waitTableSettled();
        WebElement input = waitMed().until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.DELETE);
        waitMed().until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public int getRecordsCount() {
        String text = waitShort().until(ExpectedConditions.visibilityOfElementLocated(recordsHeader)).getText();
        Matcher m = Pattern.compile("\\d+").matcher(text);
        return m.find() ? Integer.parseInt(m.group()) : 0;
    }

    public void assertCountDelta(int before, int after, int expectedDelta) {
        int actual = after - before;
        if (actual != expectedDelta) {
            throw new AssertionError(
                    String.format("Expected records delta %d but was %d (before=%d, after=%d)",
                            expectedDelta, actual, before, after));
        }
    }
}
