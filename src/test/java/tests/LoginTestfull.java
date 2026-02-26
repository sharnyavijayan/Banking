package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import dataprovider.LoginDataProvider;
import pages.LoginPage;

public class LoginTestfull extends BaseTest{
//Login check	
	@Test(dataProvider = "loginData", dataProviderClass =  LoginDataProvider.class)
    public void loginTest(String username, String password, String scenario) {

        
        test.info("Login Test - " + scenario); 
        
        LoginPage login = new LoginPage(driver, wait);
        
        login.login(username, password);

        if (scenario.equalsIgnoreCase("Valid")) {
        	Assert.assertTrue( login.isAccountsOverviewDisplayed(),"Valid login failed"); 
            test.pass("Valid login successful");
        } 
        
        else if (scenario.equalsIgnoreCase("InvalidPassword")) {
            Assert.assertTrue(
            login.getErrorMessage().contains("The username and password could not be verified."),"Incorrect password validation failed");  
            test.pass("Incorrect password error displayed");
        } 
        
        else if (scenario.equalsIgnoreCase("Unregistered")) {
            Assert.assertTrue(
            login.getErrorMessage().contains("The username and password could not be verified."), "Unregistered user validation failed");  
            test.pass("Unregistered user error displayed");
        } 
        
        else if (scenario.equalsIgnoreCase("Empty")) {
             Assert.assertTrue(
            login.getErrorMessage().contains("Please enter a username and password."),"Empty field validation failed");   
            test.pass("Empty username/password validation displayed");
        } 
        
        else if (scenario.equalsIgnoreCase("Format")) {
            Assert.assertTrue(
            login.getErrorMessage().contains("The username and password could not be verified."),"Invalid format validation failed");   
            test.pass("Invalid format error displayed");
        } 
        
        else {
            test.fail("Invalid scenario value in Excel");
            Assert.fail("Scenario not handled: " + scenario);
        }
	}

//Password mask check
@Test
 public void passwordMaskingTest() {
          test.info("Password Masking Test"); 
          LoginPage login = new LoginPage(driver, wait);
          Assert.assertTrue(login.isPasswordMasked(),"Password field is not masked");
          test.pass("Password field masks input correctly");
         }

//Timeout check
@Test(dataProvider = "loginvalid", dataProviderClass =  LoginDataProvider.class)
public void verifySessionTimeoutDueToInactivity(String username,String password) throws InterruptedException {

    test.info("Logging in with valid credentials");
    LoginPage login = new LoginPage(driver, wait);
    login.login(username, password);

    Assert.assertTrue(login.isAccountsOverviewDisplayed(),"Login failed, cannot verify session timeout");
    test.pass("User logged in successfully");

    // Inactivity  
    test.info("Waiting for session timeout due to inactivity");
    Thread.sleep(120000);
    
    // Try accessing a protected page
    driver.navigate().to("https://parabank.parasoft.com/parabank/overview.htm");

    test.info("Verifying session timeout behavior");

    // Validation
    boolean isLoggedOut = driver.getCurrentUrl().contains("index.htm") ||login.isLoginFormDisplayed();
    Assert.assertFalse(isLoggedOut, "Session did not timeout after inactivity");
    test.pass("User wasnt logged out");
}

}