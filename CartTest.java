
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends ParentTest {

    @Test(priority = 1)
    public void addProductToCart() {

        driver.get("https://demowebshop.tricentis.com/books");

        driver.findElement(By.cssSelector(".product-title a")).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[id^='add-to-cart-button-']")))
                .click();

        driver.get("https://demowebshop.tricentis.com/cart");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".cart-item-row")));

        System.out.println("Product added to cart successfully");

        Assert.assertTrue(
                driver.findElement(
                        By.cssSelector(".cart-item-row")).isDisplayed());
    }

    @Test(priority = 2)
    public void verifyCartProduct() {

        driver.get("https://demowebshop.tricentis.com/cart");

        String product = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".cart-item-row .product-name")))
                .getText();

        System.out.println("Cart Product: " + product);

        Assert.assertTrue(product.length() > 0);
    }

    @Test(priority = 3)
    public void updateProductQuantity() {

        driver.get("https://demowebshop.tricentis.com/cart");

        WebElement quantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".qty-input")));

        quantity.clear();
        quantity.sendKeys("2");

        driver.findElement(
                By.name("updatecart")).click();

        System.out.println("Product quantity updated to 2");
    }

    @Test(priority = 4)
    public void verifyUpdatedQuantity() {

        driver.get("https://demowebshop.tricentis.com/cart");

        String quantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".qty-input")))
                .getAttribute("value");

        System.out.println("Updated Quantity: " + quantity);

        Assert.assertEquals(quantity, "2");
    }

    @Test(priority = 5)
    public void removeProductFromCart() {

        driver.get("https://demowebshop.tricentis.com/cart");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".cart-item-row")));

        driver.findElement(
                By.name("removefromcart")).click();

        driver.findElement(
                By.name("updatecart")).click();

        System.out.println("Product removed from cart");

        Assert.assertTrue(
                driver.findElements(
                        By.cssSelector(".cart-item-row")).isEmpty());
    }
}
