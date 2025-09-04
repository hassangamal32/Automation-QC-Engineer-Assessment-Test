package com.orangehrm.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class Sidebar extends BasePage {

    public Sidebar() { super(); }


    public void clickAdmin() {
        By adminLocator = By.xpath("//a[contains(@href, '/web/index.php/admin/viewAdminModule')]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement adminLink = wait.until(ExpectedConditions.elementToBeClickable(adminLocator));
        try {
            adminLink.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", adminLink);
        }
    }
}