package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath = "//input[@id='Email']") WebElement txt_emailAddress;
	
	@FindBy (xpath = "//input[@id='Password']") WebElement txt_password;
	
	@FindBy (xpath = "//input[@id='RememberMe']") WebElement click_checkbox;
	
	@FindBy (xpath = "//input[@value='Log in']") WebElement btn_login;

	//@FindBy(xpath = "//a[@class='ico-logout']") WebElement link_Logout;
	
	public void setEmail(String email) {
		txt_emailAddress.sendKeys(email);
	}
	
	public void setpassword(String pwd) {
		txt_password.sendKeys(pwd);
	}
	
	public void clickcheckbox(){
		click_checkbox.click();
	}
	
	public void btnLogin() {
		btn_login.click();
		}
	
	/*public void logout_btn() {
		link_Logout.click();
		
	}*/
	
}


