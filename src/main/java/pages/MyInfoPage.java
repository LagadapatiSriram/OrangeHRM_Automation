package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyInfoPage {
    
    WebDriver driver;
    WebDriverWait wait;
   
    By myInfoMenu = By.xpath("//span[text()='My Info']");
    By firstName = By.name("firstName");
    By lastName = By.name("lastName");
    By middleName = By.name("middleName");
    By saveBtn = By.xpath("//button[@type='submit' and normalize-space()='Save']");
    By contactDetailsTab = By.xpath("//a[text()='Contact Details']");
    By loader = By.xpath("//div[contains(@class,'oxd-form-loader')]");
    By streetAddress1 = By.xpath("(//input[@class='oxd-input oxd-input--active'])[1]");
    By city = By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]");
    By mobileNumber = By.xpath("(//input[@class='oxd-input oxd-input--active'])[5]");
    
    public MyInfoPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public void openMyInfo()
    {
        try
        {
            waitForLoaderToDisappear();
            WebElement myInfoElement = wait.until(ExpectedConditions.elementToBeClickable(myInfoMenu));
            clickUsingJS(myInfoElement);
            waitForLoaderToDisappear();
            System.out.println("My Info page opened");
        }
        catch (Exception e)
        {
            System.err.println("Error opening My Info page: " + e.getMessage());
        }
    }
    public void updatePersonalDetails()
    {
        try
        {
            waitForLoaderToDisappear();
            WebElement firstNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
            firstNameField.clear();
            firstNameField.sendKeys("Sriram");
            WebElement middleNameField = driver.findElement(middleName);
            middleNameField.clear();
            middleNameField.sendKeys("Kumar");
            WebElement lastNameField = driver.findElement(lastName);
            lastNameField.clear();
            lastNameField.sendKeys("Tester");
            waitForLoaderToDisappear();
            WebElement saveBtnElement = wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
            clickUsingJS(saveBtnElement);
            waitForLoaderToDisappear();
            System.out.println("Personal details updated successfully");
            }
        catch (Exception e) 
        {
            System.err.println("Error updating personal details: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void updateContactDetails()
    {
    	try
    	{
            waitForLoaderToDisappear();
            WebElement contactTab = wait.until(ExpectedConditions.elementToBeClickable(contactDetailsTab));
            clickUsingJS(contactTab);
            waitForLoaderToDisappear();
            WebElement street1 = wait.until(ExpectedConditions.visibilityOfElementLocated(streetAddress1));
            street1.clear();
            street1.sendKeys("123 Test Street");
            WebElement cityField = driver.findElement(city);
            cityField.clear();
            cityField.sendKeys("Chennai");
            WebElement mobileField = driver.findElement(mobileNumber);
            mobileField.clear();
            mobileField.sendKeys("9876543210");
            WebElement saveBtnElement = wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
            clickUsingJS(saveBtnElement);
            waitForLoaderToDisappear();
            System.out.println("Contact details updated successfully");
            }
    	catch (Exception e)
    	{
            System.err.println("Error updating contact details: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public boolean isMyInfoPageDisplayed()
    {
        try
        {
        	waitForLoaderToDisappear();
            WebElement personalDetailsHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Personal Details']")));
            return personalDetailsHeader.isDisplayed();
            }
        catch (Exception e)
        {
            return false;
        }
    }
    public boolean isContactDetailsSaved()
    {
        try
        {
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(@class,'oxd-text--toast-message')]")));
            return successMessage.isDisplayed();
        }
        catch (Exception e)
        {
            return false;
        }
    }
    private void waitForLoaderToDisappear()
    {
    	try
    	{
            WebDriverWait loaderWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            loaderWait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
    	}
    	catch (Exception e)
    	{
            // NA
        }
    }
    private void clickUsingJS(WebElement element)
    {
        try
        {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            wait.until(ExpectedConditions.elementToBeClickable(element));
            js.executeScript("arguments[0].click();", element);
        }
        catch (Exception e)
        {
            System.err.println("JavaScript click failed: " + e.getMessage());
            element.click();
        }
    }
    @SuppressWarnings("unused")
	private void clickUsingJS(By locator)
    {
        WebElement element = driver.findElement(locator);
        clickUsingJS(element);
    }
}