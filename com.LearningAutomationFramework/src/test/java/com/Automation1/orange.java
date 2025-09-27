package com.Automation1;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class orange {
	static WebDriver driver;
	static String path = "./src/main/resources/Data.properties";
	
public static void main(String[] args) throws IOException {
	String browser = orangeUtility.getDataFromProperty(path, "browser");
	String url = orangeUtility.getDataFromProperty(path, "url");
	
	if(browser.equals("chrome"))
		driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get(url);
	driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("username");
	
	
	
}

}

