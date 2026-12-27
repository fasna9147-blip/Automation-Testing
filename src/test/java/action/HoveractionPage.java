package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HoveractionPage {
	
	

	    private WebDriver driver;
	    private By pointButton = By.xpath("//*[@id=\"HTML3\"]/div[1]/div/button");

	    public HoveractionPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void hoverOverPointButton() {
	        WebElement point = driver.findElement(pointButton);
	        Actions actions = new Actions(driver);
	        actions.moveToElement(point).perform();
	    }

	    public boolean isPointButtonDisplayed() {
	        return driver.findElement(pointButton).isDisplayed();
	    }
	}

