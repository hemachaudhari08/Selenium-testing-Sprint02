package com.shopping.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLogin() {

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
              .click();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory"),
            "Login failed"
        );

        System.out.println("Valid Login Successful");
    }

    @Test(priority = 2)
    public void invalidLogin() {

        driver.findElement(By.id("user-name"))
              .sendKeys("wrong_user");

        driver.findElement(By.id("password"))
              .sendKeys("wrong_password");

        driver.findElement(By.id("login-button"))
              .click();

        String error = driver.findElement(
            By.cssSelector("[data-test='error']")
        ).getText();

        Assert.assertTrue(
            error.contains("Username and password do not match"),
            "Invalid login validation failed"
        );

        System.out.println("Invalid Login Test Passed");
    }

    @Test(priority = 3)
    public void emptyLogin() {

        driver.findElement(By.id("login-button"))
              .click();

        String error = driver.findElement(
            By.cssSelector("[data-test='error']")
        ).getText();

        Assert.assertTrue(
            error.contains("Username is required"),
            "Empty login validation failed"
        );

        System.out.println("Empty Login Test Passed");
    }
}