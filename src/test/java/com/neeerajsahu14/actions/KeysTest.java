package com.neeerajsahu14.actions;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeysTest {
    
    @Test
    void keyDown() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.selenium.dev/selenium/web/single_text_input.html");
            WebElement textField = driver.findElement(By.id("textInput"));
            
            Actions action = new Actions(driver);
            
            // 1. Correctly cast to get capabilities
            HasCapabilities hc = (HasCapabilities) driver;
            
            // 2. Get the actual Platform object, not a WebElement
            Platform platform = hc.getCapabilities().getPlatformName();
            
            // 3. Use ternary operator for conditional assignment. 
            // Also, the variable type must be 'Keys', not 'WebElement'.
            Keys cmdCtrl = platform.is(Platform.MAC) ? Keys.COMMAND : Keys.CONTROL;

            // 4. Perform the action sequence
            action
                .click(textField)
                .keyDown(cmdCtrl)
                .sendKeys("a") // Example: Press CMD/CTRL + A
                .keyUp(cmdCtrl)
                .perform();
                
        } finally {
            driver.quit(); // Always quit your driver
        }
    }
}