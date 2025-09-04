package com.orangehrm.automation.tests.adminusercrud;

import com.orangehrm.automation.tests.BaseTest;
import com.orangehrm.automation.driver.WebDriverHandler;
import com.orangehrm.automation.pages.AdminUsersPage;
import com.orangehrm.automation.pages.AddUserPage;
import com.orangehrm.automation.pages.LoginPage;
import com.orangehrm.automation.pages.Sidebar;
import io.cucumber.java.en.*;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.testng.Assert;

public class AdminUserCRUDSteps extends BaseTest {

    private LoginPage loginPage;
    private Sidebar sidebar;
    private AdminUsersPage usersPage;
    private AddUserPage addUserPage;

    private int beforeCount;
    private String newUsername;

    @Given("I open the OrangeHRM portal {string}")
    public void iOpenTheOrangeHRMPortal(String url) {
        WebDriver driver = WebDriverHandler.getDriver();
        driver.get(url);
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        loginPage = browser.orangeHRMWebsite.login;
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
    }

    @Then("I capture the current number of records")
    public void i_capture_records() {
        beforeCount = usersPage.getRecordsCount();
    }

    @When("I add a new user with existing employee {string}")
    public void i_add_new_user(String employeeName) {
        usersPage.clickAddUser();
        addUserPage = browser.orangeHRMWebsite.addUser;
        newUsername = "auto_" + RandomStringUtils.randomAlphanumeric(6).toLowerCase();
        String pwd = "Admin@12345";
        addUserPage.createUser("ESS", "Enabled", employeeName, newUsername, pwd);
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
        Assert.assertTrue(usersPage.isUserPresent(newUsername),
                "Newly created user not found in search results");
    }

    @When("I delete the newly created user")
    public void i_delete_user() {
        usersPage.deleteUser(newUsername);
    }

    @Then("the number of records should decrease by 1")
    public void verify_decrement() {
        int finalCount = usersPage.getRecordsCount();
        Assert.assertEquals(finalCount, beforeCount,
                "Records count did not return to the original value after deletion");
    }
}
