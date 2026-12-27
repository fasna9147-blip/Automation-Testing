package alert_package;


	import org.testng.annotations.Test;
	
	public class promptalertTest extends promptalertBase {

	    @Test
	    public void verifyPromptAlert() {
	        promptalertPage promptAlertPage = new promptalertPage(driver);
	        promptAlertPage.clickPromptAlertButton();
	        promptAlertPage.enterTextAndAccept("fasna");
	    }
	}

