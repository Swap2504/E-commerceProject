package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTestPage  extends BaseClass{
	@Test(groups = {"master", "Sanity"})
	public void verify_Login() {
		try {
			
		HomePage hp = new HomePage(driver);
		
		hp.clickLogin();
		
		
		LoginPage lp = new LoginPage(driver);
		
		lp.setEmail("swapnilgund18@gmail.com");
		lp.setpassword("swap123");
		lp.clickcheckbox();
		lp.btnLogin();
		//lp.logout_btn();
		 
		MyAccountPage map = new MyAccountPage(driver);
		boolean targetpage =map.isMyAccountpageExist();
		
		Assert.assertEquals(targetpage, true, "LoginFailed");
		Thread.sleep(5000);
		
	
		
		}
		catch (Exception e) {
			 Assert.fail();
		}
	}
	
	
}
