package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Homepage {
	WebDriver driver;
    WebDriverWait wait;

    public Homepage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // locator
    By homeIcon = By.xpath("//a[text()='home']");
    By logo = By.xpath(" //img[@class='logo']");
 

    // Click Home
    public void clickHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeIcon)).click();
    }
    
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }
    
    By homeHeading = By.xpath("//h2[text()='Customer Login']");

    public boolean isHomePageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(homeHeading));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}