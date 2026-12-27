package alert_package;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Simplealertpage {

  WebDriver driver;
    By simpleAlertButton = By.id("alertBtn");

    public Simplealertpage (WebDriver driver) {
        this.driver = driver;
    }

    public void clickSimpleAlertButton() {
        driver.findElement(simpleAlertButton).click();
    }

    public String getAlertText() {
        Alert alert = driver.switchTo().alert();
        return alert.getText();
    }

    public void acceptSimpleAlert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }
}