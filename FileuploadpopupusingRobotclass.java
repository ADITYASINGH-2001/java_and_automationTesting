package emo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileuploadpopupusingRobotclass {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=23531&wExp=N&utm_source=google&utm_medium=cpc&utm_campaign=Brand&gad_source=1&gbraid=0AAAAADLp3cEtduFBhZ1ZX6EPNrZI7729H&gclid=Cj0KCQjwiLLABhCEARIsAJYS6uknyAGdzXlbCQayNCH1HbXrrd2kWRw0UaI072YqHjqnaw8SjC5D-AEaAtY1EALw_wcB&gclsrc=aw.ds");
		driver.findElement(By.xpath("//h2[contains"))

	}}
