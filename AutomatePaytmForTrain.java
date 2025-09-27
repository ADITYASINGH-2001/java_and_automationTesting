package emo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomatePaytmForTrain {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://paytm.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Trains']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id=\'sourceInput\']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='New Delhi']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id=\'destinationInput\']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Ksr Bengaluru']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id=\'dateSelectContainer\']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[text()='Calendar']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='mBWvb']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//td[text()='9']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Search Trains']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h1[text()='SBC RAJDHANI']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='3A']")).click();
		
		driver.switchTo().frame(0);
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\'10 digit mobile number\']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@name,'mobile')]")).sendKeys("8423453795");
		
		
		
		
		
	}

}
