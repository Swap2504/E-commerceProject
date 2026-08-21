package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
 

	public HomePage(WebDriver driver)
	{
		super(driver);
		
	}
	
	@FindBy(xpath="//a[@class='ico-register']") WebElement link_Ragister;
	
	@FindBy(xpath = "//a[@class='ico-login']") WebElement link_Login;
	
	public void clickRagistter() {
		link_Ragister.click();
	}
	
	public void clickLogin() {
		link_Login.click();
	}
	
}
