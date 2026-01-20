package com.neeerajsahu14.pages;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	@Test
	void loginTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://technocratsplacements.ai/");
		LoginPage lp = new LoginPage(driver);
		lp.username();
		lp.passwoird();
		lp.submit();
		driver.quit();
	}
}
