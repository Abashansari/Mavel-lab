package com.example.stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import java.time.Duration;

public class LoginSteps {
    WebDriver driver;

    @Given("the user is on the SauceDemo login page")
    public void openLoginPage() {
        ChromeOptions options = new ChromeOptions();
        
        // Runs headless in CI/CD when '-Dheadless=true' is passed, or visible on your laptop by default
        if ("true".equalsIgnoreCase(System.getProperty("headless"))) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com");
    }

    @When("the user enters username {string} and password {string}")
    public void enterCredentials(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("clicks the login button")
    public void clickLogin() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("the user should be redirected to the products page")
    public void verifyProductsPage() {
        String actualTitle = driver.findElement(By.className("title")).getText();
        Assert.assertEquals(actualTitle, "Products", "User did not reach the Products page!");
    }

    @Then("an error message {string} should be displayed")
    public void verifyErrorMessage(String expectedError) {
        String actualError = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertEquals(actualError, expectedError, "Error message mismatch!");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
