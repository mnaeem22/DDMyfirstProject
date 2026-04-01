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
        // Get the actual title of the home page
        String actualHomePageTitle = driver.getTitle();
        // Expected title of the home page
        String expectedHomePageTitle = "Welcome: Mercury Tours";
        // Validate Page Title
        Assert.assertEquals(actualHomePageTitle, expectedHomePageTitle, "Home Page Title is verified");

    }



    @AfterTest
    public void exit() {
        driver.quit();

    }
}