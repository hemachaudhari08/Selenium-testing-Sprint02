
package com.shopping.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    WebDriverWait wait;

    public void addProductAndCheckout() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("user-name")
        )).sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        // Wait for products page
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.className("inventory_item")
        ));

        // Reset product state if already added
        By removeButton = By.id("remove-sauce-labs-backpack");

        if (driver.findElements(removeButton).size() > 0) {
            driver.findElement(removeButton).click();
        }

        // Add product
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack")
        )).click();

        System.out.println("Product added");

        // Open cart
        wait.until(ExpectedConditions.elementToBeClickable(
            By.className("shopping_cart_link")
        )).click();

        wait.until(ExpectedConditions.urlContains("cart.html"));

        // Open checkout
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("checkout")
        )).click();

        // Wait for customer details page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("first-name")
        ));

        System.out.println("Product added and checkout opened");
    }

    @Test(priority = 1)
    public void enterCustomerDetails() {

        addProductAndCheckout();

        driver.findElement(By.id("first-name")).sendKeys("Rahul");
        driver.findElement(By.id("last-name")).sendKeys("Sharma");
        driver.findElement(By.id("postal-code")).sendKeys("400001");

        driver.findElement(By.id("continue")).click();

        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

        System.out.println("Customer details submitted");
    }

    @Test(priority = 2)
    public void verifyEmptyDetails() {

        addProductAndCheckout();

        // Continue without entering customer details
        driver.findElement(By.id("continue")).click();

        String error = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='error']")
            )
        ).getText();

        Assert.assertTrue(
            error.contains("First Name is required"),
            "Empty details validation failed"
        );

        System.out.println("Empty details validation passed");
    }
}
