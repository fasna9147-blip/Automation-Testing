package Auotomation;

import org.testng.annotations.Test;

public class formTest extends formBase {

	    @Test
	    public void verifyFillForm() {
	        formPage formPage = new formPage(driver);
	        formPage.fillForm(
	            "FASNA P",
	            "fasna123@gmail.com",
	            "1234567867",
	            "PARAKKUTH HOUSE MUNDAKKOTTUKURUSSI"
	        );
	    }
	}

