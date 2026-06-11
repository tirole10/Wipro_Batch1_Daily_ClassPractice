package Day22;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonAutomation {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open Amazon
        driver.get("https://www.amazon.in");

        driver.manage().window().maximize();

        Thread.sleep(3000);

        // ================= LOGIN =================

        driver.findElement(By.id("nav-link-accountList")).click();

        Thread.sleep(2000);

        // Enter Email or Mobile
        driver.findElement(By.id("ap_email"))
                .sendKeys("YOUR_EMAIL_OR_MOBILE");

        driver.findElement(By.id("continue")).click();

        Thread.sleep(2000);

        // Enter Password
        driver.findElement(By.id("ap_password"))
                .sendKeys("YOUR_PASSWORD");

        driver.findElement(By.id("signInSubmit")).click();

        Thread.sleep(4000);

        // ================= SEARCH ITEM 1 =================

        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys("Wireless Mouse");

        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys(Keys.ENTER);

        Thread.sleep(3000);

        // Scroll Down
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,700)");

        Thread.sleep(2000);

        // Open First Product
        driver.findElement(By.cssSelector("h2 a")).click();

        Thread.sleep(4000);

        // Switch Window
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }

        // Add To Cart
        driver.findElement(By.id("add-to-cart-button")).click();

        Thread.sleep(3000);

        // ================= SEARCH ITEM 2 =================

        driver.get("https://www.amazon.in");

        Thread.sleep(3000);

        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys("Bluetooth Speaker");

        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys(Keys.ENTER);

        Thread.sleep(3000);

        js.executeScript("window.scrollBy(0,900)");

        Thread.sleep(2000);

        driver.findElement(By.cssSelector("h2 a")).click();

        Thread.sleep(4000);

        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }

        driver.findElement(By.id("add-to-cart-button")).click();

        Thread.sleep(3000);

        // ================= SEARCH ITEM 3 =================

        driver.get("https://www.amazon.in");

        Thread.sleep(3000);

        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys("Laptop Stand");

        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys(Keys.ENTER);

        Thread.sleep(3000);

        js.executeScript("window.scrollBy(0,1000)");

        Thread.sleep(2000);

        driver.findElement(By.cssSelector("h2 a")).click();

        Thread.sleep(4000);

        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }

        driver.findElement(By.id("add-to-cart-button")).click();

        Thread.sleep(3000);

        // ================= OPEN CART =================

        driver.findElement(By.id("nav-cart")).click();

        Thread.sleep(4000);

        // Print Cart Page Title
        System.out.println("Cart Page Title: " + driver.getTitle());

        // ================= CLOSE =================

        Thread.sleep(5000);

        driver.quit();
    }
}