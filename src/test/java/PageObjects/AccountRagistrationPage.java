	package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRagistrationPage extends BasePage {

	WebDriver driver;
	public AccountRagistrationPage(WebDriver driver){
		
		super(driver);
		
	}
	
	@FindBy(xpath = "//input[@id='gender-male']") WebElement select_gender;
	
	@FindBy(xpath = "//input[@id='FirstName']") WebElement txt_firstname;
	
	@FindBy(xpath = "//input[@id='LastName']") WebElement txt_lastname;
	
	@FindBy(xpath = "//input[@id='Email']") WebElement txt_email;
	
	@FindBy(xpath = "//input[@id='Password']") WebElement txt_password;
	
	@FindBy(xpath = "//input[@id='ConfirmPassword']") WebElement comfarm_password;
	
	@FindBy(xpath = "//input[@id='register-button']") WebElement btn_ragister;
	
	@FindBy(xpath = "//div[@class='result']") WebElement get_confirm_Message;
		
	
	public void btngender() {
		select_gender.click();
	}
	
	public void setFirstname(String fname) {
		txt_firstname.sendKeys(fname);
	}
	
	public void setlastname(String lname) {
		txt_lastname.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		txt_email.sendKeys(email);
		
	}
	
		public void setpassword(String pwd) {
			txt_password.sendKeys(pwd);
		}
		
		public void setconfirmpwd(String confpwd) {
			comfarm_password.sendKeys(confpwd);
		}
		
		public void btnragister() {
			btn_ragister.click();
		}
		
		public String getConfirmMessage() {
			try {
				return (get_confirm_Message.getText());
			} catch (Exception e) {
				return(e.getMessage());
			}			
		}
	
}
