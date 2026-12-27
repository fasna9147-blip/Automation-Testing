package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class RightClickPage {
	

	    private WebDriver driver;
	    
	    private By inputField = By.xpath("//*[@id=\"Blog1\"]/div[1]/div/div");

	    public RightClickPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void performRightClick() {
	        WebElement element = driver.findElement(inputField);
	        Actions actions = new Actions(driver);
	        actions.contextClick(element).perform();
	    }

	    public boolean isInputFieldDisplayed() {
	        return driver.findElement(inputField).isDisplayed();
	    }
	}

