package com.neeerajsahu14.actions.mause;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class MauseTest {
	
	@Test
	void doubleClick() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");
		WebElement clickable = driver.findElement(By.id("Clickable"));
		
		Actions action = new Actions(driver);
		
		action
			.doubleClick(clickable)
			.perform();
		
		Assertions.assertEquals("double-clicked", driver.findElement(By.id("click-status")).getText());
		driver.quit();
	}

}
