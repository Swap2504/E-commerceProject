package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObjects.AccountRagistrationPage;
import PageObjects.HomePage;
import junit.framework.Assert;
import testBase.BaseClass;

public class TC001_AccountRagistrationTest extends BaseClass {

  

    @Test(groups = {"master", "Regression"})

    public void verify_Account_Registration() {

        HomePage hp = new HomePage(driver);

        hp.clickRagistter();

        AccountRagistrationPage arp =
                new AccountRagistrationPage(driver);

        arp.btngender();

        // Random First Name
        arp.setFirstname(randomeString().toUpperCase());

        // Random Last Name
        arp.setlastname(randomeString().toUpperCase());

        // Random Email
        arp.setEmail(randomeString() + "@gmail.com");

        // Generate one password
        String password = randomeAlphaNumeric();

        // Same password for both fields
        arp.setpassword(password);
        arp.setconfirmpwd(password);

        // Click Register
        arp.btnragister();

        // Get confirmation message
        String cofmsg = arp.getConfirmMessage();

        Assert.assertEquals(
                cofmsg,
                "Your registration completed"
        );
    }

    
} 