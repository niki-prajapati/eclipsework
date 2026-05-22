package com.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class P01_OpenBrowser {

	public static void main(String[] args) throws InterruptedException{
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\nikit\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		String url = "https://www.facebook.com/";
		driver.manage().window().maximize();
		driver.get(url);
		
		
	//	System.setProperty("webdriver.edge.driver", "C:\\Users\\nikit\\Downloads\\edgedriver_win64\\msedgedriver.exe");
	//	WebDriver driver = new EdgeDriver();
	//	String url = "https://www.facebook.com/";
	//	driver.manage().window().maximize();
	//	driver.get(url);
		
	//	System.setProperty("Webdriver.gecko.driver", "C:\\Users\\nikit\\Downloads\\geckodriver-v0.36.0-win64 (1)\\geckodriver.exe");
	//		WebDriver driver = new FirefoxDriver();
	//		String url = "http://www.facebook.com/";
	//		driver.manage().window().maximize();
	//		driver.get(url);
	}
}
