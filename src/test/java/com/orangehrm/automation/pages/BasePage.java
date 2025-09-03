package com.orangehrm.automation.pages;

import com.orangehrm.automation.driver.WebDriverHandler;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * Base class for all page objects.  It initialises the WebDriver
 * reference using the singleton WebDriverHandler and applies the
 * PageFactory to populate @FindBy annotated fields.  Concrete page
 * classes should extend this class and focus only on locators and
 * behaviours specific to that page.
 */
public abstract class BasePage {
    protected WebDriver driver;

    public BasePage() {
        this.driver = WebDriverHandler.getDriver();
        PageFactory.initElements(driver, this);
    }

    /**
     * Returns the current page title.  Useful for simple assertions in
     * tests.
     */
    public String getTitle() {
        return driver.getTitle();
    }
}