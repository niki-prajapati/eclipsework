package com.selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import DriverConnection.DriverConnection;

public class P09_WindowSwitch {
	public static void main(String[] args) {
		String url = "https://Demo.guru99.com/popup.php";
		WebDriver driver = DriverConnection.getDriver(url);
		
		WebElement link = driver.findElement(By.linkText("Click Here"));
		link.click();
		
		String mainwin = driver.getWindowHandle();
		
		Set<String> allWin = driver.getWindowHandles();
		for ( String s : allWin) {
			System.out.println(s);
			if(!s.equals(mainwin)){
				driver.switchTo().window(s);
				WebElement email = driver.findElement(By.name("emailid"));
				email.sendKeys("Selenium@gmail.com");
				
				WebElement btn = driver.findElement(By.name("btnLogin"));
				btn.click();
								
		}
		}
		driver.quit();
		}
		
	}