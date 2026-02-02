package com.saucedemo.utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.HashMap;
import java.util.Map;

public class BaseClass {

    public static WebDriver driver;

    public static void OpenedApplication() {

    	 ChromeOptions options = new ChromeOptions();

         // Disable password manager
         options.addArguments("--disable-save-password-bubble");
         options.addArguments("--disable-notifications");
         options.addArguments("--disable-infobars");

         // Disable automation warning & password leak popup
         options.setExperimentalOption("prefs", java.util.Map.of(
                 "credentials_enable_service", false,
                 "profile.password_manager_enabled", false
         ));

        // Initialize driver with options
        driver = new ChromeDriver(options);

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }
    
    public static void ClosedApplication() {
    	driver.quit();
    }
}
