package SelTtngInteg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TextBoxForm {

    WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {

        System.out.println("Launching Browser");

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/text-box");

        Thread.sleep(3000);
    }

    @Test
    public void fillFormAndClear() throws InterruptedException {

        System.out.println("Filling Form");

        // Full Name
        WebElement fullName = driver.findElement(By.id("userName"));

        fullName.sendKeys("Prachi Tirole");

        Thread.sleep(2000);

        // Email
        WebElement email = driver.findElement(By.id("userEmail"));

        email.sendKeys("prachi@gmail.com");

        Thread.sleep(2000);

        // Current Address
        WebElement currentAddress =
                driver.findElement(By.id("currentAddress"));

        currentAddress.sendKeys("Kolar, Bhopal Madhya Pradesh");

        Thread.sleep(2000);

        // Permanent Address
        WebElement permanentAddress =
                driver.findElement(By.id("permanentAddress"));

        permanentAddress.sendKeys("India");

        Thread.sleep(2000);

        // Submit Button
        driver.findElement(By.id("submit")).click();

        Thread.sleep(5000);

        System.out.println("Form Submitted Successfully");

        // Clear Form Fields

        fullName.clear();

        email.clear();

        currentAddress.clear();

        permanentAddress.clear();

        Thread.sleep(3000);

        System.out.println("Form Cleared Successfully");
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {

        System.out.println("Closing Browser");

        Thread.sleep(5000);

        driver.quit();
    }
}