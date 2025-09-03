package com.orangehrm.automation.browser;

import com.orangehrm.automation.platform.OrangeHRMWebsite;
import com.orangehrm.automation.driver.WebDriverHandler;

/**
 * High level browser abstraction used throughout the tests.  It
 * aggregates all page objects into a single site representation so
 * that callers can navigate the application without instantiating
 * pages manually.  The browser also exposes a helper method to
 * navigate to the base URL for the current environment.
 */
public class Browser {

    private final WebDriverHandler driverHandler = WebDriverHandler.getInstance();
    public OrangeHRMWebsite orangeHRMWebsite;

    public Browser() {
        orangeHRMWebsite = new OrangeHRMWebsite();
    }

    /**
     * Navigates the driver to the specified base URL.  This method is
     * typically called from the hooks after the environment properties
     * are loaded.
     *
     * @param baseUrl fully qualified URL to navigate to
     */
    public void open(String baseUrl) {
        driverHandler.navigateTo(baseUrl);
    }
}