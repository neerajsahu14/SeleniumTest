package com.neeerajsahu14;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void checkDriver() {
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.google.com");
		 System.out.println(driver.getCurrentUrl());
		 System.out.println(driver.getTitle());
//		 System.out.println(di);
		 driver.manage().window().maximize();
		 driver.quit();
		 
		 
    }
}
