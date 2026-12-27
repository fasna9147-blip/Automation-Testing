package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragondropPage {

    private WebDriver driver;
    private By sourceLocator = By.id("draggable");
    private By destinationLocator = By.id("droppable");

    public DragondropPage(WebDriver driver) {
        this.driver = driver;
    }

    public void performDragAndDrop() {
        WebElement source = driver.findElement(sourceLocator);
        WebElement destination = driver.findElement(destinationLocator);

        Actions actions = new Actions(driver);
        actions.clickAndHold(source).moveToElement(destination).release().perform();
    }

    public String getDroppedText() {
        return driver.findElement(destinationLocator).getText();
    }
}