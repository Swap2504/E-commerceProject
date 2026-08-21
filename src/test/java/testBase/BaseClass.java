package testBase;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class BaseClass {

	  public WebDriver driver;

	    @BeforeClass(groups = {"Saniry", "Regression", "master"})
	    @Parameters({"os","browser"})
	    public void setup(String os , String br) {

	     switch (br.toLowerCase()) {
		case "chrome": driver = new ChromeDriver(); break;
		
		case "edge": driver = new EdgeDriver(); break;
		
		default:System.out.println("Invalid browser name.....");return;
	     }
	        driver.manage().timeouts()
	                .implicitlyWait(Duration.ofSeconds(10));

	        driver.manage().deleteAllCookies();

	        driver.get("https://demowebshop.tricentis.com/");

	        driver.manage().window().maximize();
	    }

	    @AfterClass (groups = {"Saniry", "Regression", "master"})
	    public void teardown() {

	       // driver.quit();
	    }
	    
	 // Generate Random String
	    public String randomeString() {

	        String generatedstring =
	                RandomStringUtils.randomAlphabetic(5);

	        return generatedstring;
	    }

	    // Generate Random Number
	    public String randomeNumber() {

	        String generatednumber =
	                RandomStringUtils.randomNumeric(10);

	        return generatednumber;
	    }

	    // Generate Random Alpha Numeric Password
	    public String randomeAlphaNumeric() {

	        String generatedstring =
	                RandomStringUtils.randomAlphabetic(3);

	        String generatednumber =
	                RandomStringUtils.randomNumeric(3);

	        return generatedstring + "@" + generatednumber;
	    }
}
