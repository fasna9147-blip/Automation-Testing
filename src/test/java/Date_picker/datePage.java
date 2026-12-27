package Date_picker;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class datePage {

    WebDriver driver;

    private final By datePicker1 = By.id("datepicker");
    private final By datePicker2 = By.id("txtDate");
    private final By startDate = By.id("start-date");
    private final By endDate = By.id("end-date");
    // Update once you confirm the submit button's real tag/attribute on the page.
    private final By submitBtn = By.cssSelector("button[type='submit'], input[type='submit']");

    public datePage(WebDriver driver) {
        this.driver = driver;
    }

    private void typeDate(By locator, String value, boolean pressEnter) {
        WebElement field = driver.findElement(locator);
        field.clear();
        field.sendKeys(value);
        if (pressEnter) {
            field.sendKeys(Keys.ENTER);
        }
    }

    public void setDateField1(String date) {
        typeDate(datePicker1, date, true);
    }

    public void setDateField2(String date) {
        typeDate(datePicker2, date, true);
    }

    public void setDateRangeAndSubmit(String start, String end) {
        typeDate(startDate, start, false);
        typeDate(endDate, end, false);
        driver.findElement(submitBtn).click();
    }
}