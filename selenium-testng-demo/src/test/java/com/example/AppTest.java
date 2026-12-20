package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppTest {

    @Test
    public void verifyValidLogin() {
        // 1. Open Google Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 2. Go to the demo website
        driver.get("https://saucedemo.com");

        // 3. Type username, password, and click Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 4. Verify we reached the Products page (TestNG Assertion)
        String actualHeading = driver.findElement(By.className("title")).getText();
        Assert.assertEquals(actualHeading, "Products", "Login failed!");

        // 5. Close the browser
        driver.quit();
    }
}
