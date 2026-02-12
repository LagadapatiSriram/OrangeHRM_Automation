package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {
    
    WebDriver driver;
    WebDriverWait wait;
    
    // Fixed: using contains(@class) instead of exact @class match - more reliable in headless
    By profileMenu = By.xpath("//span[contains(@class,'oxd-userdropdown-tab')]");
    By logoutBtn = By.xpath("//a[@role='menuitem' and normalize-space()='Logout']");
    By loginPanel = By.xpath("//h5[text()='Login']");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    
    public void openProfileMenu() {
        try {
            WebElement profileMenuElement = wait.until(
                ExpectedConditions.elementToBeClickable(profileMenu)
            );
            profileMenuElement.click();
            
            // Wait for dropdown to appear
            wait.until(ExpectedConditions.visibilityOfElementLocated(logoutBtn));
            
        } catch (Exception e) {
            System.err.println("Error opening profile menu: " + e.getMessage());
            throw new RuntimeException("Failed to open profile menu", e);
        }
    }
    
    public void clickLogout() {
        try {
            WebElement logoutElement = wait.until(
                ExpectedConditions.elementToBeClickable(logoutBtn)
            );
            logoutElement.click();
            
        } catch (Exception e) {
            System.err.println("Error clicking logout: " + e.getMessage());
            throw new RuntimeException("Failed to click logout", e);
        }
    }
    
    public boolean isLoginPageDisplayed() {
        try {
            WebElement loginHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginPanel)
            );
            return loginHeader.isDisplayed();
        } catch (Exception e) {
            // Fallback: check by URL
            return driver.getCurrentUrl().contains("/auth/login");
        }
    }
}