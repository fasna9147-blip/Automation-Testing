package alert_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Simple_alert_package {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		

	    WebDriver driver = new ChromeDriver();
			
		driver.manage().window().maximize();
		 
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
		WebElement Simplealert = driver.findElement(By.id("alertBtn"));
		Simplealert.click();
		
		Alert objalert = driver.switchTo().alert();
		
		Thread.sleep(4000);
		objalert.accept();
		Thread.sleep(4000);
		driver.quit();
		
	}

}
