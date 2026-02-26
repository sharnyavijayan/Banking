package pages;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountTransactionsPage {
	    WebDriver driver;
	    WebDriverWait wait;
	    //By accountType = By.id("accountType");
	    By accountType = By.xpath("//td[normalize-space()='Account Type:']/following-sibling::td");   
	    By periodDropdown = By.id("month");   
	    By typeDropdown = By.id("transactionType");
	    By goButton = By.xpath("//input[@value='Go']");
	    By transactionRows = By.xpath("//table[@id='transactionTable']//tbody/tr");
	    By noTransactionsMsg =By.xpath("//b[text()='No transactions found.']");
	    By transactionTable = By.id("transactionTable");
	   
	            

	 
	    public AccountTransactionsPage(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }
	    
	    
	    public String getAccountType() {
	    	By accountTypeLocator =
	    	        By.xpath("//td[contains(normalize-space(),'Account Type')]/following-sibling::td[1]");

	    	    WebElement typeElement = wait.until(
	    	            ExpectedConditions.presenceOfElementLocated(accountTypeLocator));

	    	    return typeElement.getText().trim();
	    	}

	    // Select period (All, January, February, etc.)
	    public void selectPeriod(String period) {
	        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(periodDropdown))).selectByVisibleText(period);        
	    }

	    // Select transaction type (All, Credit, Debit)
	    public void selectTransactionType(String type) {
	        new Select(driver.findElement(typeDropdown)).selectByVisibleText(type);           
	    }

	    // Click Go
	    public void clickGo() {
	        driver.findElement(goButton).click();
	    }

	    // Print transactions
	    public void printTransactions() {

	        wait.until(ExpectedConditions
	                .numberOfElementsToBeMoreThan(transactionRows, 0));

	        List<WebElement> rows = driver.findElements(transactionRows);

	        for (WebElement row : rows) {
	            List<WebElement> cols = row.findElements(By.tagName("td"));

	            String date = cols.get(0).getText();
	            String description = cols.get(1).getText();
	            String debit = cols.get(2).getText();
	            String credit = cols.get(3).getText();

	            System.out.println(date + " | " + description +
	                    " | Debit: " + debit + " | Credit: " + credit);
	        }
	    }
	    
	    public void waitForAccountDetailsPage() {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(accountType));
	    }
	    
	    

//	    public boolean isNoTransactionMessageDisplayed() {
//	        try {
//	            return driver.findElement(noTransactionsMsg).isDisplayed();
//	        } catch (NoSuchElementException e) {
//	            return false;
//	        }
//	    }
	    
	    public void waitForTransactionResult() {

	    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    	    wait.until(ExpectedConditions.or(
	    	        ExpectedConditions.presenceOfElementLocated(transactionTable),
	    	        ExpectedConditions.presenceOfElementLocated(noTransactionsMsg)
	    	    ));
	    }

//	    public boolean isTransactionTableDisplayed() {
//	        return driver.findElement(transactionTable).isDisplayed();
//	    }
	    
	    public int getTransactionRowCount() {
	        return driver.findElements(transactionRows).size();
      }
	}

