package com.orangehrm.automation.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


public class WebDriverHandler {

    private static WebDriverHandler webDriverHandler;
    private static WebDriver driver;

    private WebDriverHandler() {
        // private constructor to enforce singleton
    }


    public static synchronized WebDriverHandler getInstance() {
        if (webDriverHandler == null) {
            webDriverHandler = new WebDriverHandler();
            webDriverHandler.initializeDriver();
        }
        return webDriverHandler;
    }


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


    public static WebDriver getDriver() {
        if (driver == null) {
            // ensure driver initialised if called directly without getInstance
            WebDriverHandler.getInstance();
        }
        return driver;
    }


    public void navigateTo(String url) {
        getDriver().navigate().to(url);
    }


    public void resetCache() {
        try {
            getDriver().manage().deleteAllCookies();
        } catch (Exception ignored) {
        }
    }


    public void maximizeWindow() {
        try {
            getDriver().manage().window().maximize();
        } catch (Exception ignored) {
        }
    }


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