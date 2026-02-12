package stepdefinitions;

import java.time.Duration;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import base.DriverSetup;
import pages.LoginPage;

public class Hooks {
    
    @Before
    public void setUp(Scenario scenario) {
        try {
            // Initialize driver first
            DriverSetup.launchApplication();
            
            System.out.println("Executing Scenario: " + scenario.getName());
            System.out.println("Tags: " + scenario.getSourceTagNames());
            
            // 🚫 DO NOT auto-login for Login & ForgotPassword modules
            if (scenario.getSourceTagNames().contains("@Login") || 
                scenario.getSourceTagNames().contains("@ForgotPassword")) {
                System.out.println("Skipping auto-login for: " + scenario.getName());
                return;
            }
            
            // ✅ Auto-login ONLY for authenticated modules
            if (scenario.getSourceTagNames().contains("@RequiresLogin") ||
                scenario.getSourceTagNames().contains("@Admin") ||
                scenario.getSourceTagNames().contains("@PIM") ||
                scenario.getSourceTagNames().contains("@MyInfo")) {
                
                System.out.println("Performing auto-login for: " + scenario.getName());
                performLogin();
            }
            
        } catch (Exception e) {
            System.err.println("Error in @Before hook: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Performs login using xpath locators (more reliable in headless mode)
     */
    private void performLogin() {
        try {
            LoginPage loginPage = new LoginPage(DriverSetup.driver);
            WebDriverWait wait = new WebDriverWait(DriverSetup.driver, Duration.ofSeconds(20));
            
            // Wait for page to fully load first (important for headless)
            wait.until(ExpectedConditions.urlContains("orangehrmlive.com"));
            
            // Use xpath for username - By.name can be unreliable in headless mode
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@name='username']")
            ));
            
            // Enter credentials
            loginPage.enterUsername("Admin");
            loginPage.enterPassword("admin123");
            loginPage.clickLogin();
            
            // Wait for dashboard after login
            wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("dashboard"),
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h6[text()='Dashboard']")
                )
            ));
            
            System.out.println("Auto-login successful!");
            
        } catch (Exception e) {
            System.err.println("Auto-login failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                System.err.println("Scenario FAILED: " + scenario.getName());
            } else {
                System.out.println("Scenario PASSED: " + scenario.getName());
            }
        } catch (Exception e) {
            System.err.println("Error in @After hook: " + e.getMessage());
        } finally {
            DriverSetup.quitDriver();
            System.out.println("Browser closed successfully");
        }
    }
}