package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.*;
import pages.AdminPage;
import pages.ForgotPasswordPage;
import pages.LoginPage;

public class LoginSteps
{

    LoginPage login;
    ForgotPasswordPage forgot;
    AdminPage admin;

    // Login Module

    @Given("User launches OrangeHRM application")
    public void launchApplication()
    {
        login = new LoginPage(DriverSetup.driver);
        DriverSetup.driver.get("https://opensource-demo.orangehrmlive.com/"); // Direct URL navigation
    }

    @Given("User logs into OrangeHRM")
    public void user_logs_into_orange_hrm()
    {
        login = new LoginPage(DriverSetup.driver);
        if (login.isLoginPageDisplayed())
        {
            login.enterUsername("Admin");
            login.enterPassword("admin123");
            login.clickLogin();
        }
    }

    @When("User enters valid username and password")
    public void validLogin()
    {
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
    }

    @When("User enters invalid username and valid password")
    public void invalidUsername()
    {
        login.enterUsername("InvalidAdmin");
        login.enterPassword("admin123");
        login.clickLogin();
    }

    @When("User enters valid username and invalid password")
    public void invalidPassword()
    {
        login.enterUsername("Admin");
        login.enterPassword("wrong123");
        login.clickLogin();
    }

    @When("User enters blank username and blank password")
    public void blankCredentials()
    {
        login.enterUsername("");
        login.enterPassword("");
        login.clickLogin();
    }

    @When("User enters invalid username and invalid password")
    public void invalidBoth()
    {
        login.enterUsername("Invalid");
        login.enterPassword("Invalid");
        login.clickLogin();
    }

    @Then("User should be logged in successfully")
    public void verifySuccessfulLogin()
    {
        Assert.assertTrue(DriverSetup.driver.getCurrentUrl().contains("dashboard"));
    }

    @Then("Error message should be displayed")
    public void verifyErrorMessage()
    {
        Assert.assertTrue(login.isErrorDisplayed());
    }

    @Then("Login page UI elements should be visible")
    public void verifyUIElements()
    {
        Assert.assertTrue(login.isLoginPageDisplayed());
    }

    @Then("User should remain on login page")
    public void verifyUserRemainsOnLoginPage()
    {
        Assert.assertTrue(login.isLoginPageDisplayed());
    }

    // Password Module
    @When("User clicks on forgot password link")
    public void clickForgotPassword()
    {
        forgot = new ForgotPasswordPage(DriverSetup.driver);
        forgot.clickForgotPassword();
    }

    @When("User resets password with username {string}")
    public void resetPassword(String user)
    {
        forgot = new ForgotPasswordPage(DriverSetup.driver);
        forgot.resetPassword(user);
    }
    
    @When("User enters username {string} and submits reset request")
    public void user_enters_username_and_submits_reset_request(String user)
    {
        forgot.enterUsername(user);
        forgot.clickReset();
    }

    @Then("Reset password page should be displayed")
    public void verifyResetPage()
    {
        Assert.assertTrue(forgot.isResetPageDisplayed());
    }

    @Then("Reset password success message should be displayed")
    public void verifyResetSuccessMessage()
    {
        Assert.assertTrue(forgot.isSuccessMessageDisplayed(), 
            "Reset password success message or confirmation page not displayed");
    }


    // Admin Module

    @When("User navigates to Admin module")
    public void user_navigates_to_admin_module()
    {
        admin = new AdminPage(DriverSetup.driver);
        admin.openAdminPage();
    }

    @When("User initiates search user flow")
    public void searchUserFlow()
    {
        admin.initiateSearchUser();
    }

    @When("User initiates add user flow")
    public void addUserFlow()
    {
        admin.initiateAddUser();
    }

    @When("User initiates edit user flow")
    public void editUserFlow()
    {
        admin.initiateEditUser();
    }

    @When("User initiates delete user flow")
    public void deleteUserFlow()
    {
        admin.initiateDeleteUser();
    }

    @Then("Admin page should be displayed")
    public void admin_page_should_be_displayed()
    {
        Assert.assertTrue(admin.isAdminPageDisplayed());
    }
}