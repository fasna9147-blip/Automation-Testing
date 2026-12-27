package action;

import org.testng.Assert;
import org.testng.annotations.Test;

public class hoveractiontest {
	

	public class HoverTest extends HoveractionBase {

	    @Test
	    public void verifyHoverAction() {
	        HoveractionPage hoverPage = new HoveractionPage(driver);
	        hoverPage.hoverOverPointButton();
	        Assert.assertTrue(hoverPage.isPointButtonDisplayed());
	    }
	}
}
