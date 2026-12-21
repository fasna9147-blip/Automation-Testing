package action;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hover_action {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		

		 WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			 
			driver.get("https://testautomationpractice.blogspot.com/");
			
			
			WebElement point = driver.findElement(By.xpath("//*[@id=\"HTML3\"]/div[1]/div/button)"));
			
			Actions ac = new Actions(driver);
			ac.moveToElement(point).perform();
			
	}

}
