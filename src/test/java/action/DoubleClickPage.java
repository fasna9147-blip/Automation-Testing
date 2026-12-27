package action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickPage {

    private WebDriver driver;
    private By doubleClickHeading = By.xpath("//*[@id=\"HTML10\"]/h2");

    public DoubleClickPage(WebDriver driver) {
        this.driver = driver;
    }

    public void performDoubleClick() {
        WebElement element = driver.findElement(doubleClickHeading);
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }

    public String getHeadingText() {
        return driver.findElement(doubleClickHeading).getText();
    }
}