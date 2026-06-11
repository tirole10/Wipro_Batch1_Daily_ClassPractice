package SelTtngInteg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioButton {

    @Test
    public void radioTest() throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/radio-button");

        Thread.sleep(2000);

        // Click Yes
        driver.findElement(
        By.xpath("//label[@for='yesRadio']"))
        .click();

        Thread.sleep(3000);

        // Click Impressive
        driver.findElement(
        By.xpath("//label[@for='impressiveRadio']"))
        .click();

        Thread.sleep(3000);

        driver.quit();
    }
}