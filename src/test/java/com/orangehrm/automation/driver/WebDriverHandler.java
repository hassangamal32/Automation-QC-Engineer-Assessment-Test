package com.orangehrm.automation.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

/**
 * Centralises the lifecycle of the WebDriver instance.  This class
 * implements a lazy singleton pattern so that the first call to
 * {@link #getInstance()} creates the underlying driver based on a
 * system property.  Subsequent calls return the same instance
 * allowing tests to share a single browser session when appropriate.
 */
public class WebDriverHandler {

    private static WebDriverHandler webDriverHandler;
    private static WebDriver driver;

    private WebDriverHandler() {
        // private constructor to enforce singleton
    }

    /**
     * Returns the singleton instance of this handler.  If no instance
     * exists, it will be created along with the underlying WebDriver.
     *
     * @return a non‑null WebDriverHandler
     */
    public static synchronized WebDriverHandler getInstance() {
        if (webDriverHandler == null) {
            webDriverHandler = new WebDriverHandler();
            webDriverHandler.initializeDriver();
        }
        return webDriverHandler;
    }

    /**
     * Creates the WebDriver based on the BROWSER system property.  The
     * default is Chrome if the property is unspecified.  This method
     * relies on WebDriverManager to download and configure the driver
     * binaries automatically.  Additional browser options may be added
     * here as needed.
     */
    private void initializeDriver() {
        String browser = System.getProperty("BROWSER", "chrome");
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            // ignore any unexpected alerts to avoid test interruptions
            options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    /**
     * Returns the underlying WebDriver instance.  Callers should
     * retrieve the driver through this method rather than storing
     * references to guarantee that the same instance is reused
     * consistently.
     *
     * @return a non‑null WebDriver
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            // ensure driver initialised if called directly without getInstance
            WebDriverHandler.getInstance();
        }
        return driver;
    }

    /**
     * Navigates the browser to the given URL.  This helper allows
     * clients to navigate without directly interacting with the
     * underlying WebDriver.
     *
     * @param url fully qualified URL to navigate to
     */
    public void navigateTo(String url) {
        getDriver().navigate().to(url);
    }

    /**
     * Deletes all cookies from the current session.  Useful for
     * cleaning up between scenarios or after tests to ensure a clean
     * state on the next run.
     */
    public void resetCache() {
        try {
            getDriver().manage().deleteAllCookies();
        } catch (Exception ignored) {
        }
    }

    /**
     * Maximizes the browser window.  Called during setup to ensure
     * consistent layouts on desktop screens.
     */
    public void maximizeWindow() {
        try {
            getDriver().manage().window().maximize();
        } catch (Exception ignored) {
        }
    }

    /**
     * Closes the WebDriver and resets the singleton instance so that
     * subsequent tests will create a fresh browser.  Always call this
     * in an @After hook to avoid leaking browser processes.
     */
    public static void close() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
                webDriverHandler = null;
            }
        }
    }
}