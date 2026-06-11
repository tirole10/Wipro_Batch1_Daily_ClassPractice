package SelTtngInteg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Trial2 {

    @Test
    public void checkBoxTest() throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/checkbox");

        Thread.sleep(3000);

        // Expand All
        driver.findElement(
        By.xpath("//button[@title='Expand all']"))
        .click();

        Thread.sleep(3000);

        // Click Desktop Checkbox
        driver.findElement(
        By.xpath("//span[text()='Desktop']"))
        .click();

        Thread.sleep(5000);

        driver.quit();
    }
}