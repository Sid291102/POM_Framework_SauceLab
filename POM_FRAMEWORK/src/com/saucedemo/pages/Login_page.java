package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.saucedemo.utility.*;

public class Login_page extends BaseClass {

    WebDriver driver;

    // ✅ REQUIRED CONSTRUCTOR
    public Login_page(WebDriver driver) {
        this.driver = driver;
    }

    public void login() {
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
              .click();
    }
}
