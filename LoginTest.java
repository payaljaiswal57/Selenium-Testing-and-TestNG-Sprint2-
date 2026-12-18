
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

        driver.findElement(
                By.cssSelector("input.button-1.login-button"))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("account")));

        String account = driver.findElement(
                By.className("account")).getText();

        System.out.println("Logged-in Account: " + account);

        Assert.assertTrue(account.length() > 0);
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
