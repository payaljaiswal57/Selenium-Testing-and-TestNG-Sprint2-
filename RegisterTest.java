
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends ParentTest {

    @Test(priority = 1)
    public void openRegisterPage() {

        driver.get("https://demowebshop.tricentis.com/register");

        System.out.println("Registration page opened");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("register"));
    }

    @Test(priority = 2)
    public void verifyRegistrationFields() {

        Assert.assertTrue(driver.findElement(
                By.id("FirstName")).isDisplayed());

        Assert.assertTrue(driver.findElement(
                By.id("LastName")).isDisplayed());

        Assert.assertTrue(driver.findElement(
                By.id("Email")).isDisplayed());

        Assert.assertTrue(driver.findElement(
                By.id("Password")).isDisplayed());

        Assert.assertTrue(driver.findElement(
                By.id("ConfirmPassword")).isDisplayed());

        System.out.println("All registration fields displayed");
    }

    @Test(priority = 3)
    public void registerNewAccount() {

        driver.findElement(By.id("gender-female")).click();

        driver.findElement(By.id("FirstName"))
                .sendKeys("Payal");

        driver.findElement(By.id("LastName"))
                .sendKeys("Jaiswal");

        registeredEmail = "payal"
                + System.currentTimeMillis()
                + "@example.com";

        driver.findElement(By.id("Email"))
                .sendKeys(registeredEmail);

        driver.findElement(By.id("Password"))
                .sendKeys(registeredPassword);

        driver.findElement(By.id("ConfirmPassword"))
                .sendKeys(registeredPassword);

        System.out.println("Registration details entered");
        System.out.println("Email: " + registeredEmail);

        driver.findElement(By.id("register-button")).click();

        String message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("result")))
                .getText();

        System.out.println("Registration Message: " + message);

        Assert.assertTrue(
                message.contains("Your registration completed"));
    }

    @Test(priority = 4)
    public void verifyRegistrationSuccess() {

        boolean success = driver.findElement(
                By.className("result")).isDisplayed();

        System.out.println("Registration Successful: " + success);

        Assert.assertTrue(success);
    }
}
