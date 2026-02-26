package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenNewAcctPage {

    WebDriver driver;
    WebDriverWait wait;
    
    // By locators
    By openNewAcctLink = By.linkText("Open New Account");
    By accountTypeDropdown = By.id("type");
    By fromAccountDropdown = By.id("fromAccountId");
    By openNewAccountBtn = By.xpath("//input[@value='Open New Account']");
    By accountOpenedMsg = By.xpath("//p[contains(text(),'Congratulations')]");
    
//    By accountsOverviewLink = By.linkText("Accounts Overview");
    By accountsTable = By.id("accountTable");
    By tableRows = By.xpath("//table[@id='accountTable']/tbody/tr");

    public OpenNewAcctPage(WebDriver driver,WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        
    }
    public void clickOpenNewAcct() {
        driver.findElement(openNewAcctLink ).click();
    }
    
    // Select SAVINGS or CHECKING dynamically
    public void selectAccountType(String accountType) {
        Select select = new Select(driver.findElement(accountTypeDropdown));
        select.selectByVisibleText(accountType.toUpperCase());
    }

    // Select funding account
    public void selectFromAccount(int index) {
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	    wait.until(ExpectedConditions.presenceOfElementLocated(fromAccountDropdown));
    	    Select select = new Select(driver.findElement(fromAccountDropdown));
    	    wait.until(driver -> select.getOptions().size() > 0);
    	    select.selectByIndex(index);
    }

    // Click Open New Account
    public void clickOpenNewAccount() {
        driver.findElement(openNewAccountBtn).click();
    }

    // Verify success
    public boolean isAccountOpened() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountOpenedMsg)).isDisplayed();      
    }
    
//    public void openAccountsOverview() {
//        driver.findElement(accountsOverviewLink).click();
//        wait.until(ExpectedConditions.urlContains("overview"));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(accountsTable));
//    }

    // Print Account Overview table
    public void printAccountsOverviewTable() {
    	wait.until(ExpectedConditions.visibilityOfElementLocated(accountsTable));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tableRows, 0));
        

        List<WebElement> rows = driver.findElements(tableRows);
        System.out.println("Rows found: " + rows.size());
        System.out.println("----- ACCOUNT OVERVIEW TABLE -----");

        for (WebElement row : rows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));

            for (WebElement col : cols) {
                System.out.print(col.getText() + " | ");
               }
            System.out.println();
        }
   }
}

