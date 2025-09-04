package com.orangehrm.automation.pages;

import com.orangehrm.automation.driver.WebDriverHandler;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


public abstract class BasePage {
    protected WebDriver driver;

    public BasePage() {
        this.driver = WebDriverHandler.getDriver();
        PageFactory.initElements(driver, this);
    }


    public String getTitle() {
        return driver.getTitle();
    }
}