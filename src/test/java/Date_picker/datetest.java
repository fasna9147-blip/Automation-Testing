package Date_picker;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class datetest extends dateBase{

    private static final String BASE_URL = "https://testautomationpractice.blogspot.com/";
    private datePage page;

    @BeforeMethod
    public void openPage() {
        setUp(BASE_URL);
        page = new datePage(driver);
    }

    @Test
    public void testDateField1() {
        page.setDateField1("11/11/2011");
    }

    @Test
    public void testDateField2() {
        page.setDateField2("18/11/2026");
    }

    @Test
    public void testDateRange() {
        page.setDateRangeAndSubmit("17/11/2026", "20/11/2026");
    }

    @AfterMethod
    public void closeBrowser() {
        tearDown();
    }
}