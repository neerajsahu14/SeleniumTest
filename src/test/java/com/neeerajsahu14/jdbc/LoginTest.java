package com.neeerajsahu14.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Duration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginTest {
    @Test
    void validLoginTest() throws Exception {
        // JDBC connection details
        String jdbcUrl = "jdbc:mysql://localhost:3306/your_database";
        String dbUsername = "testuser";
        String dbPassword = "Test@123";

   

	                // WebDriver setup
        WebDriver driver = new ChromeDriver();

        try (Connection connection = DriverManager.getConnection(jdbcUrl, dbUsername, dbPassword)) {
            // Query to fetch all credentials
            String query = "SELECT username, password FROM users";
            try (PreparedStatement stmt = connection.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    String username = rs.getString("username");
                    String password = rs.getString("password");

                    // Use WebDriver to test login
                    driver.get("https://technocratsplacements.ai/");
                    driver.findElement(By.name("username")).clear();
                    driver.findElement(By.name("username")).sendKeys(username);
                    driver.findElement(By.name("password")).clear();
                    driver.findElement(By.name("password")).sendKeys(password);
                    driver.findElement(By.name("ogin")).click();

                    // Wait for the page to load and validate the title
                    new WebDriverWait(driver, Duration.ofSeconds(10))
                            .until(ExpectedConditions.titleIs("Technocrats Group"));
                    Assertions.assertEquals("Technocrats Group", driver.getTitle());

                    // Optionally navigate back/reset state before the next credential
                }
            }
        } finally {
            driver.quit();
        }
    }
}

