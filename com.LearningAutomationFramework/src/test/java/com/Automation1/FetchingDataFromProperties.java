package com.Automation1;


import java.io.IOException;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FetchingDataFromProperties {
	static WebDriver driver;
	static String path = "./src/main/resources/Data.properties";
	public static void main(String[] args) throws IOException {
	/*	FileInputStream f =new FileInputStream(path);
		Properties p=new Properties();
		p.load(f);
		String browser =p.getProperty("browser");
		System.out.println(browser);
		String url =p.getProperty("url");
		System.out.println(url);*/
		String browser = FileUtility.getDataFromProperty(path, "browser");
		String url = FileUtility.getDataFromProperty(path, "url");
		if(browser.equals("Chrome"))
			driver = new ChromeDriver();
		else if(browser.equals("firefox"))
			driver = new FirefoxDriver();
		else if(browser.equals("edge"))
			driver = new EdgeDriver();
		else 
			System.out.println("invalid browser");
		driver.manage().window().maximize();
		driver.get(url);
		
			
		
		
		
		
		
	}

}
