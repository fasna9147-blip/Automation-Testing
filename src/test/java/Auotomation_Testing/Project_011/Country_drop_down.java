package Auotomation_Testing.Project_011;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Country_drop_down {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		
		WebDriver driver = new ChromeDriver();
		
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	
	
	
	WebElement DropDown = driver.findElement(By.id("country"));
	Select obj = new Select(DropDown);	
	
	obj.selectByIndex(8);
	
	Thread.sleep(5000);
	
	
	}

}
