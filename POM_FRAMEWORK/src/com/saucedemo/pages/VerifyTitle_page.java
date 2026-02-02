package com.saucedemo.pages;
import com.saucedemo.utility.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.*;


public class VerifyTitle_page extends BaseClass {
	
	 WebDriver driver;

	    // ✅ Constructor
	    public VerifyTitle_page(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void verifyTitle(String title) {
	        Assert.assertEquals(driver.getTitle(), title);
	    }
	
	}
	 
	


