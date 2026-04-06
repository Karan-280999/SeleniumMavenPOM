package Base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import java.time.Duration;

@Listeners(Base.ScreenshotListner.class)
public class BaseTest {

    public static ExtentReports extent =ExtentReportmanager.getReportObject();
    public static ExtentTest test;

    protected WebDriver driver;

    @BeforeMethod
    public void setup(){
             driver= new ChromeDriver();
             driver.manage().window().maximize();
             driver.get("https://www.amazon.in/");
             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }


    @AfterMethod

    public void tearDown(){
        extent.flush();
        if (driver != null){
           //driver.close();
            driver.quit();
        }
    }
}
