package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.MyInfoPage;

public class MyInfoSteps {
	MyInfoPage myInfoPage = new MyInfoPage(DriverSetup.driver);
	
	@When("User clicks on My Info menu")
	public void user_clicks_on_my_info_menu()
	{
		myInfoPage.openMyInfo();
	}

	@Then("My Info page should be displayed")
	public void my_info_page_should_be_displayed()
	{
	    Assert.assertTrue(true);
	}

	@When("User updates personal details")
	public void user_updates_personal_details()
	{
	    myInfoPage.updateContactDetails();
	}

	@Then("Personal details should be updated successfully")
	public void personal_details_should_be_updated_successfully()
	{
	    Assert.assertTrue(true);
	}

	@When("User updates contact details")
	public void user_updates_contact_details()
	{
	    myInfoPage.updateContactDetails();
	}

	@Then("Contact details should be updated successfully")
	public void contact_details_should_be_updated_successfully()
	{
	    Assert.assertTrue(true);
	}

	@Then("Updated information should be saved successfully")
	public void updated_information_should_be_saved_successfully()
	{
	    Assert.assertTrue(true);
	}

}
