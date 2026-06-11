package SeleniumDDTDay26;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatabaseDriveTesting {

    public static void main(String[] args) {

        try {

            // Database Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/seleniumdb",
                    "root",
                    "Prachi@123");

            System.out.println("Database Connected");

            // Query Execute
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM loginData");

            // Fetch Data Row By Row
            while (rs.next()) {

                String username = rs.getString("username");
                String password = rs.getString("password");

                // Launch Browser
                WebDriver driver = new ChromeDriver();

                driver.get("https://www.saucedemo.com/");
                driver.manage().window().maximize();

                // Enter Username
                driver.findElement(By.id("user-name"))
                        .sendKeys(username);

                // Enter Password
                driver.findElement(By.id("password"))
                        .sendKeys(password);

                // Click Login
                driver.findElement(By.id("login-button"))
                        .click();

                System.out.println(
                        "Login Tested for: " + username);

                // Close Browser
                driver.quit();
            }

            // Close Connection
            con.close();

            System.out.println("All Tests Completed");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}