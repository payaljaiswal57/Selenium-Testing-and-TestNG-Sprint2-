
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends ParentTest {

    @Test(priority = 1)
    public void openBooksCategory() {

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.linkText("Books")).click();

        String heading = driver.findElement(
                By.cssSelector(".page-title")).getText();

        System.out.println("Opened Category: " + heading);

        Assert.assertTrue(heading.contains("Books"));
    }

    @Test(priority = 2)
    public void openComputersCategory() {

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.linkText("Computers")).click();

        String heading = driver.findElement(
                By.cssSelector(".page-title")).getText();

        System.out.println("Opened Category: " + heading);

        Assert.assertTrue(heading.contains("Computers"));
    }

    @Test(priority = 3)
    public void openElectronicsCategory() {

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.linkText("Electronics")).click();

        String heading = driver.findElement(
                By.cssSelector(".page-title")).getText();

        System.out.println("Opened Category: " + heading);

        Assert.assertTrue(heading.contains("Electronics"));
    }

    @Test(priority = 4)
    public void openApparelCategory() {

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.linkText("Apparel & Shoes")).click();

        String heading = driver.findElement(
                By.cssSelector(".page-title")).getText();

        System.out.println("Opened Category: " + heading);

        Assert.assertTrue(heading.contains("Apparel"));
    }
}
