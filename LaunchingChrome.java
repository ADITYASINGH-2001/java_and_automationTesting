package emo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingChrome {
	
	public static void main(String[] args) {
		
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement emailTextField=driver.findElement(By.name("email"));
		emailTextField.sendKeys("6262626262");
		WebElement passwordTextField =driver.findElement(By.name("pass"));
		passwordTextField.sendKeys("tbsghdvcjsgdvg");
		WebElement loginButton = driver.findElement(By.className(""));
		loginButton.click();
	}

}
