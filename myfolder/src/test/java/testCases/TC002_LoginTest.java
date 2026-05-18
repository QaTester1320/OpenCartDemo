package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test(groups = {"Sanity","Master"})
	public void verify_login() {
		
		logger.info("******** Starting TC002_LoginTest *********");
		
		try {
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account header button...");
		
		hp.clickLogin();
		logger.info("Clicked on Login header button...");
		
		//LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		logger.info("Filled email and password...");
		lp.clickLogin();
		logger.info("Clicked on Login button...");
		
		//MyAccount
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExists();
		
		//Assert.assertEquals(targetPage, true, "Login Failed"); //or
		Assert.assertTrue(targetPage);
		
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("******** Completed TC002_LoginTest *********");
	}
	
}
