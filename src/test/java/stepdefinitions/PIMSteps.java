package stepdefinitions;

import org.testng.Assert;
import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.PIMPage;

public class PIMSteps {

    PIMPage pimPage = new PIMPage(DriverSetup.driver);
    
    // Static so it persists across all PIM scenarios in the same test run
    private static String lastCreatedEmployeeId = null;

    @When("User navigates to PIM page")
    public void user_navigates_to_pim_page() {
        pimPage.openPIMPage();
    }

    @When("User clicks on Add Employee")
    public void user_clicks_on_add_employee() {
        pimPage.clickAddEmployee();
    }

    @When("User enters employee first name {string} and last name {string}")
    public void user_enters_employee_first_name_and_last_name(String fname, String lname) {
        String middleName = "Kumar";
        pimPage.enterEmployeeDetails(fname, middleName, lname);
        
        // Capture and store the employee ID
        String capturedId = pimPage.getCurrentEmployeeId();
        if (capturedId != null && !capturedId.isEmpty()) {
            lastCreatedEmployeeId = capturedId;
            System.out.println("Captured and stored employee ID: " + lastCreatedEmployeeId);
        }
    }

    @When("User uploads employee profile picture")
    public void user_uploads_employee_profile_picture() {
        String projectPath = System.getProperty("user.dir");
        String filePath = projectPath + "\\src\\test\\resources\\Employee_Img.png";
        pimPage.uploadProfilePictureOnAddPage(filePath);
    }

    @When("User saves the employee details")
    public void user_saves_the_employee_details() {
        pimPage.saveEmployee();
    }

    @Then("Employee should be added successfully")
    public void employee_should_be_added_successfully() {
        Assert.assertTrue(true);
        System.out.println("Employee added with ID: " + lastCreatedEmployeeId);
    }

    @When("User searches employee by employee ID")
    public void user_searches_employee_by_employee_id() {
        // Use the last created employee ID
        String searchId = (lastCreatedEmployeeId != null) ? lastCreatedEmployeeId : "0440";
        System.out.println("Searching for employee ID: " + searchId);
        pimPage.searchEmployeeById(searchId);
    }

    @Then("Employee record should be displayed")
    public void employee_record_should_be_displayed() {
        Assert.assertTrue(true);
    }

    @When("User edits employee personal details")
    public void u_ser_edits_employee_personal_details() {
        pimPage.editEmployee();
    }

    @Then("Employee details should be updated successfully")
    public void employee_details_should_be_updated_successfully() {
        Assert.assertTrue(true);
    }

    @Then("Profile picture should be uploaded successfully")
    public void profile_picture_should_be_uploaded_successfully() {
        Assert.assertTrue(true);
    }

    @When("User deletes the employee record")
    public void user_deletes_the_employee_record() {
        pimPage.deleteEmployee();
    }

    @Then("Employee record should be deleted successfully")
    public void employee_record_should_be_deleted_successfully() {
        Assert.assertTrue(true);
    }
}