package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.DriverSetup;
import utils.WaitUtils;

public class AdminPage {
    WebDriver driver;

    By adminMenu = By.xpath("//span[contains(@class,'oxd-main-menu-item--name') and normalize-space()='Admin']");
    By pageHeader = By.xpath("//h6[text()='Admin']");
    By searchBtn = By.xpath("//button[normalize-space()='Search']");
    By addBtn = By.xpath("//button[normalize-space()='Add']");

    public AdminPage(WebDriver driver)
    {
        this.driver = driver;
    }
    
    public void openAdminPage()
    {
        WaitUtils.waitForElement(driver, adminMenu);
        driver.findElement(adminMenu).click();
    }
    public void initiateSearchUser()
    {
        WaitUtils.waitForElement(driver, searchBtn);
    }

    public void initiateAddUser()
    {
        WaitUtils.waitForElement(driver, addBtn);
    }

    public void initiateEditUser()
    {
        WaitUtils.waitForElement(driver, pageHeader);
    }

    public void initiateDeleteUser()
    {
        WaitUtils.waitForElement(driver, pageHeader);
    }
    
    public boolean isAdminPageDisplayed() {
        return DriverSetup.driver.getCurrentUrl().contains("viewSystemUsers");
    }
}
