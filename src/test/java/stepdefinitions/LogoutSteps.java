package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LogoutPage;

public class LogoutSteps {
	LogoutPage logoutPage=new LogoutPage(DriverSetup.driver);
	
	@When("User clicks on user profile menu")
	public void user_clicks_on_user_profile_menu()
	{
		logoutPage.openProfileMenu();
	}

	@When("User clicks on Logout")
	public void user_clicks_on_logout()
	{
	    logoutPage.clickLogout();
	}

	@Then("User should be logged out successfully")
	public void user_should_be_logged_out_successfully()
	{
	    Assert.assertTrue(logoutPage.isLoginPageDisplayed());
	}

	@Then("Login page should be displayed")
	public void login_page_should_be_displayed()
	{
	    Assert.assertTrue(logoutPage.isLoginPageDisplayed());
	}

}
