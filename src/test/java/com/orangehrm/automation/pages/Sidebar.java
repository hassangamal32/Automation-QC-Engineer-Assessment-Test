package com.orangehrm.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Represents the side navigation component present throughout the
 * OrangeHRM application.  Exposes methods to navigate to various
 * sections; currently only the Admin Users page is required for the
 * CRUD scenario.  The Admin link locator is intentionally flexible
 * (matching part of the href) to remain resilient to layout changes.
 */
public class Sidebar extends BasePage {

    public Sidebar() { super(); }

    /**
     * Clicks the Admin menu item.  Waits until the element is
     * clickable, then attempts a normal click.  If the click is
     * intercepted by an overlay, falls back to JavaScript execution.
     */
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