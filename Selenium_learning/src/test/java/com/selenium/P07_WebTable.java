package com.selenium;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import DriverConnection.DriverConnection;

public class P07_WebTable {
	public static void main(String[] args) {
		String url = "https://www.tutorialspoint.com/selenium/practice/webtables.php";
		WebDriver driver = DriverConnection.getDriver(url);
		
		WebElement email = driver.findElement(By.xpath("//div[@class='container']/div/div[2]/form/div[2]/table/tbody/tr[3]/td[3]"));
		System.out.println(email.getText());
		
		
		List<WebElement> thead = driver
				.findElements(By.xpath("//div[@class='container']/div/div[2]/form/div[2]/table/thead/tr/th"));
		for (WebElement e : thead) {
			System.out.println(e.getText() + " ");
	}

}
}
