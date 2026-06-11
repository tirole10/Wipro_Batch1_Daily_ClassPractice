package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import dataprovider.CSVDataProvider;

public class LoginTest {

    @Test(
            dataProvider = "csvData",
            dataProviderClass = CSVDataProvider.class)

    public void loginTest(String username,
                          String password) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(
        "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }

        driver.findElement(By.name("username"))
                .sendKeys(username);

        driver.findElement(By.name("password"))
                .sendKeys(password);

        driver.findElement(
                By.xpath("//button[@type='submit']"))
                .click();

        System.out.println(
                "Running with : "
                + username + " "
                + password);

        try {
            Thread.sleep(3000);
        } catch (Exception e) {
        }

        driver.quit();
    }
}