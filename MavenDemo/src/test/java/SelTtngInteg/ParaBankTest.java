package SelTtngInteg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParaBankTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {

        System.out.println("Launching Browser");

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        Thread.sleep(3000);
    }

    // Title Validation
    @Test(priority = 1)
    public void verifyTitle() throws InterruptedException {

        System.out.println("Verifying Title");

        String actualTitle = driver.getTitle();

        Thread.sleep(2000);

        Assert.assertEquals(actualTitle,
                "ParaBank | Welcome | Online Banking");

        System.out.println("Title Validation Passed");

        Thread.sleep(3000);
    }

    // Registration Test
    @Test(priority = 2)
    public void registrationTest() throws InterruptedException {

        System.out.println("Executing Registration Test");

        driver.findElement(By.linkText("Register")).click();

        Thread.sleep(2000);

        driver.findElement(By.id("customer.firstName"))
              .sendKeys("Prachi");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.lastName"))
              .sendKeys("Tirole");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.address.street"))
              .sendKeys("Bhopal");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.address.city"))
              .sendKeys("Bhopal");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.address.state"))
              .sendKeys("MP");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.address.zipCode"))
              .sendKeys("462001");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.phoneNumber"))
              .sendKeys("9876543210");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.ssn"))
              .sendKeys("123456");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.username"))
              .sendKeys("prachi12345");

        Thread.sleep(1000);

        driver.findElement(By.id("customer.password"))
              .sendKeys("prachi123");

        Thread.sleep(1000);

        driver.findElement(By.id("repeatedPassword"))
              .sendKeys("prachi123");

        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@value='Register']"))
              .click();

        Thread.sleep(5000);

        System.out.println("Registration Completed");
    }

    // Login Test
    @Test(priority = 3)
    public void loginTest() throws InterruptedException {

        System.out.println("Executing Login Test");

        driver.findElement(By.name("username"))
              .sendKeys("john");

        Thread.sleep(2000);

        driver.findElement(By.name("password"))
              .sendKeys("demo");

        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@value='Log In']"))
              .click();

        Thread.sleep(5000);

        System.out.println("Login Successful");
    }

    // Fund Transfer Test
    @Test(priority = 4)
    public void fundTransferTest() throws InterruptedException {

        System.out.println("Executing Fund Transfer Test");

        // Login First
        driver.findElement(By.name("username"))
              .sendKeys("prachi");

        Thread.sleep(2000);

        driver.findElement(By.name("password"))
              .sendKeys("demo");

        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@value='Log In']"))
              .click();

        Thread.sleep(4000);

        // Transfer Funds
        driver.findElement(By.linkText("Transfer Funds"))
              .click();

        Thread.sleep(3000);

        driver.findElement(By.id("amount"))
              .sendKeys("500");

        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@value='Transfer']"))
              .click();

        Thread.sleep(5000);

        System.out.println("Fund Transfer Successful");
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {

        System.out.println("Closing Browser");

        Thread.sleep(5000);

        driver.quit();
    }
}