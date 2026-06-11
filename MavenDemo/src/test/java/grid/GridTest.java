package grid;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class GridTest {

    WebDriver driver;

    @Parameters("browser")
    @Test
    public void browserTest(String browser) throws Exception {

        URL url = new URL("http://localhost:4444");

        if(browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();
            driver = new RemoteWebDriver(url, options);

        }

        else if(browser.equalsIgnoreCase("firefox")) {

            FirefoxOptions options = new FirefoxOptions();
            driver = new RemoteWebDriver(url, options);

        }

        else if(browser.equalsIgnoreCase("edge")) {

            EdgeOptions options = new EdgeOptions();
            driver = new RemoteWebDriver(url, options);

        }

        driver.get("https://www.google.com");

        System.out.println(driver.getTitle());

        Thread.sleep(3000);

        driver.quit();
    }
}