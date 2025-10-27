package pageObjects;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.TestBase;

public class HomePageObjects{
	
	@FindBy(xpath = "//button[.='Login']")
	private WebElement loginButton;
	
	
	@FindBy( xpath = "//a[text()='SignUp']")
	WebElement signUpButton;
	
	
	//constructor - to use initElement method
			public HomePageObjects(WebDriver driver) {
				PageFactory.initElements(driver, this);
			}
			
			public void loginButton() {
				loginButton.click();
				
			}
			
			public void signUpButton() {
				signUpButton.click();
			}

}
