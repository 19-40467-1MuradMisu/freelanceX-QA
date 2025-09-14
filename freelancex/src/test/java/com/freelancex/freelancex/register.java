package com.freelancex.freelancex;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class register extends base {


    @Test (priority = 1, groups = {"smoke", "register"})
    public void testRegister() {

        driver.get("http://localhost:5173/");


    driver.findElement(By.xpath("(//a[normalize-space()='Register'])[1]")).click();


}
}