package Day22;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open Flipkart
        driver.get("https://www.flipkart.com");

        // Maximize Browser
        driver.manage().window().maximize();

        Thread.sleep(4000);

        // Enter Mobile Number
        driver.findElement(By.xpath("//input[contains(@class,'r4vIwl')]"))
                .sendKeys("YOUR_MOBILE_NUMBER");

        Thread.sleep(2000);

        // Click Request OTP
        driver.findElement(By.xpath("//button[contains(text(),'Request OTP')]"))
                .click();

        // Wait For Manual OTP
        System.out.println("Enter OTP manually");

        Thread.sleep(25000);

        // Search Product
        driver.findElement(By.name("q"))
                .sendKeys("Laptop");

        driver.findElement(By.name("q"))
                .sendKeys(Keys.ENTER);

        Thread.sleep(5000);

        // Scroll Down
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,1200)");

        Thread.sleep(3000);

        // Open First Product
        driver.findElement(By.xpath("(//a[contains(@href,'/p/')])[1]"))
                .click();

        Thread.sleep(5000);

        // Switch To New Window
        for (String win : driver.getWindowHandles()) {

            driver.switchTo().window(win);
        }

        Thread.sleep(3000);

        // Add To Cart
        driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]"))
                .click();

        Thread.sleep(5000);

        // Print Title
        System.out.println("Page Title: " + driver.getTitle());

        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }
}