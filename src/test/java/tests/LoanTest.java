package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import dataprovider.LoginDataProvider;
import pages.LoanPage;
import pages.LoginPage;


public class LoanTest extends BaseTest {
	 @Test(dataProvider = "loginvalid", dataProviderClass =  LoginDataProvider.class)
	
		    public void requestloan(String username,String password) {
				 
			    test.info("Logging in");
			    LoginPage login = new LoginPage(driver, wait);
			    login.login(username, password);
			    test.pass("User logged in successfully");
			    
			    test.info("Loan Request");
		        LoanPage loan = new LoanPage(driver,wait);
		       
		        
		     //Read loan data
		        Object[][] loanData =new LoginDataProvider().getDataloan();
		                
		        for (Object[] row : loanData) {
		        	loan.openRequestLoanlink();

		            String amount      = row[0].toString();
		            String downPayment = row[1].toString();
		            String account     = row[2].toString();
		            String status      = row[3].toString();

		        test.info("Requesting loan | Amount: " + amount);
		        loan.openRequestLoanlink();
		        loan.requestLoan(amount, downPayment, account);
		       
		      
		       //Value from Excel
		        String expected = status.trim().toLowerCase();

		        //Empty case
		        if (expected.equals("empty")) {

		            Assert.assertFalse(loan.isInternalErrorDisplayed(),"Expected internal error but not shown");
		            System.out.println("Empty validation");
		            test.pass("Empty validation-error");
		        }

		        // status
		        else {

		            String actualStatus = loan.getLoanStatus().trim().toLowerCase();
		            System.out.println("DEBUG STATUS = [" + actualStatus + "]");

		            // Approved case
		            if (expected.equals("approved")) {

		               Assert.assertTrue( actualStatus.contains("approved"), "Loan should be approved");
              
		 		       String newAcc = loan.getNewAccountNumber();
		 		       test.info("New Account Number: " + newAcc);
                       Assert.assertFalse(newAcc.isEmpty(), "New account not generated");
		 		       System.out.println("New Account Number: " + newAcc);
		 		       test.pass("Loan Approved");
    
		            }

		            // Any denied-type case
		            else if (expected.contains("insufficient")|| expected.contains("beyond")) {
		                  
		                Assert.assertTrue(actualStatus.contains("denied"), "Loan should be denied");
		                
                        String deniedMsg = loan.getDeniedMessage();
                        Assert.assertFalse(deniedMsg.isEmpty(), "Denied message missing");

                        // Print
                        System.out.println("Loan Denied Message: " + deniedMsg);
                        test.pass("Loan Denied - " + deniedMsg);
		            }

		            else {
		                Assert.fail("Unknown expected value in Excel: " + expected);
		            }
		        }
	       }
	 }
}
