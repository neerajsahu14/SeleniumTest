package com.neeerajsahu14;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	public static void main(String[] args) throws InterruptedException{
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://practicetestautomation.com/practice-test-login/");
		 driver.findElement(By.id("username")).sendKeys("student");
		 driver.findElement(By.id("password")).sendKeys("Student@123");
		 driver.findElement(By.id("submit")).click();
		 Thread.sleep(5000);
		 System.out.println(driver.getCurrentUrl());
		 System.out.println(driver.getTitle());
		 driver.quit();
	}

}
