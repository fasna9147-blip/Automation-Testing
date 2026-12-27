package alert_package;

	

	import org.testng.Assert;
	import org.testng.annotations.Test;
	
	public class ConfirmationalertTest extends ConfirmationalertBase {

	    @Test
	    public void verifyConfirmationAlertAccept() {
	        ConfirmationalertPage alertPage = new ConfirmationalertPage(driver);
	        alertPage.clickConfirmAlertButton();
	        String alertMessage = alertPage.getAlertText();
	        alertPage.acceptConfirmationAlert();
	        Assert.assertTrue(alertMessage.length() > 0);
	    }
	}

