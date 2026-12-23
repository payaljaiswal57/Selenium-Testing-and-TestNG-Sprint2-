
package TricentisSelenium.Tricentis;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class ParentTest {

    protected static WebDriver driver;
    protected static WebDriverWait wait;
    protected static String registeredEmail;
    protected static String registeredPassword = "Payal@123";

    @BeforeSuite
    public void setUp() {
        //Use this when your windows do not allow chromedriver
        
        //System.setProperty(
        //    "webdriver.chrome.driver",
        //    "D:\\PAYAL\\tyit\\OJT\\ChromDriver\\chromedriver-win64\\chromedriver.exe"
        //);

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(15));

        driver.get("https://demowebshop.tricentis.com/");

        System.out.println("================================");
        System.out.println("TRICENTIS DEMO WEB SHOP");
        System.out.println("Browser launched successfully");
        System.out.println("Website Title: " + driver.getTitle());
        System.out.println("Website URL: " + driver.getCurrentUrl());
        System.out.println("================================");
    }

    @AfterSuite(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        }
    }
}
