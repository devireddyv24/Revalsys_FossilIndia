package Listner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.klm.base.BaseSetup;

public class TestListener implements ITestListener {

    private WebDriver driver;

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
        // Initialize WebDriver here, if not already initialized
        if (driver == null) {
          //  driver = new ChromeDriver();  // Or any other driver
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());
       // BaseSetup.driver.quit();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());
        try {
     //   BaseSetup.driver.quit();
        System.out.println(" Driver closed ");
        }
        catch (Exception e) {
			// TODO: handle exception
		}
       
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // You can implement logic for partial success here if needed.
    }

    @Override
    public void onFinish(ITestContext context) {
        
        // Close the browser after all tests have finished
        if (driver != null) {
          //  driver.quit();
            System.out.println("All tests finished. Closing the browser.");
        }
    }

    @Override
    public void onStart(ITestContext context) {
        // Can be used for any initialization before any tests run
        System.out.println("Test Suite Started.");
    }
}
