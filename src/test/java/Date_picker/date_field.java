package Date_picker;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class date_field {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
             
		   WebDriver driver = new ChromeDriver();
			
		driver.manage().window().maximize();
		 
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
		WebElement datefield = driver.findElement(By.id("datepicker"));
		datefield.sendKeys("11/11/2011");
		datefield.sendKeys(Keys.ENTER);
	}

}
