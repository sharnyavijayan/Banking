package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import dataprovider.LoginDataProvider;
import pages.AccountOverviewPage;
import pages.LoginPage;
import pages.OpenNewAcctPage;
import pages.TransferFundsPage;

public class TransferFund extends BaseTest{
	@Test(dataProvider = "loginvalid", dataProviderClass = LoginDataProvider.class)
	public void verifyTransferScenarios(String username,String password) {

		//login 
	    test.info("Logging in");
	    LoginPage login = new LoginPage(driver, wait);
	    login.login(username, password);
	    test.pass("User logged in successfully");
	    
	    //Balance table before transfer funds
	    test.info("Opening AccountsOverview link-Before transfer");
	    AccountOverviewPage overview = new AccountOverviewPage(driver,wait);
	    overview.openAccountsOverview();
	    OpenNewAcctPage openAccount = new OpenNewAcctPage(driver, wait);
	    openAccount.printAccountsOverviewTable();
	    test.pass("Printed the account details successfully-Before transfer");
	    
	  //Read transfer data
        Object[][] transferData =new LoginDataProvider().getDatafunds();
                
        for (Object[] row : transferData) {
       
            String amount         = row[0].toString();
            String fromAcc        = row[1].toString();
            String toAcc          = row[2].toString();
            String expectedResult = row[3].toString();
	    
	    //Transfer
	    test.info("Transfer funds process");
        TransferFundsPage tf = new TransferFundsPage(driver, wait);

        tf.clickTransferFunds();
        tf.enterAmount(amount);
        tf.selectFromAccount(fromAcc);
        tf.selectToAccount(toAcc);
        tf.clickTransfer();
        

        System.out.println("Transfer Attempt → From: " + fromAcc + " To: " + toAcc + " Amount: " + amount);
        String transferMsg = tf.getTransferCompleteMessage();
               
       //Validation
        switch (expectedResult.toUpperCase()) {

            case "SUCCESS":
            	
                Assert.assertTrue(tf.isTransferSuccessful(),"Transfer should be successful");
                System.out.println("Transfer successful");
                System.out.println("Transfer Message: " + transferMsg);
                test.pass("Transfer completed successfully");
                break;

            case "INSUFFICIENT":
            	
            	Assert.assertTrue(tf.isTransferSuccessful(),"Transfer should be successful");
                System.out.println("Insufficient balance transfered with negative value -validated");
                System.out.println("Transfer Message: " + transferMsg);
                test.pass("Insufficient balance validation done");
                break;

            case "EMPTY":
            	 String emptyError = tf.getInternalErrorMessage().toLowerCase();
            	    String page = driver.getPageSource().toLowerCase();

            	    System.out.println("Empty Case Message: " + emptyError);
            	    Assert.assertFalse(tf.isTransferSuccessful(), "Transfer should not succeed for empty amount");
            	    Assert.assertTrue( emptyError.contains("internal error") || emptyError.contains("required")
            	    		 || page.contains("internal error") || page.contains("required"),
            	    		 "Expected validation or internal error for empty amount");     
        
            	    System.out.println("Empty field validation passed");
            	    test.pass("Empty field validation done");
            	    break;

            case "SAME ACCOUNT":
            	
            	Assert.assertTrue(tf.isTransferSuccessful(),"Transfer should be successful");
                System.out.println("Same account validation passed with no value change -validated");
                System.out.println("Transfer Message: " + transferMsg);
                test.pass("Same account validation done");
                break;

            case "DECIMAL":

                Assert.assertTrue(tf.isTransferSuccessful(),"Decimal transfer should be successful");       
                System.out.println("Decimal transfer successful");
                System.out.println("Transfer Message: " + transferMsg);
                test.pass("Decimal transfer passed");
                break;

            default:
                test.fail("Invalid expected result in Excel");
                Assert.fail("Invalid expected result");
        }
        
      //Balance table after transfer funds
        test.info("Opening AccountsOverview link-After transfer");
	    AccountOverviewPage overview1= new AccountOverviewPage(driver,wait);
	    overview1.openAccountsOverview();
	    OpenNewAcctPage openAccount1 = new OpenNewAcctPage(driver, wait);
	    openAccount1.printAccountsOverviewTable();
	    test.pass("Printed the account details successfully-After transfer");
    }
}
}