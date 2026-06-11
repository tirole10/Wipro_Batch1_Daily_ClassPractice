package SelTtngInteg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.Select;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectMenu {

    @Test
    public void selectMenuDemo() throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/select-menu");

        Thread.sleep(3000);

        // Select Old Style Menu
        WebElement dropdown =
        driver.findElement(By.id("oldSelectMenu"));

        Select select = new Select(dropdown);

        select.selectByVisibleText("Purple");

        Thread.sleep(3000);

        select.selectByVisibleText("Blue");

        Thread.sleep(3000);

        driver.quit();
    }
}