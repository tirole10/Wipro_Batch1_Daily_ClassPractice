package Day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParaBankRegistration {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open Website
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // Maximize Window
        driver.manage().window().maximize();

        Thread.sleep(2000);

        // Click Register Link
        driver.findElement(By.linkText("Register")).click();

        Thread.sleep(2000);

        // Fill Registration Form

        driver.findElement(By.id("customer.firstName"))
                .sendKeys("Prachi");

        driver.findElement(By.id("customer.lastName"))
                .sendKeys("Tirole");

        driver.findElement(By.id("customer.address.street"))
                .sendKeys("Shiv Colony");

        driver.findElement(By.id("customer.address.city"))
                .sendKeys("Burhanpur");

        driver.findElement(By.id("customer.address.state"))
                .sendKeys("MP");

        driver.findElement(By.id("customer.address.zipCode"))
                .sendKeys("450331");

        driver.findElement(By.id("customer.phoneNumber"))
                .sendKeys("9876543210");

        driver.findElement(By.id("customer.ssn"))
                .sendKeys("654321");

        driver.findElement(By.id("customer.username"))
                .sendKeys("tirole10");

        driver.findElement(By.id("customer.password"))
                .sendKeys("654321");

        driver.findElement(By.id("repeatedPassword"))
                .sendKeys("654321");

        Thread.sleep(2000);

        // Click Register Button
        driver.findElement(By.xpath("//input[@value='Register']"))
                .click();

        Thread.sleep(3000);

        // Print Success Message
        System.out.println("Registration Successful");

        System.out.println("Page Title: " + driver.getTitle());

        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }
}