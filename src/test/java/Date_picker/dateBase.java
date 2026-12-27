package Date_picker;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dateBase {
	

	
	     WebDriver driver;

	    protected void setUp(String url) {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get(url);
	    }

	    protected void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

