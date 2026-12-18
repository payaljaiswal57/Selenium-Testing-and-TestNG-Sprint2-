
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends ParentTest {

    @Test(priority = 9)
    public void openBooksCategory() {

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(
                By.linkText("Books")).click();

        String heading = driver.findElement(
                By.className("page-title")).getText();

        System.out.println("Category: " + heading);

        Assert.assertTrue(heading.contains("Books"));
    }

    @Test(priority = 10)
    public void verifyProductName() {

        String product = driver.findElement(
                By.cssSelector(".product-title a")).getText();

        System.out.println("Product Name: " + product);

        Assert.assertTrue(product.length() > 0);
    }

    @Test(priority = 11)
    public void verifyProductPrice() {

        String price = driver.findElement(
                By.cssSelector(".prices")).getText();

        System.out.println("Product Price: " + price);

        Assert.assertTrue(price.length() > 0);
    }

    @Test(priority = 12)
    public void verifyProductImage() {

        boolean image = driver.findElement(
                By.cssSelector(".product-item img"))
                .isDisplayed();

        System.out.println("Product Image Displayed: " + image);

        Assert.assertTrue(image);
    }
}
