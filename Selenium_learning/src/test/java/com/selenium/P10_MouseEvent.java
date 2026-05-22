package com.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import DriverConnection.DriverConnection;

public class P10_MouseEvent {
	public static void main(String[] args) throws InterruptedException {
		String url = "https://www.amazon.in/";

		WebDriver driver = DriverConnection.getDriver(url);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement fresh = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Fresh")));
		WebElement mx = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("MX Player")));
		WebElement sell = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Sell")));
		WebElement bs = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Bestsellers")));

		Actions action = new Actions(driver);
		action.moveToElement(fresh).build().perform();
		Thread.sleep(2000);
		action.moveToElement(mx).build().perform();
		Thread.sleep(2000);
		action.moveToElement(sell).build().perform();
		Thread.sleep(2000);
		action.moveToElement(bs).build().perform();
		Thread.sleep(2000);

		bs.click();
	}
}
