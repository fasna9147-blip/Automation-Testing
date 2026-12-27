package Auotomation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RadiocheckboxTest extends RadioCheckboxBase {

	    @Test
	    public void verifyRadioAndCheckboxes() {
	    	RadioCheckboxpage page = new RadioCheckboxpage(driver);
	        page.selectFemaleGender();
	        page.selectDays(true, true, true);

	        Assert.assertTrue(page.isFemaleSelected());
	        Assert.assertTrue(page.areSelectedDaysChecked());
	    }
	}

