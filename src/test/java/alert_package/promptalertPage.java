package alert_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class promptalertPage {
	
	    WebDriver driver;
	    By promptAlertButton = By.xpath("//*[@id=\"promptBtn\"]");

	    public promptalertPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void clickPromptAlertButton() {
	        driver.findElement(promptAlertButton).click();
	    }

	    public void enterTextAndAccept(String text) {
	        Alert alert = driver.switchTo().alert();
	        alert.sendKeys(text);
	        alert.accept();
	    }

	    public void dismissPromptAlert() {
	        Alert alert = driver.switchTo().alert();
	        alert.dismiss();
	    }
	}

