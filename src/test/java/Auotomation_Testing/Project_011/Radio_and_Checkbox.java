package Auotomation_Testing.Project_011;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio_and_Checkbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	
	
	 WebElement genderFemale = driver .findElement(By.id("female"));
	 genderFemale.click();
	 
	 
	 WebElement sun = driver.findElement(By.id("sunday"));
	 sun.click();
	 
	 WebElement mon =driver.findElement(By.id("monday"));
	 mon.click();
	 
	 WebElement Tus = driver.findElement(By.id("tuesday"));
	 Tus.click();	 
	 
	 
	 
	 
		

	}

}
