package com.orangehrm.automation.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Collection of helper methods for explicit and implicit waiting.  While
 * Selenium implicitly waits can lead to unexpected timing issues,
 * explicit waits give more deterministic control over when tests
 * continue.  Use these helpers to wait for conditions such as element
 * visibility rather than relying on Thread.sleep().
 */
public final class Waiter {

    private Waiter() { }

    /**
     * Waits until the given element is visible on the page.  Useful
     * immediately after navigation when elements may not have been
     * rendered yet.
     *
     * @param driver the active WebDriver
     * @param element the WebElement to wait for
     * @param seconds timeout in seconds
     */
    public static void waitForVisible(WebDriver driver, WebElement element, int seconds) {
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Convenience method to pause execution for a number of milliseconds.  This
     * should only be used in places where a minimal delay is necessary
     * (for example waiting for a tooltip to disappear) and cannot be
     * replaced by a more robust wait condition.
     *
     * @param millis number of milliseconds to sleep
     */
    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {
        }
    }
}