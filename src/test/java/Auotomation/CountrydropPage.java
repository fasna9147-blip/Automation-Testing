package Auotomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CountrydropPage {
	
	  WebDriver driver;
	     By countryDropdown = By.id("country");

	    public CountrydropPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void selectCountryByIndex(int index) {
	        WebElement dropDown = driver.findElement(countryDropdown);
	        Select select = new Select(dropDown);
	        select.selectByIndex(index);
	    }

	    public String getSelectedCountryText() {
	        WebElement dropDown = driver.findElement(countryDropdown);
	        Select select = new Select(dropDown);
	        return select.getFirstSelectedOption().getText();
	    }
	}

