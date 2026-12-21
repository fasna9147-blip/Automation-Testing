package Date_picker;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class date_field_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		 WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			 
			driver.get("https://testautomationpractice.blogspot.com/");
			
			
			WebElement datefield2 = driver.findElement(By.id("txtDate"));
			datefield2.sendKeys("18/11/2026");
			datefield2.sendKeys(Keys.ENTER);
			
	}

}
