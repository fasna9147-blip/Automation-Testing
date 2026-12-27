package Auotomation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CountryTest extends CountrydropBase{

	    @Test
	    public void verifyCountrySelectionByIndex() {
	        CountrydropPage countryPage = new CountrydropPage(driver);
	        countryPage.selectCountryByIndex(8);
	        Assert.assertTrue(countryPage.getSelectedCountryText().length() > 0);
	    }
	}

