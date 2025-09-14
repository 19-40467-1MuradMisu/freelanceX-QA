package com.freelancex.freelancex;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class base {

    protected WebDriver driver;
    protected String baseUrl;

    @BeforeClass
    public void setUp() {
        // java-style System.getProperty with default
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() throws InterruptedException {
        if (driver != null) {
            Thread.sleep(10000); // Optional: Pause for 2 seconds before closing
            driver.quit();
        }
    }

}
