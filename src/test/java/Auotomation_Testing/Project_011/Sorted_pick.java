package Auotomation_Testing.Project_011;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sorted_pick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	
	
	
	WebElement Sorted = driver.findElement(By.id("animals"));
	Select obj = new Select(Sorted);	
	
	obj.selectByValue("deer");

	}

}
