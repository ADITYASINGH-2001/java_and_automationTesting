package emo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateDelhiMetro {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://delhimetrorail.com/");
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@id='FromStation']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//div[text()='RITHALA']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//font[text()='MOHAN NAGAR']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@id='ToStation']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//div[text()='SAMAYPUR BADLI']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//font[text()='M.G. ROAD']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//button[text()='Show Route & Fare']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//button[@id=\'buttonDismiss1\']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//li[text()='+']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//li[text()='+']")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//li[text()='+']")).click();
Thread.sleep(2000);




	} 

} 