package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test
	public void loginTestPass() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		test.info("Adding username");
		loginpage.addUsername("Admin");

		test.info("Adding password");
		loginpage.addPassword("admin123");

		test.info("Clicking login button");
		loginpage.clickLoginButton();

		test.info("checking homepage");
		homepage.clickTimeLink();

		test.info("all steps completed");
	}

	@Test
	public void loginTestSkip() {

		test.skip("Skipping this test");
		throw new SkipException("Skipping this test");
	}

	@Test
	public void loginTestFail() {
		LoginPage loginpage = new LoginPage(page);

		test.info("Navigating to login page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		test.info("Adding username");
		loginpage.addUsername("Admin");

		test.info("Adding password");
		loginpage.addPassword("admin123");

		test.info("Clicking login button");
		loginpage.failclickLoginButton();

		test.info("all steps completed");
	}

}
