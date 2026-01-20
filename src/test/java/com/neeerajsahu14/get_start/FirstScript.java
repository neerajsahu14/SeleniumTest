package com.neeerajsahu14.get_start;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FirstScript {
    public static void main(String[] args) {
        // 1. Initialize WebDriver
        WebDriver driver = new ChromeDriver();
        
        try {
            driver.get("https://www.selenium.dev/selenium/web/web-form.html");
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // 2. Text Input
            WebElement textBox = driver.findElement(By.name("my-text"));
            textBox.sendKeys("Selenium 2026");

            // 3. Standard Dropdown (<select>)
            WebElement dropBox = driver.findElement(By.name("my-select"));
            Select select = new Select(dropBox);
            select.selectByVisibleText("Two");

            // 4. Datalist Dropdown (Search-based input)
            WebElement datalistInput = driver.findElement(By.name("my-datalist"));
            datalistInput.sendKeys("San Francisco");

            // 5. File Upload (FIXED PATH)
            WebElement fileUploader = driver.findElement(By.name("my-file"));
            
            // Constructing absolute path dynamically to avoid "File not found"
            String projectPath = System.getProperty("user.dir");
            String filePath = projectPath + "/src/test/resources/UserTest.txt";
            
            File file = new File(filePath);
            if (file.exists()) {
                fileUploader.sendKeys(file.getAbsolutePath());
                System.out.println("File attached: " + file.getAbsolutePath());
                
                // 6. Hard Wait for 5 seconds after uploading
                System.out.println("Waiting 5 seconds for file processing...");
                Thread.sleep(5000); 
            } else {
                System.out.println("ERROR: File not found at " + filePath);
            }

            // 7. Submit the form
            WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
            submitButton.click();

            // 8. Output Result
            WebElement message = driver.findElement(By.id("message"));
            System.out.println("Form Status: " + message.getText());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 9. Close browser
            driver.quit();
        }
    }
}
