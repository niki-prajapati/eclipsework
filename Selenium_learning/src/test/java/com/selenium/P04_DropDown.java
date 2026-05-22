package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import DriverConnection.DriverConnection;

public class P04_DropDown {
	public static void main(String[] args) {
		String url = "https://www.tutorialspoint.com/selenium/practice/select-menu.php";
		WebDriver driver = DriverConnection.getDriver(url);
		WebElement dropdown= driver.findElement(By.id("inputGroupSelect03"));
		
		Select s = new Select(dropdown);
		s.selectByIndex(3);
	}

}
