
package TricentisSelenium.Tricentis;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends ParentTest {

    @Test(priority = 1)
    public void verifyWebsiteTitle() {

        String title = driver.getTitle();

        System.out.println("Website Title: " + title);

        Assert.assertTrue(title.contains("Demo Web Shop"));
    }

    @Test(priority = 2)
    public void verifyWebsiteURL() {

        String url = driver.getCurrentUrl();

        System.out.println("Website URL: " + url);

        Assert.assertTrue(url.contains("demowebshop"));
    }

    @Test(priority = 3)
    public void verifyWebsiteLogo() {

        boolean logo = driver.findElement(
                By.className("header-logo")).isDisplayed();

        System.out.println("Logo Displayed: " + logo);

        Assert.assertTrue(logo);
    }

    @Test(priority = 4)
    public void verifyRegisterLink() {

        boolean register = driver.findElement(
                By.className("ico-register")).isDisplayed();

        System.out.println("Register Link Displayed: " + register);

        Assert.assertTrue(register);
    }

    @Test(priority = 5)
    public void verifyLoginLink() {

        boolean login = driver.findElement(
                By.className("ico-login")).isDisplayed();

        System.out.println("Login Link Displayed: " + login);

        Assert.assertTrue(login);
    }
}
