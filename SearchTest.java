
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends ParentTest {

    // Test Case 1: Verify search box
    @Test(priority = 6)
    public void verifySearchBox() {

        driver.get("https://demowebshop.tricentis.com/");

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("small-searchterms")));

        boolean search = searchBox.isDisplayed();

        System.out.println("Search Box Displayed: " + search);

        Assert.assertTrue(search, "Search box is not displayed");
    }

    // Test Case 2: Search existing product
    @Test(priority = 7)
    public void searchExistingProduct() {

        driver.get("https://demowebshop.tricentis.com/");

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("small-searchterms")));

        searchBox.clear();
        searchBox.sendKeys("computer");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("input.button-1.search-box-button")))
                .click();

        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("page-title")));

        WebElement product = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("product-item")));

        String result = heading.getText();

        System.out.println("Search Result Heading: " + result);
        System.out.println("Product Found: " + product.isDisplayed());

        Assert.assertTrue(
                result.contains("Search"),
                "Search results page was not displayed");

        Assert.assertTrue(
                product.isDisplayed(),
                "Product was not displayed in search results");
    }

    // Test Case 3: Search non-existing product
    @Test(priority = 8)
    public void searchNonExistingProduct() {

        driver.get("https://demowebshop.tricentis.com/");

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("small-searchterms")));

        searchBox.clear();
        searchBox.sendKeys("xyzproduct123");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("input.button-1.search-box-button")))
                .click();

        WebElement body = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("body")));

        String pageText = body.getText();

        String message = "";

        for (String line : pageText.split("\\n")) {

            if (line.contains("No products were found")) {
                message = line.trim();
                break;
            }
        }

        System.out.println("Search Result Message: " + message);

        Assert.assertTrue(
                message.contains("No products were found"),
                "No product message was not displayed");

        System.out.println(
                "Invalid product search verified successfully");
    }
}
