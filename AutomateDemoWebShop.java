package emo;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateDemoWebShop {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
					
		WebElement link=driver.findElement(By.xpath("//a[contains(@href,'/register')]"));
		link.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[contains(text(),'Male')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@name,'FirstName')]")).sendKeys("First");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@name,'LastName')]")).sendKeys("Last");
		Thread.sleep(2000);
		Random r =new Random();
		int no = r.nextInt(10000);
		String name="abc"+no+"@gmail.com";
		driver.findElement(By.xpath("//input[contains(@id,'Email')]")).sendKeys(name);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@name,'Password')]")).sendKeys("Password@1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@name,'ConfirmPassword')]")).sendKeys("Password@1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@value,'Register')]")).click();
	}

}
