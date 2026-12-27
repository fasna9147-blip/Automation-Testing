package action;

import org.testng.Assert;
import org.testng.annotations.Test;


public class DoubleClickTest extends DoubleBase {

    @Test
    public void verifyDoubleClick() {
        DoubleClickPage doubleClickPage = new DoubleClickPage(driver);
        doubleClickPage.performDoubleClick();
        Assert.assertTrue(doubleClickPage.getHeadingText().length() > 0);
    }
}