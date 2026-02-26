package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import dataprovider.LoginDataProvider;
import pages.ContactPage;


public class ContactTest extends BaseTest{
	@Test(dataProvider = "support", dataProviderClass = LoginDataProvider.class)
	public void verifyContactFormSubmission(
	        String name,
	        String email,
	        String phone,
	        String message,
	        String expectedResult) {
		
	    test.info("Customer support");
	    ContactPage contact = new ContactPage(driver,wait);
	    contact.opencontactUslink();

	    contact.fillContactForm(name, email, phone, message);
	    contact.clickSend();

	    if (expectedResult.equalsIgnoreCase("SUCCESS")) {

	        Assert.assertTrue(contact.isSuccessDisplayed(),"Success message not displayed for valid input");
	        
	        System.out.println("Form submitted successfully");
	        System.out.println(contact.getThankYouMessage());
	        System.out.println(contact.getContactMessage());

	        } 
	    else {

	        Assert.assertTrue(contact.isAnyValidationErrorDisplayed(),"Validation error not displayed for invalid input");
	        System.out.println("Validation errors displayed as expected");
	    }
	    test.pass("Customer support - message checked");
	}
	
}
