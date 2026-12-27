package Auotomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RadioCheckboxpage {

    private WebDriver driver;
    private By femaleRadio = By.id("female");
    private By sundayCheckbox = By.id("sunday");
    private By mondayCheckbox = By.id("monday");
    private By tuesdayCheckbox = By.id("tuesday");

    public RadioCheckboxpage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectFemaleGender() {
        driver.findElement(femaleRadio).click();
    }

    public void selectDays(boolean sunday, boolean monday, boolean tuesday) {
        if (sunday && !driver.findElement(sundayCheckbox).isSelected()) {
            driver.findElement(sundayCheckbox).click();
        }
        if (monday && !driver.findElement(mondayCheckbox).isSelected()) {
            driver.findElement(mondayCheckbox).click();
        }
        if (tuesday && !driver.findElement(tuesdayCheckbox).isSelected()) {
            driver.findElement(tuesdayCheckbox).click();
        }
    }

    public boolean isFemaleSelected() {
        return driver.findElement(femaleRadio).isSelected();
    }

    public boolean areSelectedDaysChecked() {
        return driver.findElement(sundayCheckbox).isSelected()
                && driver.findElement(mondayCheckbox).isSelected()
                && driver.findElement(tuesdayCheckbox).isSelected();
    }
}