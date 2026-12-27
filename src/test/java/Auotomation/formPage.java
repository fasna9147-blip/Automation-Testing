package Auotomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class formPage {
	

	    WebDriver driver;
	     By nameField = By.id("name");
	    By emailField = By.id("email");
	     By phoneField = By.id("phone");
	    By addressField = By.id("textarea");

	    public formPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void enterName(String name) {
	        driver.findElement(nameField).sendKeys(name);
	    }

	    public void enterEmail(String email) {
	        driver.findElement(emailField).sendKeys(email);
	    }

	    public void enterPhone(String phone) {
	        driver.findElement(phoneField).sendKeys(phone);
	    }

	    public void enterAddress(String address) {
	        driver.findElement(addressField).sendKeys(address);
	    }

	    public void fillForm(String name, String email, String phone, String address) {
	        enterName(name);
	        enterEmail(email);
	        enterPhone(phone);
	        enterAddress(address);
	    }
	}

