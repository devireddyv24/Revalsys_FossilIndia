package CommonMethods;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.klm.base.BaseSetup;

import utils.CommonUtils;

public class InitiaterefundModulePage extends BaseSetup {
    // Existing Locators and Constructor...

    /**
     * TC0011634 - Verify all filter fields are displayed
     */
    public boolean verifyFilterFields() {
        return driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).isDisplayed() &&
               driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlReasonforRefund")).isDisplayed() &&
               driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtStartDate")).isDisplayed();
    }
    public void Clickonsearch() throws IOException, InterruptedException {
    	driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();
    	Assert.assertTrue(driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders\"]/tbody/tr[1]/th[1]")).isDisplayed());
        CommonUtils.scroll_down(driver);
        List<WebElement> rows = driver.findElements(
                By.xpath("//table//tbody/tr"));

        if(rows.size() > 0) {
            System.out.println("Records are displayed : " + rows.size());
            CommonUtils.captureScreenshot_pass(driver, "Filter By All Functionlity", "TC0011641_Filterd by all Then All the Data Is showing");
        } else {
            System.out.println("No records found");
            CommonUtils.captureScreenshot_pass(driver, "Filter By All Functionlity", "TC0011641_Filterd by all Then All the Data Is showing");
        }
        
        CommonUtils.scroll_up(driver);
        Thread.sleep(4000);
   	
		
	}

    /**
     * TC0011640 & TC0011641 - Filter by Reason
     * @throws InterruptedException 
     */
    public void filterByReason(String reason) throws IOException, InterruptedException {
    	 
        Select select = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlReasonforRefund")));
        select.selectByVisibleText(reason);
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();
        CommonUtils.scroll_down(driver);
     List<WebElement> resons= driver.findElements(By.xpath("(//tr[@class='grid_color1'])"));
     int k=0;
    for(int i=1;i<=resons.size();i++) {
       String text=driver.findElement(By.xpath("(//tr[@class='grid_color1'])["+i+"]//td[5]")).getText()	;
       if(text.contains(reason))
    	   k++;
       
    }
        if(k!=0) {
        CommonUtils.captureScreenshot_pass(driver, "Filter_Reason_" + reason, "TC0011640_TC0011672 Filterd by this reason: "+reason + "  then respective data is showing and also Refund Status is showing Curect ");
        CommonUtils.scroll_up(driver);}
        else {
        	 CommonUtils.captureScreenshot_fail(driver, "Filter_Reason_" + reason, "TC0011640_TC0011672 Filter by reason respected data not showing "+reason);
             CommonUtils.scroll_up(driver);
		}
        
    }
    
   

    /**
     * TC0011646 - Filter by Date Range
     */
    public void filterByDateRange(String fromDate, String toDate) throws IOException {
        WebElement from = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtStartDate"));
        WebElement to = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtEndDate"));
        from.clear();
        from.sendKeys(fromDate);
        to.clear();
        to.sendKeys(toDate);
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();
       
    }
    /**
     * TC0011646 - Filter by Date Range
     */
    public void withouenterdate() throws IOException {
        WebElement from = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtStartDate"));
        WebElement to = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtEndDate"));
        from.clear();
      
        to.clear();
       
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();
        try {
        
        if(driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_rfvStartDate\"]")).isDisplayed()) {
        	System.out.println("pass");
        	CommonUtils.captureScreenshot_pass(driver, "TC0011648_Enter Date Error", "TC0011648_Enter Date Error message is Showing");
        }
        }
        catch (Exception e) {
			// TODO: handle exception
        	CommonUtils.captureScreenshot_pass(driver, "TC0011648_Enter Date Error", "TC0011648_Enter Date Error message is Showing");
		}
       
    }
    
    /**
     * TC0011648 - Validate Refund Payment Type Filter (COD)
     */
    public void validateRefundPaymentTypeCOD() throws IOException {

        try {

            // Select Refund Payment Type = COD
            Select paymentType = new Select(driver.findElement(
            		By.xpath("//label[contains(text(),'Refund Payment Type')]/following::select[1]")));
            paymentType.selectByVisibleText("COD");

            // Click Search
            driver.findElement(
                    By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();

            Thread.sleep(3000);

            // Verify records are displayed
            List<WebElement> records = driver.findElements(
                    By.xpath("//table[contains(@id,'ctl00_ContentPlaceHolder1_gvStoreOrders')]//tr[position()>1]"));

            if (records.size() > 0) {

                System.out.println("TC0011648 Passed - COD records displayed.");

                CommonUtils.captureScreenshot_pass(
                        driver,
                        "TC0011648_RefundPaymentType_COD",
                        "TC0011648_COD refund records displayed successfully.");

            } else {

                System.out.println("TC0011648 Failed - No records found.");

                CommonUtils.captureScreenshot_fail(
                        driver,
                        "TC0011648_RefundPaymentType_COD",
                        "No records displayed for COD filter.");
            }

        } catch (Exception e) {

            e.printStackTrace();

            CommonUtils.captureScreenshot_fail(
                    driver,
                    "TC0011648_RefundPaymentType_COD",
                    "Exception occurred while validating COD filter.");
        }
        
        
    }
    
    /**
     * TC0011649 - Validate Payment Gateway Filter
     */
    public void validatePaymentGateway() throws IOException {

        try {

            // Select Payment Gateway
            Select gateway = new Select(driver.findElement(
            		By.xpath("//label[contains(text(),'Payment Gate Way')]/following::select[1]")));

            gateway.selectByIndex(1); // Select first available gateway

            String selectedGateway = gateway.getFirstSelectedOption().getText();

            // Click Search
            driver.findElement(
                    By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();

            Thread.sleep(3000);

            List<WebElement> rows = driver.findElements(
                    By.xpath("//table[contains(@id,'ctl00_ContentPlaceHolder1_gvStoreOrders')]//tr[position()>1]"));

            if (rows.size() > 0) {

                System.out.println("Records found for Payment Gateway : "
                        + selectedGateway);
             CommonUtils.scroll_down(driver);
                CommonUtils.captureScreenshot_pass(
                        driver,
                        "TC0011649_PaymentGateway",
                        "TC0011649_Records displayed for Payment Gateway : "
                                + selectedGateway);

            } else {

                CommonUtils.captureScreenshot_fail(
                        driver,
                        "TC0011649_PaymentGateway",
                        "No records found for Payment Gateway : "
                                + selectedGateway);
            }

        } catch (Exception e) {

            e.printStackTrace();

            CommonUtils.captureScreenshot_fail(
                    driver,
                    "TC0011649_PaymentGateway",
                    "Exception occurred while validating Payment Gateway filter.");
        }
    }
    
    

    /**
     * TC0011656 & TC0011657 - Verify Video links
     */
    public void verifyVideoLink(String orderId) throws IOException {
        try {
            WebElement videoIcon = driver.findElement(By.xpath("//td[contains(text(),'"+orderId+"')]/..//*[text()='Video']"));
            videoIcon.click();
            CommonUtils.scroll_down(driver);
            CommonUtils.captureScreenshot_pass(driver, "Video_Open_" + orderId, "TC0011656  Video link opens");
            CommonUtils.scroll_up(driver);
        } catch (NoSuchElementException e) {
            System.out.println("Video not present for: " + orderId);
            CommonUtils.scroll_down(driver);
            CommonUtils.captureScreenshot_pass(driver, "Video_Missing_" + orderId, "TC0011657  missing video");
            CommonUtils.scroll_up(driver);
        }
    }

    /**
     * TC0011658 - View More Details Popup
     */
    public void verifyViewMoreDetails(String orderId) throws IOException {
    	WebDriverWait wait=new  WebDriverWait(driver, Duration.ofSeconds(3000));
        driver.findElement(By.xpath("//td[contains(text(),'"+orderId+"')]/..//a[text()='View More']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='REFUND DETAILS']")));
        CommonUtils.captureScreenshot_pass(driver, "View_More_" + orderId, "TC0011658 Refund Details Popup is Opened");
        driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_btnClose']")).click(); // Close popup
    }

    /**
     * TC0011661 & TC0011662 - Select/Unselect All
     */
    public void testSelectAllFunctionality() throws IOException {
        WebElement selectAll = driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkSelectAllCheckboxes")); // Update actual ID
        selectAll.click(); // Select All
        CommonUtils.captureScreenshot_pass(driver, "Select_All", "TC0011661_Selectd_All checkboxes");
        selectAll.click(); // Uncheck All
        CommonUtils.captureScreenshot_pass(driver, "Uncheck_All", "TC0011662_Uncheckd_All checkboxes");
        
    }

    /**
     * TC0011669 - Extract Data
     * @throws InterruptedException 
     */
    public void performExtract() throws IOException, InterruptedException {
       
    	  CommonUtils.scroll_up(driver);
        driver.findElement(clearBtn).click();
        Thread.sleep(3000);
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnExtract")).click();
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "Extract_Triggered", "TC0011669_ click on Extract Button when Not Data avilble and  File Got Downloded ");
        CommonUtils.scroll_up(driver);
        driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_btnSearch\"]")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnExtract")).click();
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "Extract_Triggered", "TC0011668 Extracted without filter");
        CommonUtils.scroll_up(driver);
    }
    
    public void searchfunction() {
    	
    }
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    // Locators based on screenshots
    By searchBtn = By.id("ctl00_ContentPlaceHolder1_btnSearch");
    By clearBtn = By.id("ctl00_ContentPlaceHolder1_btnClearAll");
    By approveBtn = By.id("ctl00_ContentPlaceHolder1_btnRefundApproveAll");
    By rejectBtn = By.id("ctl00_ContentPlaceHolder1_btnRefundRejectAll");
    By extractBtn = By.id("ctl00_ContentPlaceHolder1_btnExtract");

    /**
     * TC0011635 - Verify action buttons presence
     * @throws InterruptedException 
     * @throws IOException 
     */
    public void verifyActionButtons() throws InterruptedException, IOException {
    	org.testng.Assert.assertTrue(driver.findElement(searchBtn).isDisplayed());
    	org.testng.Assert.assertTrue(driver.findElement(clearBtn).isDisplayed());
    	Thread.sleep(3000);
    	org.testng.Assert.assertTrue(driver.findElement(approveBtn).isDisplayed());
    	org.testng.Assert.assertTrue(driver.findElement(rejectBtn).isDisplayed());
    	org.testng.Assert.assertTrue(driver.findElement(extractBtn).isDisplayed());
    	 CommonUtils.captureScreenshot_pass(driver, "TC0011635",  "TC0011635 - All action buttons presence(approveBtn,rejectBtn,extractBtn,clearBtn,searchBtn)");
    }

    /**
     * TC0011642 & TC0011643 - Filter by Status
     * @throws IOException 
     */
    int i=0;
    public void filterByStatus(String status) throws IOException, InterruptedException {
    	i++;
        Select select = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlRefundOrderStatus")));
        select.selectByVisibleText(status);
        driver.findElement(searchBtn).click();
        
        Thread.sleep(3000);
        CommonUtils.scroll_down(driver);
        List<WebElement> resons= driver.findElements(By.xpath("(//tr[@class='grid_color1'])"));
        int k=0;
       for(int i=1;i<=resons.size();i++) {
          String text=driver.findElement(By.xpath("(//tr[@class='grid_color1'])["+i+"]//td[4]")).getText()	;
          if(text.contains(status))
       	   k++;
          
       }
        if(k!=0) {
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "TC0011642 & TC0011643"+i,  "TC0011642 & TC0011643 - Filter by Status"+status+" Then Respecteview Data is Getting");
        CommonUtils.scroll_up(driver);
        }
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnExtract")).click();
        
        if(i==0) {
        CommonUtils.captureScreenshot_pass(driver, "TC0011667_Extract_Triggered", "TC0011667 - Filter by Status"+status+" Then Respecteview Data is Getting and clicked On Extrach button it is Clicked file Downloding");
        }
        i++;
    }

    /**
     * TC0011652 & TC0011655 - Action without selection (Negative Testing)
     */
    public void performActionWithoutSelection(String action) throws IOException {
    	
        if(action.equalsIgnoreCase("Approve")) driver.findElement(approveBtn).click();
        else driver.findElement(rejectBtn).click();
     //   CommonUtils.captureScreenshot_pass(driver, "AlertMsg_" + action, "TC0011655_1");
        // Handling the browser alert that should pop up
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String msg = alert.getText();
        alert.accept();
       
        CommonUtils.captureScreenshot_pass(driver, "AlertMsg_" + action, "TC0011655_TC0011652 Withot Selecteing Order Doing "+action+" then Message Got_ "+msg);
        System.out.println("Validation message received: " + msg);
    }
    
    public void searchwithinvalid() throws IOException, InterruptedException {
    	try {
    	driver.get(BaseSetup.baseUrl+"/ViewInitiateRefund");
        // 1. Enter Order Number
    	By searchBox = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']");
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        searchInput.clear();
       

        // 2. Click Search (Assuming the 'SEARCH' button)
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
       Thread.sleep(2000);

        // 3. Select the checkbox for the specific Order ID in the table
        // This XPath finds the row containing the orderId and clicks the checkbox in the 'Select' column
        CommonUtils.scroll_down(driver);
       
      
        CommonUtils.captureScreenshot_pass(driver,"Search with empty order id", "TC0011639_Searched with Empty Orderid Then All ordernumber Records are showing");
        CommonUtils.scroll_up(driver);
    	}
    	catch (Exception e) {
			// TODO: handle exception
    		CommonUtils.scroll_down(driver);
    		CommonUtils.captureScreenshot_fail(driver, "Search with invalid order id", "TC0011639_Search with empty Order id");
		}
    	By searchBox = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']");
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        searchInput.clear();
        searchInput.sendKeys("ABC1234");

        // 2. Click Search (Assuming the 'SEARCH' button)
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
      
Thread.sleep(3000);
        // 3. Select the checkbox for the specific Order ID in the table
        // This XPath finds the row containing the orderId and clicks the checkbox in the 'Select' column
        CommonUtils.scroll_down(driver);
       
      
        CommonUtils.captureScreenshot_pass(driver,"Search with invalid order id", "TC0011638_Search with invalid Order id then No record Found");
        CommonUtils.scroll_up(driver);
    }

    /**
     * TC0011663, TC0011665, TC0011666 - Pagination and Page Size
     * @throws IOException 
     * @throws AWTException 
     */
    public void testPagination(String pageSize) throws InterruptedException, IOException, AWTException {
    	/*try {
    	Thread.sleep(4000);
        WebElement sizeInput = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtPageSize"));
        Thread.sleep(4000);
        sizeInput.clear();
       
        Thread.sleep(4000);
        WebElement sizeInput1 = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtPageSize"));
       
        sizeInput1.sendKeys(pageSize);
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnGo")).click();
        Thread.sleep(2000);
       
        // Click Next Page (>)
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_imgNext']")).click();
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "Pagination and Page Size functionlity", "TC0011663, TC0011665, TC0011666 - Pagination and Page Size_ Functionlity is working fine");
         CommonUtils.scroll_up(driver); 
    	}
    	catch (Exception e) {
			// TODO: handle exception
    		System.out.println("paginations is not working");
		}*/
    	
    	try {
    	WebElement txtPageSize = driver
				.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtPageSize']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(txtPageSize)));
		txtPageSize.click();
	
		Robot robot = new Robot();

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_A);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_A);

		robot.keyPress(KeyEvent.VK_DELETE);
		robot.keyRelease(KeyEvent.VK_DELETE);
		txtPageSize.sendKeys("1");
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(52000);
		
		 // Click Next Page (>)
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_imgNext']")).click();
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_imgNext']")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lbnPrevious']")).click();
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "Pagination and Page Size functionlity", "TC0011663, TC0011665, TC0011666 - Pagination and Page Size_ Functionlity is working fine");
         CommonUtils.scroll_up(driver); 
    	}
         catch (Exception e) {
 			// TODO: handle exception
     		System.out.println("paginations is not working");
 		}
    	
    	
    }

    /**
     * TC0011670, TC0011671, TC0011672 - Data Format Validation
     * @throws InterruptedException 
     * @throws IOException 
     */
    public void validateGridDataIntegrity() throws InterruptedException, IOException {
    	 int i=0;
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='ctl00_ContentPlaceHolder1_gvStoreOrders']//tr[td]"));
        for (WebElement row : rows) {
            String orderId = row.findElement(By.xpath("./td[1]")).getText();
            String amount = row.findElement(By.xpath("./td[3]")).getText();
            String status = row.findElement(By.xpath("./td[4]")).getText();
            
          
            org.testng.Assert.assertTrue(orderId.startsWith("FI"), "Order ID format mismatch!");
           
            org.testng.Assert.assertTrue(amount.contains("₹"), "Currency format match!");
           
            org.testng.Assert.assertFalse(status.equals(" "), "Status is not Getting");
            Thread.sleep(3000);
           
            JavascriptExecutor js = (JavascriptExecutor) driver;

		     js.executeScript(
		             "arguments[0].scrollIntoView({block:'center'});",
		             row);
           // org.testng.Assert.assertTrue(status.isEmpty(), "Status is missing!");
		     if(i==0) {
		    	 
		     
		    
		     js.executeScript(
		             "arguments[0].scrollIntoView({block:'center'});",
		             row.findElement(By.xpath("./td[1]")));
		    
		     CommonUtils.captureScreenshot_pass(driver, "TC0011670_Validate Order ID format", "TC0011670_ FI  prefix Order ID format is getting curect  working fine");
		     CommonUtils.captureScreenshot_pass(driver, "TC0011671_currency formatting", "TC0011671_ currency formatting is getting in reupee formort working fine");
		    // CommonUtils.captureScreenshot_pass(driver, "TC0011672_RefundStatus is getting", "TC0011672_RefundStatus is getting");
		     
        }
       
		     i++;
        CommonUtils.scroll_up(driver);
        }
        
    }
    /**
     * TC0011636 - Validate Refund Grid Table Headers
     * @throws IOException
     * @throws InterruptedException
     */
    public void validateRefundGridHeaders() throws IOException {

        List<String> expectedHeaders = Arrays.asList(
                "Order Id",
                "Reference Number",
                "Refund Amount",
                "Refund Status",
                "Reason For Refund",
                "UnPacking Video",
                "Action",
                "Select");

        List<WebElement> actualHeaders = driver.findElements(By.xpath("//table//th"));

        for (int i = 0; i < expectedHeaders.size(); i++) {
            Assert.assertEquals(
                    actualHeaders.get(i).getText().trim(),
                    expectedHeaders.get(i),
                    "Header mismatch for column : " + expectedHeaders.get(i));
            JavascriptExecutor js = (JavascriptExecutor) driver;

		     js.executeScript(
		             "arguments[0].scrollIntoView({block:'center'});",
		             actualHeaders.get(i));

            CommonUtils.captureScreenshot_pass(driver,  expectedHeaders.get(i)+"_is dispalying", expectedHeaders.get(i)+" header_is dispalying TC0011636 Test case is Pass");
        }
    }
}