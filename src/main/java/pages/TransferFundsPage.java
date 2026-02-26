package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransferFundsPage {
	
    WebDriver driver;
    WebDriverWait wait;
    
 // Locators
    By transferFundsLink = By.linkText("Transfer Funds");
    By amountField = By.id("amount");
    By fromAccountDropdown = By.id("fromAccountId");
    By toAccountDropdown = By.id("toAccountId");
    By transferButton = By.xpath("//input[@value='Transfer']");
    By successMessage = By.xpath("//h1[text()='Transfer Complete!']");
    By errorMsg = By.xpath("(//p[contains(@class,'error')])[3]");
    By transferCompleteMsg = By.xpath("//div[@id='showResult']//p");
    //By errorMsg = By.cssSelector(".error");

    
    public  TransferFundsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickTransferFunds() {
    	 wait.until(ExpectedConditions.elementToBeClickable(transferFundsLink)).click();
         wait.until(ExpectedConditions.visibilityOfElementLocated(amountField));
    }
    
    public void enterAmount(String amount) {
        WebElement amt = wait.until( ExpectedConditions.visibilityOfElementLocated(amountField));      
        amt.clear();
        amt.sendKeys(amount);
    }
    public void selectFromAccount(String accountNumber) {
    	WebElement fromDropdown= wait.until(ExpectedConditions.presenceOfElementLocated(fromAccountDropdown));
    	wait.until(driver -> {
	        Select s = new Select(fromDropdown);
	        return s.getOptions().size() > 1;});
        Select select = new Select(driver.findElement(fromAccountDropdown));
        select.selectByValue(accountNumber);
                
    }

    public void selectToAccount(String accountNumber) {
    	WebElement toDropdown=wait.until(ExpectedConditions.presenceOfElementLocated(toAccountDropdown));
    	 wait.until(driver -> {
    	        Select s = new Select(toDropdown);
    	        return s.getOptions().size() > 1; }); 	   
        Select select = new Select(driver.findElement(toAccountDropdown));
        select.selectByValue(accountNumber);
    }
   
    public void clickTransfer() {
        wait.until(ExpectedConditions.elementToBeClickable(transferButton)).click();
    }

    //Success 
    public boolean isTransferSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return driver.findElement(successMessage).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    //error
    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg));
             return driver.findElement(errorMsg).getText().trim();
        } catch (TimeoutException e) {
            return "";
        }
    }
    
    public String getTransferCompleteMessage() {
        try {
            WebElement msg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(transferCompleteMsg));
            return msg.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }
    public String getInternalErrorMessage() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText().trim();        
        } catch (Exception e) {
            return "";
        }
    }
}