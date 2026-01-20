package com.neeerajsahu14.testbrawser;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.sql.Driver;

public class EdgeTest {

    @Test
    public void checkBrowser(){

        EdgeOptions options = new EdgeOptions();

        WebDriver driver = new EdgeDriver(options);
        try{
            driver.get("https://www.google.com");
            String title = driver.getTitle();
            System.out.println("Page title:"+ title);
            Assertions.assertNotNull(title);
            Assertions.assertTrue(title.toLowerCase().contains("google"),"title should contain 'google'");
        }finally {
            driver.quit();
        }
    }
}
