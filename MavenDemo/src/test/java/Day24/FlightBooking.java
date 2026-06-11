package Day24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FlightBooking {

    public static void main(String[] args) {

        WebDriver driver = null;

        try {

            // Setup ChromeDriver
            WebDriverManager.chromedriver().setup();

            driver = new ChromeDriver();

            // Maximize browser
            driver.manage().window().maximize();

            // Open Website
            driver.get("https://phptravels.net/flights");

            // Wait for page load
            Thread.sleep(3000);

            // FROM City
            WebElement fromCity =
                    driver.findElement(
                            By.xpath("//input[@placeholder='Flying From']")
                    );

            fromCity.click();

            fromCity.sendKeys("Delhi");

            Thread.sleep(2000);

            fromCity.sendKeys(Keys.ARROW_DOWN);
            fromCity.sendKeys(Keys.ENTER);

            // TO City
            WebElement toCity =
                    driver.findElement(
                            By.xpath("//input[@placeholder='To Destination']")
                    );

            toCity.click();

            toCity.sendKeys("Mumbai");

            Thread.sleep(2000);

            toCity.sendKeys(Keys.ARROW_DOWN);
            toCity.sendKeys(Keys.ENTER);

            // Click Search Button
            driver.findElement(
                    By.id("flights-search")
            ).click();

            // Fluent Wait
            Wait<WebDriver> wait =
                    new FluentWait<>(driver)

                    .withTimeout(Duration.ofSeconds(30))

                    .pollingEvery(Duration.ofSeconds(2))

                    .ignoring(Exception.class);

            // Wait until search result appears
            WebElement resultSection =
                    wait.until(driver1 ->

                            driver1.findElement(
                                    By.className("theme-search-results-item")
                            )

                    );

            // Validation
            if(resultSection.isDisplayed()) {

                System.out.println(
                        "Flight Results Displayed Successfully"
                );
            }

            // Print first result
            WebElement firstFlight =
                    driver.findElement(
                            By.className("theme-search-results-item")
                    );

            System.out.println(
                    "First Flight Details:"
            );

            System.out.println(
                    firstFlight.getText()
            );

        }

        // Exception Handling
        catch (Exception e) {

            System.out.println(
                    "Error occurred: "
                            + e.getMessage()
            );
        }

        // Finally Block
        finally {

            if(driver != null) {

                driver.quit();
            }

            System.out.println(
                    "Test Execution Completed"
            );
        }
    }
}