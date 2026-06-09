package initiate_refund;


import static org.testng.Assert.assertTrue;

import java.awt.AWTException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import CommonMethods.InitiaterefundModulePage;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class RefundModuleTests extends BaseSetup {
	
	
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
	
		
		driver = getDriver();

		driver.manage().window().maximize();
		




		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// CommonUtils.Authonitication_Login();
		CommonUtils.Thread_Sleep(6);
		CommonUtils.AdminLogin(driver);
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Initiate refund_Module.html", "Initiate refund_Module");
		CommonUtils.ModuleName = "Initiate refund_Module";


	}


    @Test(priority = 1)
    public void validateRefundFilters() throws Exception {
    	
    	driver.get(baseUrl+"ViewInitiateRefund");
        InitiaterefundModulePage refund = new InitiaterefundModulePage();
        refund. Clickonsearch();
        Thread.sleep(3000);
        // TC0011634: Verify UI
        assert refund.verifyFilterFields() : "Filter fields missing!";
        
        CommonUtils.captureScreenshot_pass(driver, "Filter Options", "TC0011634_Filter Feilds are displaying like search ,Reason for Refund,Refund Order Status,Refund Payment Type and date filter Options are displaying");
        
        // TC0011640: Filter by Return Reason
        refund.filterByReason("Return");
        refund.filterByDateRange("09 May 2027", "07 May 2026");
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
        Thread.sleep(3000);
        try {
        assertTrue(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_CustomValidator3']")).isDisplayed());
        CommonUtils.captureScreenshot_pass(driver, "Date_Filter", "TC0011647_invalid date range So We Got an Error Message and message is "+driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_CustomValidator3\"]")).getText() );
        }
        catch (Exception e) {
			// TODO: handle exception
        	 CommonUtils.captureScreenshot_fail(driver, "Date_Filter", "TC0011647_invalid date range So We not recived an Error Message ");
		}
        // TC0011646: Date Range Search
        refund.filterByDateRange("01 May 2025", "07 May 2026");
        CommonUtils.scroll_down(driver);
        Assert.assertTrue(driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders\"]/tbody/tr[1]/th[1]")).isDisplayed());
        CommonUtils.captureScreenshot_pass(driver, "Date_Filter", "TC0011646   Filter by valid Date Range then Respected Data Is Showing");
        CommonUtils.scroll_up(driver);
        
        refund.  validateRefundPaymentTypeCOD();
        driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_btnClearAll\"]")).click();
        refund. validatePaymentGateway();
      
    }
    

    @Test(priority = 2)
    public void validateRefundActions() throws Exception {
        InitiaterefundModulePage refund = new InitiaterefundModulePage();
      //  String testOrderId = "FI6219852086"; // From your screenshot
        String testOrderId = driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders\"]/tbody/tr[2]/td[1]")).getText(); // From your screenshot

        // TC0011658: Open View More
        refund.verifyViewMoreDetails(testOrderId);
        
        // TC0011656: Check Video
        refund.verifyVideoLink(testOrderId);
        
        // TC0011661/62: Bulk Selection
        refund.testSelectAllFunctionality();
        
        
    }
    
    @Test(priority = 3)
    public void validateUILayoutAndFilters() throws Exception {
        driver.get(baseUrl+"ViewInitiateRefund");
        InitiaterefundModulePage refund = new InitiaterefundModulePage();
        
        // TC0011634 & TC0011635: UI Check
        refund.verifyFilterFields();
        refund.filterByDateRange("01 May 2025", "07 May 2026");
        Thread.sleep(3000);
        refund.verifyActionButtons();

        // TC0011642: Filter by Status
        refund.filterByStatus("Refund apporve pending");
        
        // TC0011643 : Filter by Status
        refund.filterByStatus("Refund Rejected");
        
        // TC0011649: Reset filters
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnClearAll")).click();
        try {
        String text=driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders\"]/tbody/tr[1]/th[1]")).getText();
        
        CommonUtils.captureScreenshot_fail(driver, "TC0011649_Clear", "Clear all functionlity is not working fine searched data not cleared");
        }
        catch (Exception e) {
			// TODO: handle exception
        	CommonUtils.scroll_down(driver);
        	CommonUtils.captureScreenshot_pass(driver, "TC0011649_Clear", "Clear all functionlity is  working fine searched data  clear");
		}
        
        refund.filterByDateRange("01 May 2025", "07 May 2026");
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnExtract")).click();
        CommonUtils.captureScreenshot_pass(driver, " searched Filter and click on Extract button", "TC0011667_Filterd with date range and click on extract button then File isdownloded check the File data manually");
    }

    @Test(priority = 4)
    public void validateNegativeScenarios() throws Exception {
    	
        InitiaterefundModulePage refund = new InitiaterefundModulePage();
        refund.filterByDateRange("01 May 2025", "07 May 2026");
        
        // TC0011652: Approve without selecting checkboxes
        refund.performActionWithoutSelection("Approve");
        
        // TC0011655: Reject without selecting checkboxes
        refund.performActionWithoutSelection("Reject");
     
        refund. validateRefundGridHeaders();
    }

    @Test(priority = 5)
    public void validateDataAndPagination() throws Exception {
        InitiaterefundModulePage refund = new InitiaterefundModulePage();

      

        // TC0011663 - TC0011666: Change page size and navigate
        refund.testPagination("1");
        
        // TC0011670 - TC0011672: Check formats in grid
        refund.validateGridDataIntegrity();
        
        // TC0011667: Extract Data
        refund.performExtract();
        refund. searchwithinvalid();
        
        CommonUtils.captureScreenshot_fail(driver,"note","Note: The Extract functionality is partially automated. This script verifies only the Extract button's clickability. The extracted file content and other Extract-related validations must be verified manually for this test cases TC0011667, TC0011668, and TC0011669.");
       
    }
}
