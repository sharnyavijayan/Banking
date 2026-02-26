package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import dataprovider.LoginDataProvider;
import pages.AccountOverviewPage;
import pages.ContactPage;
import pages.Homepage;
import pages.LoanPage;
import pages.LoginPage;
import pages.TransferFundsPage;
import pages.UIPage;


public class  NavigateTest extends BaseTest{
	
		@Test(dataProvider = "loginvalid", dataProviderClass =  LoginDataProvider.class)
	    public void verifyNavigate(String username,String password) {
			//home navigate check
			 test.info("Home");
			Homepage home = new Homepage(driver, wait);
			home.clickHome();
		    System.out.println("Home icon clicked successfully");
		    test.pass("Home Icon clicked successfully");
		    
		    //login navigate check
		    test.info("Login");
		    LoginPage login = new LoginPage(driver, wait);
		    login.login(username, password);

		    Assert.assertTrue(login.isAccountsOverviewDisplayed(),"Login failed, cannot verify session timeout");
		    test.pass("Login link clicked successfully");
		    
		    //Account navigate check
		    test.info("Account");
		    AccountOverviewPage overview = new AccountOverviewPage(driver,wait);
		    overview.openAccountsOverview();
		    test.pass("Account link clicked successfully");
		    
		    //Transfer navigate check
		    test.info("Transfer Funds");
	        TransferFundsPage transfer =new TransferFundsPage(driver,wait);
	        transfer.clickTransferFunds();
	        test.pass("TransferFunds link clicked successfully");
	        
	        //Loan navigate check
	        test.info("Loan Request");
	        LoanPage loan = new LoanPage(driver,wait);
	        loan.openRequestLoanlink();
	        test.pass("Loan link clicked successfully");
	        
	       //Contact us navigate check
	        test.info("Customer support");
		    ContactPage contact = new ContactPage(driver,wait);
		    contact.opencontactUslink();
		    test.pass("Contactus link clicked successfully");
		}
		
@Test
 public void verifyLogoclick() {
		    
		    //logo navigate check
		    test.info("Clicking on site logo");
		    Homepage home = new Homepage(driver, wait);
		    home.clickLogo();
		    
		    test.info("Verifying homepage is displayed");
		    Assert.assertTrue(home.isHomePageDisplayed(), "Homepage not displayed after clicking logo");
		    System.out.println("Logo redirect test passed - User redirected to Home Page");
		    test.pass("Logo redirects to Home Page successfully");
		    
		} 
		    
@Test
	public void verifyFontConsistencyAcrossPages() {
       //alignment ,font,size
	    UIPage ui = new UIPage(driver,wait);
	    
	    Homepage home = new Homepage(driver, wait);
		home.clickHome();
		
	    // Page 1
	    String font1 = ui.getFontFamily();
	    System.out.println(font1);
	    String size1 = ui.getFontSize();
	    System.out.println(size1);
	    String align1 = ui.getTextAlignment();
	    System.out.println(align1);
	    
	    // Navigate to another page
	    ContactPage contact = new ContactPage(driver,wait);
	    contact.opencontactUslink();
	    
	   // Page 2
	    String font2 = ui.getFontFamily();
	    System.out.println(font2);
	    String size2 = ui.getFontSize();
	    System.out.println(size2);
	    String align2 = ui.getTextAlignment();
	    System.out.println(align2);

	    // Assertions
	    Assert.assertEquals(font1, font2, "Font family mismatch");
	    Assert.assertEquals(size1, size2, "Font size mismatch");
	    Assert.assertEquals(align1, align2, "Alignment mismatch");

	    System.out.println("UI Font and Alignment are consistent across pages");
	    test.pass("UI Font and Alignment are consistent across pages");
	}

@Test(dataProvider = "loginvalid", dataProviderClass =  LoginDataProvider.class)
    public void verifyButtons(String username,String password) {
	//button check
	LoginPage login = new LoginPage(driver, wait);
	login.login(username, password);
	
	Assert.assertTrue(login.isAccountsOverviewDisplayed(),"Login failed, cannot verify session timeout");
	
	
	test.info("Transfer Button check");
	TransferFundsPage transfer =new TransferFundsPage(driver,wait);
	
	transfer.clickTransferFunds();
	
	// Transfer amount
	transfer.enterAmount("1000");
	transfer.selectFromAccount("13122");
	transfer.selectToAccount("12678");
	transfer.clickTransfer();
	
	Assert.assertTrue( transfer.isTransferSuccessful(),"Fund transfer failed");
	test.pass("Transfer Button is visible and clickable");
 
   } 

}