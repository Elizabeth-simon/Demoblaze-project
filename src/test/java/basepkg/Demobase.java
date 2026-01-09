package basepkg;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.CartPage;
import pagepkg.HomePage;
import pagepkg.LoginPage;
import pagepkg.PlaceorderandConfirmation;
import pagepkg.ProductPage;
import utensils.Utensils;

public class Demobase {

    public static WebDriver driver;

    public static ExtentSparkReporter reporter;
    public static ExtentReports extent;
    public static ExtentTest test;

    
    public HomePage home;
    public ProductPage product;
    public LoginPage lp;
    public PlaceorderandConfirmation po; 
    public CartPage ct;
    @BeforeTest
    public void setUp() {
        
        reporter = new ExtentSparkReporter("./Reports/DemoblazeReport.html");
        reporter.config().setDocumentTitle("Demoblaze Automation Report");
        reporter.config().setReportName("Functional Test Report");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("OS", "Windows");
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Tester", "Student");

        
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
    }

    
    @BeforeMethod
    public void beforeMethod(Method method) {
        home = new HomePage(driver);
        product = new ProductPage(driver);
        lp=new LoginPage(driver);
        ct=new CartPage(driver);
        po=new PlaceorderandConfirmation(driver);
        test = extent.createTest(method.getName());
    }

    
    @AfterMethod
    public void afterMethod(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getName());
            test.log(Status.FAIL, result.getThrowable());

            
            String path = Utensils.takePageScreenshot(driver, result.getName());
            test.addScreenCaptureFromPath(path);

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed: " + result.getName());
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped: " + result.getName());
        }
    }

    
    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        if (extent != null) {
            extent.flush();
        }
    }
}
