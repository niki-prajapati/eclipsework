package com.selenium;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import DriverConnection.DriverConnection;

public class P08_Alerts {
	public static void main(String[] args) throws InterruptedException {
		String url ="https://demoqa.com/alerts";
		WebDriver driver= DriverConnection.getDriver(url);
		
		
		
	//	1.Alert
	//	WebElement btn = driver.findElement(By.id("alertButton"));
	//	btn.click();
	//	Alert alert = driver.switchTo().alert();
	//	Thread.sleep(2000);
	//	alert.accept();
		
		
	// Alert
	//	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
	//	WebElement btn = driver.findElement(By.id("timerAlertButton"));
	//	btn.click();
	//	wait.until(ExpectedConditions.alertIsPresent());
	//	Alert alert = driver.switchTo().alert();
	//	alert.accept();
		
		
	//Alert
		WebElement btn = driver.findElement(By.id("alertButton"));
		btn.click();
		Alert alert = driver.switchTo().alert();
		Thread.sleep(4000);
		alert.dismiss();
		
		
		
	//  Alert
		//	WebElement btn = driver.findElement(By.id("promtButton"));
		//	btn.click();
		//	Alert alert = driver.switchTo().alert();
		//	Thread.sleep(4000);
		//	alert.sendKeys("selenium Testing");
		//	alert.accept();
			
			
		
	}

}
