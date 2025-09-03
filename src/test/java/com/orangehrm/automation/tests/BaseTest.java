package com.orangehrm.automation.tests;

import com.orangehrm.automation.browser.Browser;
import com.orangehrm.automation.driver.WebDriverHandler;
import java.util.Properties;

/**
 * Shared test context for Cucumber step definitions and hooks.  It stores
 * references to the WebDriver handler, the browser abstraction and the
 * currently loaded environment properties.  This class is intentionally
 * simple: state is held in static fields to allow easy access from
 * anywhere in the test code.  Only the HooksHandler should mutate
 * these fields.
 */
public abstract class BaseTest {

    protected static WebDriverHandler webDriverHandler;
    public static Browser browser;
    public static Properties properties;
}