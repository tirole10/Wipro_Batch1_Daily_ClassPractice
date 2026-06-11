package crossbrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTest {

    WebDriver driver;

    @Test
    @Parameters("browser")

    public void browserTest(String browserName) throws InterruptedException {

        if(browserName.equalsIgnoreCase("chrome"))
        {
            driver = new ChromeDriver();
        }

        else if(browserName.equalsIgnoreCase("edge"))
        {
            driver = new EdgeDriver();
        }

        else if(browserName.equalsIgnoreCase("firefox"))
        {
            driver = new FirefoxDriver();
        }

        driver.get("https://www.google.com");

        System.out.println("Browser Opened: " + browserName);

        Thread.sleep(3000);

        driver.quit();
    }
}