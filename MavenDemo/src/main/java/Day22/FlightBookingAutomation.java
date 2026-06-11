package Day22;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FlightBookingAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open Website
        driver.get("https://blazedemo.com/");

        // Maximize Window
        driver.manage().window().maximize();

        Thread.sleep(3000);

        // Select Departure City
        WebElement fromCity = driver.findElement(By.name("fromPort"));

        Select from = new Select(fromCity);

        from.selectByVisibleText("Boston");

        // Select Destination City
        WebElement toCity = driver.findElement(By.name("toPort"));

        Select to = new Select(toCity);

        to.selectByVisibleText("London");

        Thread.sleep(2000);

        // Click Find Flights
        driver.findElement(By.xpath("//input[@value='Find Flights']"))
                .click();

        Thread.sleep(4000);

        // Choose First Flight
        driver.findElement(By.xpath("(//input[@value='Choose This Flight'])[1]"))
                .click();

        Thread.sleep(3000);

        // Enter Passenger Details
        driver.findElement(By.id("inputName"))
                .sendKeys("Prachi Tirole");

        driver.findElement(By.id("address"))
                .sendKeys("Shiv Colony");

        driver.findElement(By.id("city"))
                .sendKeys("Burhanpur");

        driver.findElement(By.id("state"))
                .sendKeys("MP");

        driver.findElement(By.id("zipCode"))
                .sendKeys("450331");

        driver.findElement(By.id("creditCardNumber"))
                .sendKeys("123456789");

        driver.findElement(By.id("nameOnCard"))
                .sendKeys("Prachi");

        Thread.sleep(2000);

        // Purchase Flight
        driver.findElement(By.xpath("//input[@value='Purchase Flight']"))
                .click();

        Thread.sleep(5000);

        // Print Confirmation
        System.out.println("Flight Booked Successfully");

        System.out.println("Page Title: " + driver.getTitle());

        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }
}