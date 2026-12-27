package alert_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationalertPage {




	    private WebDriver driver;
	    private By confirmAlertButton = By.id("confirmBtn");

	    public ConfirmationalertPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void clickConfirmAlertButton() {
	        driver.findElement(confirmAlertButton).click();
	    }

	    public String getAlertText() {
	        Alert alert = driver.switchTo().alert();
	        return alert.getText();
	    }

	    public void acceptConfirmationAlert() {
	        Alert alert = driver.switchTo().alert();
	        alert.accept();
	    }

	    public void dismissConfirmationAlert() {
	        Alert alert = driver.switchTo().alert();
	        alert.dismiss();
	    
	    }}

