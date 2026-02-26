package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactPage {
	

	    WebDriver driver;
	    WebDriverWait wait;
	    
       //Loactors
	    By name = By.id("name");
	    By email = By.id("email");
	    By phone = By.id("phone");
	    By message = By.id("message");
	    By sendBtn = By.xpath("//input[@value='Send to Customer Care']");

	    // Validation messages
	    By contactUslink = By.linkText("Contact Us");
	    By nameError = By.xpath("//span[text()='Name is required.']");
	    By emailError = By.xpath("//span[text()='Email is required.']");
	    By phoneError = By.xpath("//span[text()='Phone is required.']");
	    By messageError = By.xpath("//span[text()='Message is required.']");

	    // Success message
	    By successMsg = By.xpath("//h1[text()='Customer Care']");
	    By thankYouMsg = By.xpath("//p[contains(text(),'Thank you')]");
	    By contactMsg = By.xpath("//p[contains(text(),'will be contacting you')]");

	    public ContactPage(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }
	    
	    public void opencontactUslink() {
	        driver.findElement(contactUslink).click();
	        wait.until(ExpectedConditions.urlContains("contact"));
	    }

	    
	    public void fillContactForm(String n, String e, String p, String m) {
	        driver.findElement(name).clear();
	        driver.findElement(email).clear();
	        driver.findElement(phone).clear();
	        driver.findElement(message).clear();

	        if (!n.isEmpty()) driver.findElement(name).sendKeys(n);
	        if (!e.isEmpty()) driver.findElement(email).sendKeys(e);
	        if (!p.isEmpty()) driver.findElement(phone).sendKeys(p);
	        if (!m.isEmpty()) driver.findElement(message).sendKeys(m);
	    }

	    public void clickSend() {
	        driver.findElement(sendBtn).click();
	    }

	    public boolean isSuccessDisplayed() {
	        return driver.findElements(successMsg).size() > 0;
	    }

	    public boolean isAnyValidationErrorDisplayed() {
	        return driver.findElements(nameError).size() > 0 ||
	               driver.findElements(emailError).size() > 0 ||
	               driver.findElements(phoneError).size() > 0 ||
	               driver.findElements(messageError).size() > 0;
	    }
	    
	    public String getThankYouMessage() {
	        return driver.findElement(thankYouMsg).getText();
	    }

	    public String getContactMessage() {
	        return driver.findElement(contactMsg).getText();
	    }
	}

