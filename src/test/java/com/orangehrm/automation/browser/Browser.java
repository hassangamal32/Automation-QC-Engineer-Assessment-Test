package com.orangehrm.automation.browser;

import com.orangehrm.automation.platform.OrangeHRMWebsite;
import com.orangehrm.automation.driver.WebDriverHandler;


public class Browser {

    private final WebDriverHandler driverHandler = WebDriverHandler.getInstance();
    public OrangeHRMWebsite orangeHRMWebsite;

    public Browser() {
        orangeHRMWebsite = new OrangeHRMWebsite();
    }


    public void open(String baseUrl) {
        driverHandler.navigateTo(baseUrl);
    }
}