package com.orangehrm.automation.tests.adminusercrud;

import com.orangehrm.automation.tests.BaseTest;
import com.orangehrm.automation.pages.AdminUsersPage;
import com.orangehrm.automation.pages.AddUserPage;
import com.orangehrm.automation.pages.LoginPage;
import com.orangehrm.automation.pages.Sidebar;
import io.cucumber.java.en.*;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;

/**
 * Step definitions for the Admin user CRUD scenario.  These steps
 * interact with the page objects exposed via the Browser to perform
 * actions such as logging in, navigating to the Admin Users page,
 * adding a new user and deleting it.  Assertions are made using
 * TestNG's Assert class.
 */
public class AdminUserCRUDSteps extends BaseTest {

    private LoginPage loginPage;
    private Sidebar sidebar;
    private AdminUsersPage usersPage;
    private AddUserPage addUserPage;

    private int beforeCount;
    private String newUsername;

    @Given("I am on the OrangeHRM login page")
    public void i_am_on_login_page() {
        loginPage = browser.orangeHRMWebsite.login;
        loginPage.open(properties.getProperty("baseUrl"));
    }

    @When("I login as username {string} and password {string}")
    public void i_login(String user, String pass) {
        loginPage.login(user, pass);
        sidebar = browser.orangeHRMWebsite.sidebar;
    }

    @And("I go to the Admin Users page")
    public void i_go_to_admin_users_page() {
        sidebar.clickAdmin();
        usersPage = browser.orangeHRMWebsite.adminUsers;
        usersPage.waitUntilLoaded();
    }

    @Then("I capture the current number of records")
    public void i_capture_records() {
        beforeCount = usersPage.getRecordsCount();
    }

    @When("I add a new user with existing employee {string}")
    public void i_add_new_user(String employeeName) throws InterruptedException {
        usersPage.clickAdd();
        addUserPage = browser.orangeHRMWebsite.addUser;
        newUsername = "auto_" + RandomStringUtils.randomAlphanumeric(6).toLowerCase();
        String pwd = "Admin@12345";
        addUserPage.createUser(employeeName, newUsername, pwd);
    }

    @Then("the number of records should increase by 1")
    public void verify_increment() {
        int after = usersPage.getRecordsCount();
        Assert.assertEquals(after, beforeCount + 1, "Records count did not increase by 1");
    }

    @When("I search for the newly created username")
    public void search_new_user() {
        usersPage.searchByUsername(newUsername);
    }

    @Then("I should see the user in the results")
    public void i_should_see_user() {
        Assert.assertTrue(usersPage.isUserPresentInTable(newUsername), "Newly created user not found in search results");
    }

    @When("I delete the newly created user")
    public void i_delete_user() {
        usersPage.deleteUser(newUsername);
    }

    @Then("the number of records should decrease by 1")
    public void verify_decrement() {
        int finalCount = usersPage.getRecordsCount();
        Assert.assertEquals(finalCount, beforeCount -1, "Records count did not decrease by 1 after deletion");
    }
}