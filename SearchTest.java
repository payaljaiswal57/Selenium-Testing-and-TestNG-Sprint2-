
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends ParentTest {

    @Test(priority = 6)
    public void verifySearchBox() {

        boolean search = driver.findElement(
                By.id("small-searchterms")).isDisplayed();

        System.out.println("Search Box Displayed: " + search);

        Assert.assertTrue(search);
    }

    @Test(priority = 7)
    public void searchExistingProduct() {

        WebElement searchBox = driver.findElement(
                By.id("small-searchterms"));

        searchBox.sendKeys("computer");

        driver.findElement(
                By.cssSelector("input.button-1.search-box-button"))
                .click();

        String result = driver.findElement(
                By.className("page-title")).getText();

        System.out.println("Search Result Heading: " + result);

        Assert.assertTrue(result.contains("Search"));
    }



@Test(priority = 8)
public void searchNonExistingProduct() {

    driver.get("https://demowebshop.tricentis.com/");

    WebElement searchBox = driver.findElement(
            By.id("small-searchterms"));

    searchBox.sendKeys("xyzproduct123");

    driver.findElement(
            By.cssSelector("input.button-1.search-box-button"))
            .click();

    String pageText = driver.findElement(
            By.tagName("body")).getText();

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

    System.out.println("Invalid product search verified successfully");
}


}
