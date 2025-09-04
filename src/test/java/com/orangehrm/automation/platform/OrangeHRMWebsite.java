package com.orangehrm.automation.platform;

import com.orangehrm.automation.pages.*;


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