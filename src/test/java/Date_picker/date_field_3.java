package Date_picker;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class date_field_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		 WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			 
			driver.get("https://testautomationpractice.blogspot.com/");
			
			
			WebElement datefield3 = driver.findElement(By.id("start-date"));
			datefield3.sendKeys("17/11/2026");
			
			WebElement date = driver.findElement(By.id("end-date"));
			date.sendKeys("20/11/2026");
			 
			
			
			WebElement submit = driver.findElement(By.xpath("submit")); 
			submit.click();
			
			
			
			
			
	}

}
