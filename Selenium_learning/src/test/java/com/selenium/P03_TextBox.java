package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import DriverConnection.DriverConnection;

public class P03_TextBox {
	public static void main(String[] args) {
		String url="https://www.facebook.com/";
		WebDriver driver = DriverConnection.getDriver(url);
		
		driver.findElement(By.linkText("Create new account")).click();
		
		WebElement firstname = driver.findElement(By.id("_R_1cl2p4jikacppb6amH1_"));
		firstname.sendKeys("nikita");
		
		WebElement password = driver.findElement(By.id("_R_1kl2p4jikacppb6amH1_"));
		password.sendKeys("niki@123");
	}

}
