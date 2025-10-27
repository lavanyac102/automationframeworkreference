package testPages;

import org.testng.Assert;
import org.testng.annotations.Test;

import testBase.TestBase2;

public class LoginPage_Tests2 extends TestBase2 {

	@Test
	public void ShireLoginTest() throws Exception {

		String title = driver.getTitle();
		Assert.assertEquals(title, "SHIRE", "Title matched");

	}

}
