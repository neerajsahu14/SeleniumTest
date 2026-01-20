package com.neeerajsahu14.csv;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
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
		InputStream is = getClass().getResourceAsStream("/password.csv");
		if (is == null) {
			throw new java.io.FileNotFoundException("Resource not found: /password.csv. Put the file in src/test/resources/");
		}

		WebDriver driver = new ChromeDriver();
		try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
			String line;
			boolean first = true;
			while ((line = br.readLine()) != null) {
				if (first) {
					first = false;
					if (line.trim().startsWith("username,")) continue;
				}
				line = line.trim();
				if (line.isEmpty()) continue;
				String[] parts = line.split(",");

				driver.get("https://technocratsplacements.ai/");
				driver.findElement(By.name("username")).clear();
				driver.findElement(By.name("username")).sendKeys(parts[0]);
				driver.findElement(By.name("password")).clear();
				driver.findElement(By.name("password")).sendKeys(parts[1]);
				driver.findElement(By.name("ogin")).click();

				new WebDriverWait(driver, Duration.ofSeconds(10))
						.until(ExpectedConditions.titleIs("Technocrats Group"));
				Assertions.assertEquals("Technocrats Group", driver.getTitle());

				// optionally navigate back/reset state here before next credent
			}
		} finally {
			driver.quit();
		}
	}
}
