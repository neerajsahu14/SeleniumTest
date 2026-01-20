package com.neeerajsahu14.navigation;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationTest {
	
	@Test
	void test() {
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://technocratsgroup.edu.in/");
		String title = driver.getTitle();
		System.out.println(title);
		driver.navigate().back();
		System.out.println(driver.getTitle());
		driver.quit();
	}
}
