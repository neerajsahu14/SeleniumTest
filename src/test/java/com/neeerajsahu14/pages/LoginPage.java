package com.neeerajsahu14.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	public LoginPage(WebDriver driver){
		this.driver = driver;
	}
	private By username = By.name("username");
	private By password = By.name("password");
	private By submit = By.name("ogin");
	
	public void username() {
		driver.findElement(username).sendKeys("0111CS221137");
	}
	public void passwoird() {
		driver.findElement(password).sendKeys("14042004");
	}
	public void submit() {
		driver.findElement(submit).click();
	}
	
}
