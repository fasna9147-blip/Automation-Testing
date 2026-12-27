package Auotomation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SortedTest extends SortedBase {

	    @Test
	    public void verifySortedAnimalSelection() {
	        SortedPage sortedPickPage = new SortedPage(driver);
	        sortedPickPage.selectAnimalByValue("deer");
	        Assert.assertEquals(sortedPickPage.getSelectedAnimalText().toLowerCase(), "deer");
	    }
	}

