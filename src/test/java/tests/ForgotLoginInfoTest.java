package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import dataprovider.LoginDataProvider;
import pages.ForgotInfo;

public class ForgotLoginInfoTest extends BaseTest{
	 @Test(dataProvider = "forgotlogin", dataProviderClass = LoginDataProvider.class)
	
	 public void verifyForgotLoginInfo(String fn, String ln, String addr,
	                                      String city, String state, String zip,
	                                      String ssn, String expected) throws InterruptedException {
		    test.info("Retrieve Login credentials- " + expected);

	        driver.get("https://parabank.parasoft.com/parabank/index.htm");

	        ForgotInfo page = new ForgotInfo(driver,wait);
	        
	        page.openForgotLoginPage();

	        page.enterCustomerDetails(fn, ln, addr, city, state, zip, ssn);
	        page.clickFindLoginInfo();
	        Thread.sleep(2000);

	        if (expected.equalsIgnoreCase("success")) {
	            Assert.assertTrue(page.isSuccessMessageDisplayed(),"Username not displayed for valid data");
	                    
	        } else {
	            Assert.assertTrue(page.isErrorMessageDisplayed(), "Error message not displayed for invalid data");
	                   
	        }
	        test.pass("Correct/Invalid data update received");
	    }
	}
	

