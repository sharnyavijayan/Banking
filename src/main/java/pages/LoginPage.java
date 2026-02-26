package pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    // Locators
	     By usernameField = By.name("username");
	     By passwordField = By.name("password");
	     By loginButton = By.xpath("//input[@value='Log In']");
	     By acctOverview=By.id("showOverview");   
	     By errorMsg = By.cssSelector("#rightPanel .error");
	    
	    
	    

	     public LoginPage(WebDriver driver, WebDriverWait wait) {
	         this.driver = driver;
	         this.wait = wait;
	     }

	    public void enterUsername(String username) {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
	                
	    }

	    public void enterPassword(String password) {
	        driver.findElement(passwordField).sendKeys(password);
	    }

	    public void clickLogin() {
	        driver.findElement(loginButton).click();
	    }

	    public void login(String username, String password) {
	        enterUsername(username);
	        enterPassword(password);
	        clickLogin();
	    }
	    
	    public boolean isAccountsOverviewDisplayed() {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(acctOverview)).isDisplayed();    
	             
	    }
        public String getErrorMessage() {
             wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg));
             return driver.findElement(errorMsg).getText().trim();
        }
	    
	    public boolean isPasswordMasked() {
	        wait.until(ExpectedConditions.presenceOfElementLocated(passwordField));
	        return driver.findElement(passwordField).getAttribute("type") .equals("password");
	    }
	    
	    public boolean isLoginFormDisplayed() {
	        return driver.findElements(By.name("username")).size() > 0
	            && driver.findElements(By.name("password")).size() > 0;
	    }
	    
	}


