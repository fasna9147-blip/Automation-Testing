package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Double_click {

	private static WebElement copyText;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		

		 WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			 
			driver.get("https://testautomationpractice.blogspot.com/");
			
			
			WebElement Double = driver.findElement(By.xpath("//*[@id=\"HTML10\"]/h2"));
			
			Actions ac = new Actions(driver);
			ac.doubleClick(Double).perform();			
	}

}
