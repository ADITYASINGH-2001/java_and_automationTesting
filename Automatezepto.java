package emo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Automatezepto {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zeptonow.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@data-testid=\'search-bar-icon\']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\'Search for over 5000 products\']")).sendKeys("kurkure");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Kurkure']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//h5[text()='Kurkure Yummy PuffCorn Yummy Cheese Chips 52 g Combo']/ancestor::div[@class='mt-2 !h-12 lg:!h-16']/descendant::h5[text()='52 g X 2']/ancestor::a[@data-testid=\'product-card\']/descendant::span[text()='Add to Cart']")).click();
		Thread.sleep(2000);
	}

}
