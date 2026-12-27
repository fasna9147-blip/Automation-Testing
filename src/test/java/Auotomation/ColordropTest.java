package Auotomation;

import org.junit.jupiter.api.Test;
import org.testng.Assert;

public class ColordropTest extends ColordropBase {

	    @Test
	    public void verifyColorSelection() {
	        Colordropage colorPage = new Colordropage(driver);
	        colorPage.selectColorByValue("white");
	        Assert.assertEquals(colorPage.getSelectedColorText().toLowerCase(), "white");
	    }
	}

