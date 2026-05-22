package com.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import DriverConnection.DriverConnection;


public class P02_Locators {
	public static void main(String[] args) {
		String url= "http://www.facebook.com";
		WebDriver driver=DriverConnection.getDriver(url);
		
		WebElement emailele= driver.findElement(By.name("email"));
		emailele.sendKeys("selenium@gmail.com");
		
		WebElement password= driver.findElement(By.name("pass"));
		password.sendKeys("sele@1234");
	}

}
