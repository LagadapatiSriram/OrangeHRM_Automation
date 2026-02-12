package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

public class LoginPage {
    
    WebDriver driver;
    WebDriverWait wait;
    
    By username = By.xpath("//input[@name='username']");
    By password = By.xpath("//input[@name='password']");
    By loginBtn = By.xpath("//button[@type='submit']");
    By loginPanel = By.xpath("//h5[text()='Login']");
    By errorMsg = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    
    public void enterUsername(String user) {
        WaitUtils.waitForElement(driver, username);
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
    }
    
    public void enterPassword(String pass) {
        WaitUtils.waitForElement(driver, password);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }
    
    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }
    
    public boolean isErrorDisplayed() {
        try {
            By[] errorLocators = {
                By.xpath("//p[contains(@class,'oxd-alert-content-text')]"),
                By.xpath("//div[contains(@class,'oxd-alert')]"),
                By.xpath("//p[contains(@class,'oxd-text--p')]"),
                By.xpath("//*[contains(text(),'Invalid credentials')]")
            };
            
            for (By locator : errorLocators) {
                try {
                    WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                    if (errorMsg.isDisplayed()) {
                        return true;
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            
            return false;
            
        } catch (Exception e) {
            System.err.println("Error message not found: " + e.getMessage());
            return false;
        }
    }
    
    public boolean isLoginPageDisplayed() {
        try {
            Thread.sleep(500);
            
            if (driver.getCurrentUrl().contains("/auth/login")) {
                return true;
            }
            
            WebElement loginHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginPanel)
            );
            return loginHeader.isDisplayed();
            
        } catch (Exception e) {
            return driver.getCurrentUrl().contains("/auth/login");
        }
    }
}