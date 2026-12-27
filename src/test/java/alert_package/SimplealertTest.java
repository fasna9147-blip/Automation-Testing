package alert_package;

import org.junit.jupiter.api.Test;
import org.testng.Assert;


	
	public class SimplealertTest extends SimplealeretBase {

	    @Test
	    public void verifySimpleAlert() {
	        Simplealertpage alertPage = new Simplealertpage(driver);
	        alertPage.clickSimpleAlertButton();
	        String alertMessage = alertPage.getAlertText();
	        alertPage.acceptSimpleAlert();
	        Assert.assertTrue(alertMessage.length() > 0);
	    }
	}

