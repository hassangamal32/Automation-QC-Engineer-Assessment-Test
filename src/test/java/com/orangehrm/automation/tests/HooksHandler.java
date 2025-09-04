package com.orangehrm.automation.tests;

import com.orangehrm.automation.browser.Browser;
import com.orangehrm.automation.driver.WebDriverHandler;
import com.orangehrm.automation.properties.ReadPropertiesFile;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;


public class HooksHandler extends BaseTest {

    @Before(value = "@orangehrm", order = 1)
    public void setUp() throws IOException {
        webDriverHandler = WebDriverHandler.getInstance();
        webDriverHandler.resetCache();
        webDriverHandler.maximizeWindow();
        browser = new Browser();
        String env = System.getProperty("ENVIRONMENT", "Production");
        if (env.equalsIgnoreCase("Production")) {
            properties = ReadPropertiesFile.loadProductionProperties();
        } else {
            properties = ReadPropertiesFile.loadStagingProperties();
        }
        String baseUrl = properties.getProperty("baseUrl");
        if (baseUrl != null) {
            browser.open(baseUrl);
        }
    }


    @After(value = "@orangehrm", order = 0)
    public void tearDown() {
        if (webDriverHandler != null) {
            webDriverHandler.resetCache();
        }
        WebDriverHandler.close();
    }
}