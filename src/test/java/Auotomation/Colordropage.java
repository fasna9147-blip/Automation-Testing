package Auotomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Colordropage {
	

	    WebDriver driver;
	   By colorDropdown = By.id("colors");

	    public Colordropage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void selectColorByValue(String value) {
	        WebElement colorDrop = driver.findElement(colorDropdown);
	        Select select = new Select(colorDrop);
	        select.selectByValue(value);
	    }

	    public String getSelectedColorText() {
	        WebElement colorDrop = driver.findElement(colorDropdown);
	        Select select = new Select(colorDrop);
	        return select.getFirstSelectedOption().getText();
	    }
	}

