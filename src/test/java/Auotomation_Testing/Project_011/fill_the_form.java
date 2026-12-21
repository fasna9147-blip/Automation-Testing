package Auotomation_Testing.Project_011;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fill_the_form {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement name_field = driver.findElement(By.id("name")); 
		name_field.sendKeys("FASNA P");
		
		WebElement email_field = driver.findElement(By.id("email"));
		email_field.sendKeys("fasna123@gmail.com");
		
		WebElement phone_field = driver.findElement(By.id("phone"));
		phone_field.sendKeys("1234567867");
		
		WebElement addres_field = driver.findElement(By.id("textarea"));
		addres_field.sendKeys("PARAKKUTH HOUSE MUNDAKKOTTUKURUSSI");
	}
}
