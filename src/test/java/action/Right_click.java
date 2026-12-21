package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Right_click {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		

		 WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			 
			driver.get("https://testautomationpractice.blogspot.com/");
			
			
			WebElement inputfield = driver.findElement(By.xpath("//*[@id=\"Blog1\"]/div[1]/div/div/div/div"));
			
			Actions ac = new Actions(driver);
			ac.doubleClick(inputfield).perform();
	}

}
