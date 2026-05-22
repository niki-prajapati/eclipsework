package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import DriverConnection.DriverConnection;

public class P05_CheckBox
{
	public static void main(String[] args) 
	{
		String url ="https://www.tutorialspoint.com/selenium/practice/check-box.php";
		WebDriver driver = DriverConnection.getDriver(url);
		
		driver.findElement(By.id("c_bs_2")).click();
	}

}
