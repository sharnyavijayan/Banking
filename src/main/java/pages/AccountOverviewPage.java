package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountOverviewPage {

    WebDriver driver;
    WebDriverWait wait;

    By accountsOverviewLink = By.linkText("Accounts Overview");
    By accountLinks = By.xpath("//table[@id='accountTable']//a");
    

    public AccountOverviewPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Open Accounts Overview
    public void openAccountsOverview() {
        driver.findElement(accountsOverviewLink).click();
        wait.until(ExpectedConditions.urlContains("overview"));
    }
    
    // Get all account links
       public List<WebElement> getAllAccounts() {
       return wait.until( ExpectedConditions.numberOfElementsToBeMoreThan(accountLinks, 0));
     }

    // Click account by index
    public void clickAccount(int index) {
    	 wait.until(ExpectedConditions.visibilityOfElementLocated(accountLinks));
    	 driver.findElements(accountLinks).get(index).click();
    	
    }

    // Get total account count
    public int getAccountCount() {
    	wait.until(ExpectedConditions.visibilityOfElementLocated(accountLinks));
        return driver.findElements(accountLinks).size();
    }
}
