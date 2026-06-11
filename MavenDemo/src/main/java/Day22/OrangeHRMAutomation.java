package Day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open Website
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Maximize Window
        driver.manage().window().maximize();

        Thread.sleep(3000);

        // Login
        driver.findElement(By.name("username"))
                .sendKeys("Admin");

        driver.findElement(By.name("password"))
                .sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']"))
                .click();

        Thread.sleep(5000);

        // Open PIM Module
        driver.findElement(By.xpath("//span[text()='PIM']"))
                .click();

        Thread.sleep(3000);

        // Click Add Employee
        driver.findElement(By.xpath("//a[text()='Add Employee']"))
                .click();

        Thread.sleep(3000);

        // Enter Employee Details
        driver.findElement(By.name("firstName"))
                .sendKeys("Prachi");

        driver.findElement(By.name("lastName"))
                .sendKeys("Tirole");

        Thread.sleep(2000);

        // Save Employee
        driver.findElement(By.xpath("//button[@type='submit']"))
                .click();

        Thread.sleep(5000);

        // Print Success Message
        System.out.println("Employee Added Successfully");

        // Logout
        driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']"))
                .click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("//a[text()='Logout']"))
                .click();

        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }
}