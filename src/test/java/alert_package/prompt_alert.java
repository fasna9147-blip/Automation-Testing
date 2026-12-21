package alert_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class prompt_alert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

	    WebDriver driver = new ChromeDriver();
			
		driver.manage().window().maximize();
		 
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
		WebElement promptalert = driver.findElement(By.xpath("//*[@id=\"promptBtn\"]"));
		promptalert.click();
		
		Alert objalert = driver.switchTo().alert();
		objalert.sendKeys("fasna");
		
		Thread.sleep(4000);
		objalert.accept();
		Thread.sleep(4000);
		driver.quit();

	}

}
