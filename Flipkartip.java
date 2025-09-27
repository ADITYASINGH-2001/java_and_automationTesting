package emo;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkartip {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
		Thread.sleep(2000);
		List<WebElement> iphone=driver.findElements(By.xpath("//div[@class=\'KzDlHZ\']"));
		
		List<String> list = new ArrayList<>();
		
		int count =0;
		for(WebElement names: iphone)
		{
			list.add(names.getText());
			count++;
			if(count==5)
			{
				break;
			}
		}
		
		for (String iphone1 : list)
		{
			String xpath = "//div[text()='"+iphone1+"']/../..//div[@class='Nx9bqj _4b5DiR']";
			String price = driver.findElement(By.xpath(xpath)).getText();
			System.out.println(iphone1+" "+price);
		}

}
}