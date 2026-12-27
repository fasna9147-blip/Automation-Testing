package action;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RightClickTest {
	
	public class RightclickTest extends RightclickBase {

	    @Test
	    public void verifyRightClick() {
	        RightClickPage rightClickPage = new RightClickPage(driver);
	        rightClickPage.performRightClick();
	        Assert.assertTrue(rightClickPage.isInputFieldDisplayed());
	    }
	}
}
