package Auotomation_Testing.Project_011;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Color_drop_down {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		

	    WebDriver driver = new ChromeDriver();
			
		driver.manage().window().maximize();
		 
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
		WebElement ColorDrop = driver.findElement(By.id("colors"));
		
		Select obj = new  Select(ColorDrop);
		
		obj.selectByValue("White");
		
	}

}
