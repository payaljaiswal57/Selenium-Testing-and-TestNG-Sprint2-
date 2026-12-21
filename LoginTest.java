
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends ParentTest {

    @Test(priority = 1)
    public void openLoginPage() {

        driver.get("https://demowebshop.tricentis.com/login");

        System.out.println("Login page opened");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("login"));
    }

    @Test(priority = 2)
    public void verifyLoginFields() {

        Assert.assertTrue(driver.findElement(
                By.id("Email")).isDisplayed());

        Assert.assertTrue(driver.findElement(
                By.id("Password")).isDisplayed());

        System.out.println("Login fields displayed successfully");
    }

    @Test(priority = 3)
    public void verifyValidLogin() {

        driver.findElement(By.id("Email"))
                .sendKeys(registeredEmail);

        driver.findElement(By.id("Password"))
                .sendKeys(registeredPassword);

        // Verify entered values before submitting
        String enteredEmail = driver.findElement(
                By.id("Email")).getAttribute("value");

        String enteredPassword = driver.findElement(
                By.id("Password")).getAttribute("value");

        Assert.assertEquals(
                enteredEmail,
                registeredEmail,
                "Entered email does not match registered email");

        Assert.assertEquals(
                enteredPassword,
                registeredPassword,
                "Entered password does not match registered password");

        driver.findElement(
                By.cssSelector("input.button-1.login-button"))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("account")));

        String account = driver.findElement(
                By.className("account")).getText();

        System.out.println("Registered Email: " + registeredEmail);
        System.out.println("Logged-in Account: " + account);

        Assert.assertEquals(
                account.trim(),
                registeredEmail,
                "Login verification failed: Account email does not match");

        System.out.println("Valid login verified successfully");
    }

    @Test(priority = 4)
    public void verifyInvalidLogin() {

        driver.findElement(By.className("ico-logout")).click();

        driver.get("https://demowebshop.tricentis.com/login");

        driver.findElement(By.id("Email"))
                .sendKeys("invaliduser@example.com");

        driver.findElement(By.id("Password"))
                .sendKeys("WrongPassword123");

        driver.findElement(
                By.cssSelector("input.button-1.login-button"))
                .click();

        String error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".validation-summary-errors")))
                .getText();

        System.out.println("Invalid Login Message: " + error);

        Assert.assertTrue(error.length() > 0);
    }
}
