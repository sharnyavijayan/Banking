package base;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    public static ExtentSparkReporter html;
	public static ExtentReports report=null;
	public static ExtentTest test=null;

    @BeforeSuite
    public void startReport() {
       
    	html = new ExtentSparkReporter("C:\\Users\\sharn\\eclipse-workspace\\BankingFin\\TestReport.html");
    	report=	new ExtentReports();
    	report.attachReporter(html);
    }
    
    @Parameters("browser")
    @BeforeMethod
    public void setup(@Optional("chrome") String browser,Method method) {
        test=report.createTest(method.getName());

    	switch (browser.toLowerCase()) {

        case "chrome":
            driver = new ChromeDriver();
            break;

        case "firefox":
            driver = new FirefoxDriver();
            break;

        default:
            throw new IllegalArgumentException(
                    "Browser not supported: " + browser);
    }

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get("https://parabank.parasoft.com/parabank/index.htm ");
        test.info("Application launched");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        }
        else if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
        }
        else {
            test.skip("Test Skipped");
        }

        driver.quit();
    }

    @AfterSuite
    public void endReport() {
        report.flush();
    }
}

