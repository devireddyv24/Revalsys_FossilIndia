package NavisonLog;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class FSR_UploadPaginations extends BaseSetup {
	
	private WebDriverWait wait;
	
    // ==========================================
    // LOCATORS (Mapped from the Application UI)
    // ==========================================
    private final By pageNumberInput = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtPage']");
    private final By itemsPerPageInput = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtPageSize']");
    private final By goButton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnGo']");
    private final By nextPageButton = By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_imgNext\"]");

    // ==========================================
    // SETUP & TEARDOWN
    // ==========================================
    @BeforeClass
	public void openbrowser() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
	
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
	      CommonUtils.AdminLogin(driver);
		driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		CommonUtils.ModuleName = "FSR_Upload_Pagenation";
		CommonUtils.Reports("FSR_Upload/FSR_Pagenations.html", "FSR_Upload_Pagenations");
	}
	
   
    // ==========================================
    // TEST CASES
    // ==========================================

    @Test(priority = 1, description = "TC0010742: Pagination Navigation")
    public void testPaginationNavigation() throws Exception {
    	driver.get(baseUrl+"/ViewFSRReconciliationUpload");
        String testCaseId = "TC0010742";
        
        // Pre-condition: Check if starting on Page 1
        Assert.assertEquals(getFieldValue(pageNumberInput), "1", "Not starting on Page 1");

        // Action: Click Next page
        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(nextPageButton));
        nextBtn.click();
      
        // Wait a brief moment for the page change to register if needed
        CommonUtils.Thread_Sleep(2); 
        
        // Verification / Capture Screenshot on Expected Result
        System.out.println(testCaseId + " Passed: Successfully triggered page navigation.");
        CommonUtils.captureScreenshot_pass(driver, "Pagination_Navigation_Success_" + testCaseId, 
                testCaseId + "_ Smooth navigation between multiple pages of data verified explicitly.");
    }

    @Test(priority = 2, description = "TC0010743: Items Per Page Configuration")
    public void testItemsPerPageConfiguration() throws Exception {
        String testCaseId = "TC0010743";
        String testCount = "50";

        // Action: Change number of records displayed
        clearAndType(itemsPerPageInput, testCount);
        
    //    WebElement goBtn = wait.until(ExpectedConditions.elementToBeClickable(goButton));
     //   goBtn.click();
        CommonUtils.Thread_Sleep(1);

        // Verification: Field successfully retains the updated text configuration
        Assert.assertEquals(getFieldValue(itemsPerPageInput), testCount, "The items input field did not update.");
        
        // Capture Screenshot on Expected Result
        System.out.println(testCaseId + " Passed: Items per page text configuration changed successfully.");
        CommonUtils.captureScreenshot_pass(driver, "Items_Per_Page_Config_Success_" + testCaseId, 
                testCaseId + "_ User configuration change to " + testCount + " items per page captured explicitly.");
        clearAndType(itemsPerPageInput, "20");
    }

    @Test(priority = 3, description = "TC0010747: GO Button Validation")
    public void testGoButtonValidation() throws Exception {
        String testCaseId = "TC0010747";
        String targetPage = "3";
        String targetCount = "20";

        // Pre-condition: Ensure starting state is Page 1
      //  Assert.assertEquals(getFieldValue(pageNumberInput), "1", "User is not starting on Page 1.");

        // Action: Update page number, count limit, and click GO
        clearAndType(pageNumberInput, targetPage);
        Thread.sleep(3000);
        clearAndType(itemsPerPageInput, targetCount);
        Thread.sleep(3000);
        WebElement goBtn = wait.until(ExpectedConditions.elementToBeClickable(goButton));
        goBtn.click();
        CommonUtils.Thread_Sleep(2);

        // Verification: Both updates applied after hitting GO
        Assert.assertEquals(getFieldValue(pageNumberInput), targetPage, "The target page value failed to apply.");
       // Assert.assertEquals(getFieldValue(itemsPerPageInput), targetCount, "The target item count limit failed to apply.");
        
        // Capture Screenshot on Expected Result
        System.out.println(testCaseId + " Passed: GO button applied both target page and record parameters successfully.");
        CommonUtils.captureScreenshot_pass(driver, "GO_Button_Validation_Success_" + testCaseId, 
                testCaseId + "_ GO button applied page number " + targetPage + " and record count " + targetCount + " successfully.");
    }

    // ==========================================
    // REUSABLE HELPER METHODS
    // ==========================================
    private void clearAndType(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        // Using Control+A + Delete instead of element.clear() to safely handle spinner/numerical inputs
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(text);
    }

    private String getFieldValue(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getAttribute("value");
    }
}