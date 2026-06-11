package test;

import org.testng.annotations.Test;

import base.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        driver.get("https://www.google.com");

        System.out.println("Title : " + driver.getTitle());

    }
}