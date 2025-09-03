package com.orangehrm.automation.platform;

import com.orangehrm.automation.pages.*;

/**
 * Aggregates all page objects for the OrangeHRM application.  By
 * creating instances of each page in a single place we make it easy
 * to access pages from step definitions via the Browser.  Each
 * page object retrieves the active WebDriver from the
 * WebDriverHandler on construction so there is no need to pass the
 * driver around explicitly.
 */
public class OrangeHRMWebsite {
    public final LoginPage login;
    public final Sidebar sidebar;
    public final AdminUsersPage adminUsers;
    public final AddUserPage addUser;

    public OrangeHRMWebsite() {
        this.login = new LoginPage();
        this.sidebar = new Sidebar();
        this.adminUsers = new AdminUsersPage();
        this.addUser = new AddUserPage();
    }
}