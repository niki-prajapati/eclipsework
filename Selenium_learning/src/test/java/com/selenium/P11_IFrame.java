package com.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import DriverConnection.DriverConnection;

public class P11_IFrame {
	public static void main(String[] args) throws InterruptedException {
		String url = "https://demoqa.com/frames";
		WebDriver driver = DriverConnection.getDriver(url);

		WebElement iFrame1 = driver.findElement(By.id("frame1"));
		driver.switchTo().frame(iFrame1);
		System.out.println("switched");
		Thread.sleep(2000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement text1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sampleHeading")));
		System.out.println(text1.getText());

		driver.switchTo().window(driver.getWindowHandle());

		WebElement iFrame2 = driver.findElement(By.id("frame2"));
		driver.switchTo().frame(iFrame2);

		WebElement text2 = driver.findElement(By.id("samplingHeading"));
		System.out.println(text2.getText());

	}

}
