package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Dragon_drop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

		 WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			 
			driver.get("https://testautomationpractice.blogspot.com/");
			
			
			WebElement source = driver.findElement(By.id("draggable"));
			WebElement Destination = driver.findElement(By.id("droppable"));
			
			
			
			Actions ac = new Actions(driver);
			ac.clickAndHold(source).moveToElement(Destination).release().perform();		
	}

	}


