package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
	
	public MyAccountPage(WebDriver driver) {
		
		super(driver);
	}
		@FindBy(xpath = "//h2[@class='topic-html-content-header']") WebElement msgHeading;
		
		
		
		public	boolean isMyAccountpageExist() 
		{
			
			try {
				return (msgHeading.isDisplayed()) ;
			} catch (Exception e) {
				 return false;
			}
			
		}
		
		
	

}
