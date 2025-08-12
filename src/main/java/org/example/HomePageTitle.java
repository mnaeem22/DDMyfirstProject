package org.example;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HomePageTitle {

    public WebDriver driver;
    public String demoURL = "https://demo.guru99.com/test/newtours/";

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get(demoURL);

    }

    @Test
    public void verifyHomePageTitle() {
        // This is my change in remote
        String actualHomePageTitle = driver.getTitle();
        // This is my local change
        String expectedHomePageTitle = "Welcome: Mercury Tours";
        Assert.assertEquals(actualHomePageTitle, expectedHomePageTitle, "Home Page Title is verified");
        // Validate Page Title
    }

    @AfterTest
    public void exit() {
        driver.quit();

    }
}