package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import dataprovider.LoginDataProvider;
import pages.AccountDetailsPage;
import pages.AccountOverviewPage;
import pages.AccountTransactionsPage;
import pages.LoginPage;
import pages.OpenNewAcctPage;

public class Account extends BaseTest {
	 @Test(dataProvider = "loginvalid", dataProviderClass =  LoginDataProvider.class)
	    public void verifyAcctOpen(String username,String password) throws InterruptedException  {
			 
		    test.info("Logging in");
		    LoginPage login = new LoginPage(driver, wait);
		    login.login(username, password);
		    Assert.assertTrue(login.isAccountsOverviewDisplayed(),"Login failed, cannot verify session timeout");
		    test.pass("User logged in successfully");
		    
		    test.info("Opening Accounts");
		    OpenNewAcctPage openAccount = new OpenNewAcctPage(driver, wait);
		    openAccount.clickOpenNewAcct();
		    
		    //SAVINGS Account
		    openAccount.selectAccountType("SAVINGS");
		    openAccount.selectFromAccount(0);
		    openAccount.clickOpenNewAccount();
		    Assert.assertTrue(openAccount.isAccountOpened(),"Account savings not opened");
		    test.pass("Opened savings account successfully");
		    
		    //CHECKING Account
		    openAccount.clickOpenNewAcct();
		    openAccount.selectAccountType("CHECKING");
		    openAccount.selectFromAccount(0);
		    openAccount.clickOpenNewAccount();
		    Assert.assertTrue(openAccount.isAccountOpened(),"Account savings not opened");
		    test.pass("Opened checking account successfully");
		  
		    //Open AccountOverview and print the table
		    test.info("Opening AccountsOverview link");
		    AccountOverviewPage overview = new AccountOverviewPage(driver,wait);
		    overview.openAccountsOverview();
		    openAccount.printAccountsOverviewTable();
		    test.pass("Printed the account details successfully");
		    
		    //Print the account details
		    test.info("Details of transactions");
		    
		    overview.openAccountsOverview();

		    int accountCount = overview.getAccountCount();
		    System.out.println("Total accounts: " + accountCount);

		    // Loop through all accounts
		    for (int i = 0; i < accountCount; i++) {

		        overview.openAccountsOverview();
		        overview.clickAccount(i);
		        
		        test.info("Printing account details for account " + (i + 1));
		        AccountDetailsPage accountDetails = new AccountDetailsPage(driver, wait);
		        accountDetails.waitForAccountDetailsPage();
		        accountDetails.printAccountDetails();
		        
		        Object[][] monthTypeData = new LoginDataProvider().getData3();
		        
		        AccountTransactionsPage transactions = new AccountTransactionsPage(driver,wait);
		        
		        System.out.println("===== Account " + (i + 1) + " =====");

		        for (Object[] row : monthTypeData) {

		            String month = row[0].toString();
		            String type  = row[1].toString();

		            test.info("Checking Month: " + month + " | Type: " + type);

		            transactions.selectPeriod(month);
		            transactions.selectTransactionType(type);
		            transactions.clickGo();
		            transactions.waitForTransactionResult();
		            Thread.sleep(2000);
		            int rowCount = transactions.getTransactionRowCount();
		           
		            if (rowCount == 0) {
		            	 System.out.println("No Transactions Found"  + month + " | Type: " + type);
		                test.pass("No transactions found");
		            } else {
		            	System.out.println("Transactions Found"  + month + " | Type: " + type);
		                test.pass("Transactions found ");
		                transactions.printTransactions();
		                test.pass("Transactions validated for "  + month + " - " + type);
		            }

		        }
		    }
	 }
}

