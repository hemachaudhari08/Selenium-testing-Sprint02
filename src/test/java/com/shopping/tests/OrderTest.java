
package com.shopping.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderTest extends BaseTest {

    WebDriverWait wait;

    public void completeCheckout() {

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

        // Remove product if already present in cart
        By removeButton = By.id("remove-sauce-labs-backpack");

        if (driver.findElements(removeButton).size() > 0) {
            driver.findElement(removeButton).click();
        }

        // Add product
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack")
        )).click();

        // Open cart
        wait.until(ExpectedConditions.elementToBeClickable(
            By.className("shopping_cart_link")
        )).click();

        wait.until(ExpectedConditions.urlContains("cart.html"));

        // Checkout
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("checkout")
        )).click();

        // Customer details
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("first-name")
        )).sendKeys("Rahul");

        driver.findElement(By.id("last-name")).sendKeys("Sharma");
        driver.findElement(By.id("postal-code")).sendKeys("400001");

        driver.findElement(By.id("continue")).click();

        // Checkout overview
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));
    }

    @Test(priority = 1)
    public void verifyCheckoutOverview() {

        completeCheckout();

        String title = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("title")
            )
        ).getText();

        Assert.assertEquals(title, "Checkout: Overview");

        System.out.println("Checkout overview verified");
    }

    @Test(priority = 2)
    public void verifyOrderProduct() {

        completeCheckout();

        String product = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_item_name")
            )
        ).getText();

        Assert.assertEquals(product, "Sauce Labs Backpack");

        System.out.println("Order product verified");
    }

    @Test(priority = 3)
    public void finishOrder() {

        completeCheckout();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("finish")
        )).click();

        String message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("complete-header")
            )
        ).getText();

        Assert.assertEquals(message, "Thank you for your order!");

        System.out.println("Order placed successfully");
    }

    @Test(priority = 4)
    public void verifyProductPrice() {

        completeCheckout();

        String price = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_item_price")
            )
        ).getText();

        Assert.assertEquals(price, "$29.99");

        System.out.println("Product price verified: " + price);
    }

    @Test(priority = 5)
    public void verifyPaymentInformation() {

        completeCheckout();

        String payment = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("summary_value_label")
            )
        ).getText();

        Assert.assertTrue(
            payment.contains("SauceCard"),
            "Payment information not displayed"
        );

        System.out.println("Payment information verified");
    }

	@Test(priority = 6)
	public void verifyShippingInformation() {
			
	completeCheckout();
			
	String shipping = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//*[contains(text(),'Pony Express')]")
		    )
		).getText();
			  Assert.assertTrue(
			        shipping.contains("Pony Express"),
			        "Shipping information not displayed"
			    );
			
			    System.out.println("Shipping information verified");
			}

   }