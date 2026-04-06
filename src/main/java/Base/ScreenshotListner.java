package Base;

import com.aventstack.extentreports.Status;
import com.fasterxml.jackson.databind.ser.Serializers;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;


public class ScreenshotListner implements ITestListener {
//THIS CODE IS FOR SS IN REPORTS and all this methods is avilable inItestlistnerclass just import it

    public void onTestStart (ITestResult result) {
        BaseTest.test =BaseTest.extent.createTest(result.getName());
    }

    public void onTestFailure(ITestResult result) {

        BaseTest.test.log(Status.FAIL , result.getThrowable());
        captureScreenshot(result,"Fail");

    }
    public void onTestSuccess(ITestResult result) {
        BaseTest.test.log(Status.PASS , result.getThrowable());
        captureScreenshot(result,"Pass");    }

    public void captureScreenshot (ITestResult result , String status) {
        WebDriver driver = ((BaseTest) result.getInstance()).driver;
        try {
            new File("screenshots").mkdirs();
            byte[] src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            String base64 = Base64.getEncoder().encodeToString(src);
            BaseTest.test.addScreenCaptureFromBase64String(base64, result.getName() + "_" + status);
        } catch (Exception e) {
            e.printStackTrace();
            ;
        }

    }




    // THIS CODE IS ONLY FOR SCREENSHOTS

    //@Override
//    public void onTestFailure(ITestResult result){
//        WebDriver driver=((BaseTest) result.getInstance()).driver;
//
//        try{
//            File src= ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//            Files.copy(src.toPath(), Paths.get("screenshots/" + result.getName() + ".png"));
//
//        } catch (IOException e) {
//            e.printStackTrace();}
//        }
//    public void onTestSuccess(ITestResult result){
//        WebDriver driver=((BaseTest) result.getInstance()).driver;
//        try{
//            File src= ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//            Files.copy(src.toPath(), Paths.get("screenshots/" + result.getName() + ".png"));
//
//        } catch (IOException e) {
//            e.printStackTrace();}
//    }
    }


