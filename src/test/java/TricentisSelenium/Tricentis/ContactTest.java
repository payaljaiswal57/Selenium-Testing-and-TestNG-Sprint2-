
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTest extends ParentTest {

    @Test(priority = 1)
    public void openContactPage() {

        driver.get("https://demowebshop.tricentis.com/contactus");

        String url = driver.getCurrentUrl();

        System.out.println("Contact Page URL: " + url);

        Assert.assertTrue(url.contains("contactus"));
    }

    @Test(priority = 2)
    public void verifyContactForm() {

        Assert.assertTrue(
                driver.findElement(By.className("fullname"))
                .isDisplayed());

        Assert.assertTrue(
                driver.findElement(By.className("email"))
                .isDisplayed());

        Assert.assertTrue(
                driver.findElement(By.className("enquiry"))
                .isDisplayed());

        System.out.println("All contact form fields are displayed");
    }

    @Test(priority = 3)
    public void enterContactDetails() {

        driver.findElement(By.className("fullname"))
                .sendKeys("Payal Jaiswal");

        driver.findElement(By.className("email"))
                .sendKeys("payal@example.com");

        driver.findElement(By.className("enquiry"))
                .sendKeys("This is a Selenium automation test.");

        System.out.println("Contact details entered successfully");
    }

    @Test(priority = 4)
    public void verifyContactSubmitButton() {

        WebElement button = driver.findElement(
                By.cssSelector("input.contact-us-button"));

        System.out.println(
                "Contact Submit Button Displayed: "
                + button.isDisplayed());

        Assert.assertTrue(button.isDisplayed());
    }
}
