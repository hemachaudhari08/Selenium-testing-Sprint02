
package com.shopping.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    WebDriverWait wait;

    public void login() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("user-name")
        )).sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
              .click();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.className("inventory_item")
        ));
    }

    @Test(priority = 1)
    public void verifyProductPage() {

        login();

        String title = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("title")
            )
        ).getText();

        Assert.assertEquals(title, "Products");

        System.out.println("Product page verified");
    }

    @Test(priority = 2)
    public void verifyProductsDisplayed() {

        login();

        int count = driver.findElements(
            By.className("inventory_item")
        ).size();

        Assert.assertTrue(count > 0, "Products not displayed");

        System.out.println("Total Products: " + count);
    }

    @Test(priority = 3)
    public void addProductToCart() {

        login();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack")
        )).click();

        String cartCount = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("shopping_cart_badge")
            )
        ).getText();

        Assert.assertEquals(cartCount, "1");

        System.out.println("Product added to cart");
    }
}
