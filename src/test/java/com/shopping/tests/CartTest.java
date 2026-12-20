
package com.shopping.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    WebDriverWait wait;

    public void loginAndAddProduct() {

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

        // Check whether the product is already in the cart
        By removeButton = By.id("remove-sauce-labs-backpack");

        if (driver.findElements(removeButton).size() > 0) {
            driver.findElement(removeButton).click();
        }

        // Now add the product
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.className("shopping_cart_link")
        )).click();

        wait.until(ExpectedConditions.urlContains("cart.html"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.className("title")
        ));
    }

    @Test(priority = 1)
    public void verifyCartPage() {

        loginAndAddProduct();

        String title = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("title")
            )
        ).getText();

        Assert.assertEquals(title, "Your Cart");

        System.out.println("Cart page verified");
    }

    @Test(priority = 2)
    public void verifyCartItem() {

        loginAndAddProduct();

        String product = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_item_name")
            )
        ).getText();

        Assert.assertEquals(product, "Sauce Labs Backpack");

        System.out.println("Cart item verified");
    }

    @Test(priority = 3)
    public void removeCartItem() {

        loginAndAddProduct();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("remove-sauce-labs-backpack")
        )).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.className("cart_item")
        ));

        int count = driver.findElements(
            By.className("cart_item")
        ).size();

        Assert.assertEquals(count, 0);

        System.out.println("Cart item removed successfully");
    }
}
