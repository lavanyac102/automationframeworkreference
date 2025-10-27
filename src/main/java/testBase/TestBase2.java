package testBase;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.HomePageObjects;
import pageObjects.LoginPageObjects2;
import reusableComponents.PropertiesOperations;

public class TestBase2 {

	public static WebDriver driver;

	public void LaunchBrowserAndNavigate() throws Exception {
		// read prop file and get browser and url
		String browser = PropertiesOperations.getPropertyValueByKey("browser");
		String url = PropertiesOperations.getPropertyValueByKey("url");

		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver(option);
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("ie")) {
			driver = new InternetExplorerDriver();
		}

		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(url);

	}

	@BeforeMethod /// it will get execute before each test method within current class
	public void setupMethod() throws Exception {
		String mail = PropertiesOperations.getPropertyValueByKey("shireAdminUsername");
		String pwd = PropertiesOperations.getPropertyValueByKey("shireAdminPassword");
		
		HomePageObjects homePageObjects = new HomePageObjects(driver) ;
		LoginPageObjects2 loginPageObjects2 = new  LoginPageObjects2(driver);
		 
		homePageObjects.loginButton();
		loginPageObjects2.login(mail, pwd, driver);

	}

	@AfterMethod
	public void cleanUp() {
		System.out.println("LogoutCode to be Implemented");
	}
	
	@BeforeClass 
	public void beforeClass() throws Exception {
		LaunchBrowserAndNavigate();
		
	}

	@AfterClass
	public void afterClass() {
		driver.close();
	}
}
