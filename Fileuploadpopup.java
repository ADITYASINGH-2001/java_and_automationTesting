package emo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fileuploadpopup {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		WebElement fileupload=driver.findElement(By.id("fileInput"));
		fileupload.sendKeys("C:\\Users\\Aditya singh\\Downloads\\Manual + SQL + JAVA Resume (1).docx");
		
	}

}
