package Auotomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SortedPage {

     WebDriver driver;
     By animalsList = By.id("animals");

    public SortedPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectAnimalByValue(String value) {
        WebElement sortedElement = driver.findElement(animalsList);
        Select select = new Select(sortedElement);
        select.selectByValue(value);
    }

    public String getSelectedAnimalText() {
        WebElement sortedElement = driver.findElement(animalsList);
        Select select = new Select(sortedElement);
        return select.getFirstSelectedOption().getText();
    }
}