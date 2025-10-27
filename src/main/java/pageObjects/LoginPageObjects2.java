package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPageObjects2 {
	
	public LoginPageObjects2(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@id=':r1:']")
	private WebElement email;
	
	@FindBy(xpath="//button[.='Continue']")
	private WebElement continueButton;
	
	@FindBy(xpath="//input[@id=':r3:']")
	private WebElement password;
	
	@FindBy(xpath="//button[.='Sign In']")
	private WebElement signIn;
	
	
	public  String login(String mail, String pwd,WebDriver driver) throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		email.sendKeys(mail);
		js.executeScript("window.scrollBy(0,1700)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(continueButton));
		continueButton.click();
		password.sendKeys(pwd);
		signIn.click();
		return driver.getTitle();		
	}

}
