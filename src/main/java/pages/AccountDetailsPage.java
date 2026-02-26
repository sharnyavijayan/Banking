package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountDetailsPage {
	
	    WebDriver driver;
	    WebDriverWait wait;


	    By accountDetailsBlock = By.id("accountDetails");
	    By accountId = By.id("accountId");
	    By accountType = By.id("accountType");
	    By balance = By.id("balance");
	    By availableBalance = By.id("availableBalance");

	    public AccountDetailsPage(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }

	    // Wait for Account Details page
	    public void waitForAccountDetailsPage() {
	        wait.until(ExpectedConditions.urlContains("activity.htm"));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(accountDetailsBlock));
	    }

	    public String getAccountNumber() {
	        wait.until(ExpectedConditions.not(
	                ExpectedConditions.textToBe(accountId, "")     ));
	        return driver.findElement(accountId).getText().trim();
	    }

	    public String getAccountType() {
	        wait.until(ExpectedConditions.not( ExpectedConditions.textToBe(accountType, "")));
	        return driver.findElement(accountType).getText().trim();
	    }

	    public String getBalance() {
	        wait.until(ExpectedConditions.not( ExpectedConditions.textToBe(balance, "")));
	        return driver.findElement(balance).getText().trim();
	    }

	    public String getAvailableBalance() {
	        wait.until(ExpectedConditions.not(  ExpectedConditions.textToBe(availableBalance, "") ));
	        return driver.findElement(availableBalance).getText().trim();
	    }

	    public void printAccountDetails() {
	        System.out.println("----- ACCOUNT DETAILS -----");
	        System.out.println("Account Number : " + getAccountNumber());
	        System.out.println("Account Type   : " + getAccountType());
	        System.out.println("Balance        : " + getBalance());
	        System.out.println("Available      : " + getAvailableBalance());
	    }
	}