package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ForgotInfo {
	
	WebDriver driver;
    WebDriverWait wait;
    
    
    // Locators
    By forgotLoginLink = By.linkText("Forgot login info?");
    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By address = By.id("address.street");
    By city = By.id("address.city");
    By state = By.id("address.state");
    By zip = By.id("address.zipCode");
    By ssn = By.id("ssn");
    By findLoginBtn = By.xpath("//input[@value='Find My Login Info']");
    
    
    public ForgotInfo(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
    
    // Actions
    public void openForgotLoginPage() {
        driver.findElement(forgotLoginLink).click();
    }

    public void enterCustomerDetails(String fn, String ln, String addr,
                                     String cityName, String st, String zipCode, String ssnNo) {

        driver.findElement(firstName).sendKeys(fn);
        driver.findElement(lastName).sendKeys(ln);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(city).sendKeys(cityName);
        driver.findElement(state).sendKeys(st);
        driver.findElement(zip).sendKeys(zipCode);
        driver.findElement(ssn).sendKeys(ssnNo);
    }

    public void clickFindLoginInfo() {
        driver.findElement(findLoginBtn).click();
    }

    public boolean isSuccessMessageDisplayed() {
        return driver.getPageSource().contains("Your login information was located successfully.");
    }

    public boolean isErrorMessageDisplayed() {
        return driver.getPageSource() .contains("could not be found");            
    }
}

