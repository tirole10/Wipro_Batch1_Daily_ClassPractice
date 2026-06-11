package SeleniumDDTDay26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {

    public static void main(String[] args) {

        // Create Report Location
        ExtentSparkReporter reporter =
        new ExtentSparkReporter(
        "reports/ExtentReport.html");

        // Attach Report
        ExtentReports extent =
        new ExtentReports();

        extent.attachReporter(reporter);

        // Create Test
        ExtentTest test =
        extent.createTest(
        "SauceDemo Login Test");

        // Launch Browser
        WebDriver driver =
        new ChromeDriver();

        test.info("Browser Launched");

        // Open Website
        driver.get(
        "https://www.saucedemo.com");

        driver.manage().window()
        .maximize();

        test.info(
        "Opened SauceDemo Website");

        // Username
        driver.findElement(
        By.id("user-name"))
        .sendKeys("standard_user");

        test.pass("Username Entered");

        // Password
        driver.findElement(
        By.id("password"))
        .sendKeys("secret_sauce");

        test.pass("Password Entered");

        // Login Button
        driver.findElement(
        By.id("login-button"))
        .click();

        test.pass(
        "Login Button Clicked");

        // Verification
        String title =
        driver.getTitle();

        if(title.contains(
                "Swag Labs")) {

            test.pass(
            "Login Successful");
        }

        else {

            test.fail(
            "Login Failed");
        }

        // Close Browser
        driver.quit();

        test.info(
        "Browser Closed");

        // Generate Report
        extent.flush();

        System.out.println(
        "Extent Report Generated");
    }
}