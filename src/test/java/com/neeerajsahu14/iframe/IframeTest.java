package com.neeerajsahu14.iframe;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class IframeTest {
    public static void main(String[] args) throws InterruptedException {
        
        // 1. Driver Setup
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        // Implicit Wait: Element dhoondne ke liye 10 sec tak rukega
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 2. Load Local HTML File
        // IMPORTANT: Apna file path yahan update kar.
        // Windows example: "file:///C:/Users/TeraNaam/Desktop/index.html"
        driver.get("http://127.0.0.1:5500/iFrame.html");
        // ---------------------------------------------------------
        // PHASE 1: PARENT CONTEXT (Main Page)
        // ---------------------------------------------------------
        System.out.println("--- PHASE 1: Main Page ---");
        
        // Button Click
        driver.findElement(By.id("main-action-btn")).click();
        
        // **CRITICAL**: Alert Handling
        // Kyunki button par onclick="alert()" hai, driver tab tak aage nahi badhega
        // jab tak hum alert accept nahi karte.
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept(); // OK button dabaya
        System.out.println("✅ Main Page Alert Handled");

        // ---------------------------------------------------------
        // PHASE 2: IFRAME 1 (YouTube)
        // ---------------------------------------------------------
        System.out.println("--- PHASE 2: YouTube Frame ---");

     // 1. Switch Frame
     driver.switchTo().frame("youtube");

     // 2. Find Element (Selenium element dhoond lega)
     WebElement playBtn = driver.findElement(By.cssSelector(".ytp-large-play-button"));

     // 3. THE FIX: Force Click using JavaScript
     // Standard .click() yahan fail ho raha hai, isliye hum JS use kar rahe hain
     JavascriptExecutor js = (JavascriptExecutor) driver;
     js.executeScript("arguments[0].click();", playBtn);

     System.out.println("✅ YouTube Video Started (Force Clicked)");

     // 4. Wait to see video playing
     Thread.sleep(5000);

     // 5. Return to Main Page
     driver.switchTo().defaultContent();
     System.out.println("⬅️ Returned to Main Context");

        // ---------------------------------------------------------
        // PHASE 3: IFRAME 2 (Internal Form)
        // ---------------------------------------------------------
        System.out.println("--- PHASE 3: Internal Form Frame ---");

        // Step A: Doosre frame mein ghuso
        driver.switchTo().frame("form-frame");

        // Step B: Andar ke elements se baat karo
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("Automation_King");
        
        driver.findElement(By.id("submit-btn")).click();
        System.out.println("✅ Internal Form Submitted");

        // Step C: Wapas Main Page (Good Practice)
        driver.switchTo().defaultContent();

        // ---------------------------------------------------------
        // CLOSING
        // ---------------------------------------------------------
        Thread.sleep(2000); 
        driver.quit();
        System.out.println("🚀 Test Execution Finished Successfully");
    }
}
