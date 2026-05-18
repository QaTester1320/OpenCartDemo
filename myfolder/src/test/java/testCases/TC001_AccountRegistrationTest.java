package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups = {"Regression","Master"})
	public void verify_account_registration() {
		
		logger.info("********* Starting TC001_AccountRegistrationTest **********");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account button...");
		hp.clickRegister();
		logger.info("Clicked on Register button...");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("Entering Customer Details...");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString());
		regpage.setEmail(randomString()  + System.currentTimeMillis() + "@gmail.com"); //randomly generated email
		regpage.setTelephone(randomNumber());
		
		String password = randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Clicked continue and generating validation message...");
		String confmsg = regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		
		}catch(Exception e){
			logger.error("Test Failed...");
			logger.debug("Debug logs...");
			Assert.fail();
		}
		
		logger.info("********* Complete TC001_AccountRegistrationTest **********");
	}
	
	
}
