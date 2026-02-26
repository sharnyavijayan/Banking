package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;

public class UIPage extends BaseTest {
	WebDriver driver;
    WebDriverWait wait;
    
    public UIPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
    
    //locator
    By heading = By.xpath("//h1[@class=\"title\"]  | //h2[text()='Customer Login'] ");

    public String getFontFamily() {
       return driver.findElement(heading).getCssValue("font-family");
      }

    public String getFontSize() {
      return driver.findElement(heading).getCssValue("font-size");
    }

    public String getTextAlignment() {
    return driver.findElement(heading).getCssValue("text-align");
    }
}
