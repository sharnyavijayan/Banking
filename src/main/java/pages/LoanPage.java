package pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoanPage {


    WebDriver driver;
    WebDriverWait wait;

    // Loan form fields
    By loanAmount = By.id("amount");
    By downPayment = By.id("downPayment");
    By fromAccount = By.id("fromAccountId");
    By applyNowBtn = By.xpath("//input[@value='Apply Now']");
    By status = By.id("loanStatus");
    By errorMessage = By.xpath("//div[@id='loanRequestDenied']/p");
    By approvalMsg = By.xpath("//p[contains(text(),'approved')]");
    By newAccountNumber = By.xpath("//b[contains(text(),'Your new account number')]/following-sibling::a");
    By requestLoanlink = By.linkText("Request Loan");
    By internalErrorMsg = By.xpath("//h1[text()='Error!']/following-sibling::p");

    public LoanPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
    
    public void openRequestLoanlink() {
        driver.findElement(requestLoanlink).click();
       // wait.until(ExpectedConditions.urlContains("requestloan"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loanAmount));
    }

    public void requestLoan(String amount, String down, String account) {
        driver.findElement(loanAmount).clear();
        driver.findElement(loanAmount).sendKeys(amount);

        driver.findElement(downPayment).clear();
        driver.findElement(downPayment).sendKeys(down);
        new Select(driver.findElement(fromAccount)).selectByValue(account);
        driver.findElement(applyNowBtn).click();
    }
    

    public String getLoanStatus() {
        try {
            WebDriverWait shortWait =
                    new WebDriverWait(driver, java.time.Duration.ofSeconds(5));

            shortWait.until(ExpectedConditions.visibilityOfElementLocated(status));

            String text = driver.findElement(status).getText().trim();
            System.out.println("UI Loan Status = [" + text + "]");
            return text;

        } catch (Exception e) {
            System.out.println("Loan status element NOT found");
            return "NOT_FOUND";
        }
    }
    public String getApprovalMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(approvalMsg));
        return driver.findElement(approvalMsg).getText().trim();
    }

    public String getDeniedMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
        return driver.findElement(errorMessage).getText().trim();
    }
    
    public String getNewAccountNumber() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountNumber));
        return driver.findElement(newAccountNumber).getText().trim();
    }
    
    public boolean isInternalErrorDisplayed() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, java.time.Duration.ofSeconds(2));
            shortWait.until(ExpectedConditions.presenceOfElementLocated(internalErrorMsg));
            return driver.findElement(internalErrorMsg).isDisplayed();
        }
        catch (Exception e) {
            return false;
        }
    }
}

