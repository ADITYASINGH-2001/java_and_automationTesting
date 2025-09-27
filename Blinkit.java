package emo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Blinkit {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blinkit.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Detect my location']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='SearchBar__AnimationWrapper-sc-16lps2d-1 iJnYYS']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\'Search for atta dal and more\']")).sendKeys("milk");
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//div[text()='Amul Taaza Toned Fresh Milk']/ancestor::div[@class='Product__UpdatedDetailContainer-sc-11dk8zk-5 oMGUD']/descendant::div[text()='ADD']")).click();
		Thread.sleep(2000);
		
		
		
	}

}
