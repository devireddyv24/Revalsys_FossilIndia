package CommonMethods;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class RefundPage extends BaseSetup {
	
String Productcode="";
	
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public static String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	
	
	
	
	// Ended Variable
	
	
	
    WebDriver driver;
    WebDriverWait wait;

    // Locators based on the provided screenshot
    By searchBox = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']");
    By searchButton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']"); // Replace with actual ID/XPath if different
    By refundApproveBtn = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnRefundApproveAll']");
    By refundRejectBtn = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnRefundRejectAll']");
    
    public RefundPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public RefundPage() {
       
    }
    
    int refunddata=0;

    /**
     * Common method to search and select a specific order
     * @throws IOException 
     */
    public void searchAndSelectOrder(String orderId) throws IOException {
    	try {
    	driver.get(BaseSetup.baseUrl+"/ViewInitiateRefund");
        // 1. Enter Order Number
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        searchInput.clear();
        searchInput.sendKeys(orderId);

        // 2. Click Search (Assuming the 'SEARCH' button)
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
       

        // 3. Select the checkbox for the specific Order ID in the table
        // This XPath finds the row containing the orderId and clicks the checkbox in the 'Select' column
        CommonUtils.scroll_down(driver);
        String checkboxXpath = "//td[contains(text(),'"+ orderId +"')]/following-sibling::td//input[@type='checkbox']";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(checkboxXpath))).click();
        
    	}
    	catch (Exception e) {
			// TODO: handle exception
    		CommonUtils.scroll_down(driver);
    		
		}
    }
    public void searchwithinvalid() throws IOException {
    	try {
    	driver.get(BaseSetup.baseUrl+"/ViewInitiateRefund");
        // 1. Enter Order Number
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        searchInput.clear();
        searchInput.sendKeys("ABC1234");

        // 2. Click Search (Assuming the 'SEARCH' button)
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
        CommonUtils.captureScreenshot_pass(driver,"TC0011635_TC0011636_TC0011637","TC0011635_TC0011636_TC0011637_Search with Valid Data");

        // 3. Select the checkbox for the specific Order ID in the table
        // This XPath finds the row containing the orderId and clicks the checkbox in the 'Select' column
        CommonUtils.scroll_down(driver);
       
      
        CommonUtils.captureScreenshot_pass(driver,"Search with invalid order id", "TC0011638_Search with invalid Order id");
    	}
    	catch (Exception e) {
			// TODO: handle exception
    		CommonUtils.scroll_down(driver);
    		CommonUtils.captureScreenshot_fail(driver, "Search with invalid order id", "TC0011638_Search with invalid Order id");
		}
    }
    
    
    public void searchAndSelectOrders(String orderId) throws IOException {
    	try {
    	driver.get(BaseSetup.baseUrl+"/ViewInitiateRefund");
        // 1. Enter Order Number
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        searchInput.clear();
        searchInput.sendKeys(orderId);

        // 2. Click Search (Assuming the 'SEARCH' button)
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
        CommonUtils.scroll_down(driver);

        // 3. Select the checkbox for the specific Order ID in the table
        // This XPath finds the row containing the orderId and clicks the checkbox in the 'Select' column
        CommonUtils.scroll_down(driver);
        String checkboxXpath = "//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllCheckboxes']";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(checkboxXpath))).click();
    	}
    	catch (Exception e) {
			// TODO: handle exception
    		CommonUtils.scroll_down(driver);
		}
    }


    /**
     * Method to Approve Refund
     * @throws IOException 
     * @throws InterruptedException 
     */
    public void processRefundApprove(String orderId,String testcase) throws IOException, InterruptedException {
        searchAndSelectOrder(orderId);

        if( driver.findElement(By.xpath("//*[contains(text(),'Refund apporve pending')]")).isDisplayed());{
        	CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver,testcase,testcase+" Order Is Displaying in Initiate refund Module");
  CommonUtils.captureScreenshot_pass(driver, orderId, testcase+"_ In Initiate Refund Module Order Status Is Updated to Refund Approved Pending");
       CommonUtils.scroll_up(driver);
        }
        driver.findElement(refundApproveBtn).click();
        System.out.println("Refund Approved for: " + orderId);
        // Add logic here to handle any confirmation pop-ups
        Thread.sleep(3000);
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "TC0011650_Order updated toRefund Approved Order is removed from Initiate refund module", "TC0011650_Order updated to Refund Approved and Order is removed from Initiate refund module");
    }
    public void ProcessRejectAfterApprove(String orderId,String testcase) throws IOException {
        searchAndSelectOrder(orderId);

        try {
    if(driver.findElement(By.xpath("//*[contains(text(),'Refund Rejected')]")).isDisplayed()) {
    	System.out.println("pass");
    	CommonUtils.scroll_down(driver);
    	CommonUtils.captureScreenshot_pass(driver, orderId,"TC0011653_Order Status Is updated to refund Rejected");
    	CommonUtils.scroll_up(driver);
    }
    
  
        }
        catch (Exception e) {
			// TODO: handle exception
        	System.out.println("Order status is not updated to refund rejected");
		}
        
        driver.findElement(refundApproveBtn).click();
        System.out.println("Refund Approved for: " + orderId);
        // Add logic here to handle any confirmation pop-ups
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "TC0011654", "TC0011654_order is approved in initiated refund module and order is removed from the initiated refund module ");
    }
    
    public void processRefundApprove_Multiple(String orderId,String testcase) throws IOException {
        searchAndSelectOrders(orderId);
        
        
        if( driver.findElement(By.xpath("//*[contains(text(),'Refund apporve pending')]")).isDisplayed());{
        CommonUtils.captureScreenshot_pass(driver,"TC0011637","TC0011637_Searched With Valid Order Id and  respective Order details are Showing");
  CommonUtils.captureScreenshot_pass(driver, orderId, testcase+"_ In Initiate Refund Module Order Status Is Updated to Refund Approved Pending");
        }
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "TC0011651_Selected Multiple Orders in iniitate Refund Module", "TC0011651_Selected Multiple Orders in iniitate Refund Module");
        CommonUtils.scroll_up(driver);
        driver.findElement(refundApproveBtn).click();
        System.out.println("Refund Approved for: " + orderId);
        // Add logic here to handle any confirmation pop-ups
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "TC0011651_Order Status Updated to refund approve in Initiate refund module", "TC0011651_Order Status Updated to refund approve in Initiate refund module and removed Order from Initiate refund module");
    }

    /**
     * Method to Reject Refund
     * @throws IOException 
     * @throws InterruptedException 
     */
    public void processRefundReject(String orderId) throws IOException, InterruptedException {
    	
        searchAndSelectOrder(orderId);
        
        List<WebElement>ordersfirst=driver.findElements(By.xpath("(//td[contains(text(),'"+orderId+"')])"));
        CommonUtils.scroll_down(driver);
        driver.findElement(refundRejectBtn).click();
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtRejectReason']")).sendKeys("rejected");
        driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSubmitReject']")).click();
        System.out.println("Refund Rejected for: " + orderId);
        Thread.sleep(4000);
        List<WebElement>rejcetafter=driver.findElements(By.xpath("(//td[contains(text(),'"+orderId+"')])"));
        if(ordersfirst.size()==rejcetafter.size()) {
        	CommonUtils.scroll_down(driver);
        	 CommonUtils.captureScreenshot_pass(driver, orderId+" _TC0011653 Order Status updated To Return rejected", orderId+" _TC0011653_Order Status updated To Return rejected and No Dublicate Order Was Created");
         	CommonUtils.scroll_up(driver);
        }
        else {
        	CommonUtils.scroll_down(driver);
       	 CommonUtils.captureScreenshot_fail(driver, orderId+" _TC0011653 Order Status not updated To Return rejected or Dublicate order are shown", orderId+" _TC0011653_Order Status not updated To Return rejected or  Dublicate Order Was Created");
        	CommonUtils.scroll_up(driver);
        }
        // Add logic here to handle any confirmation pop-ups
       
    }
    
   
    @Test
    public void Test() throws BiffException, InterruptedException, IOException, AWTException, Exception {
    	driver = getDriver();
		//Scenario_20_OrderPlacing.Ordernumber="FI3427503352";
		driver.navigate().to(omsurl);
		

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// CommonUtils.Authonitication_Login();
		CommonUtils.Thread_Sleep(6);
	    CommonUtils.AdminLogin(driver);
		System.out.println("Scenario  20 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_20_1QCOK_1QCNO.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_20_1QCOdK_1QCNO";
		validateRefundAmounts(driver,"FI4265864221");
    }
    
    
    
    
public static void validateRefundAmounts(WebDriver driver, String expectedOrderNo) throws InterruptedException, BiffException, IOException {
		
		driver.navigate().refresh();
		driver.navigate().to(omsurl);
		
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(expectedOrderNo);
		
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(30000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:" + OrderStatus);
				CommonUtils.scroll_down(driver);
				
		Thread.sleep(4000);
	    double totalCalculatedRefund = 0.0;
	    
	    OrderStatus = OrderStatus.trim();

	    System.out.println("Order Status Is: [" + OrderStatus + "]");

	    if (OrderStatus.equalsIgnoreCase("Refund Initiated") ||
	        OrderStatus.equalsIgnoreCase("MULTIPLE STATUSES") ||
	        OrderStatus.equalsIgnoreCase("REFUND FAILED")||
	        OrderStatus.equalsIgnoreCase("Return Initiated")) {

	        CommonUtils.captureScreenshot_fail(
	                driver,
	                "Refund Approved Status Is Not Updated",
	                "Current Order Status is: " + OrderStatus);

	    }
	    else if (OrderStatus.equalsIgnoreCase("Refund Approved")) {

	        CommonUtils.captureScreenshot_pass(
	                driver,
	                expectedOrderNo + "_RefundApproved",
	                "Refund Approved status is updated successfully. Current Order Status is: " + OrderStatus);

	    }
	    else {

	        Thread.sleep(3000);
	        CommonUtils.captureScreenshot_fail(
	                driver,
	                expectedOrderNo + "_RefundApproved",
	                "Refund Approved status is updated successfully. Current Order Status is: " + OrderStatus);
	    }
	    
	    System.out.println("Status Length: " + OrderStatus.length());
	    // 3. Handle the Refund Popup Table (Supporting multiple rows)
	    
	    driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnEdit']")).click();

	    // 1. Locate all product rows in the 'ORDER PRODUCT DETAILS' section
	    List<WebElement> productRows = driver.findElements(By.xpath("(//div[@class='col-xs-12 formItem margin-bottom-0']//div[@class='gridveiw-block store-order-grid'])"));
         int j=0;
	    for (WebElement row : productRows) {
	        // Condition: Check if the status contains "Refund"
	        String status = row.findElement(By.xpath(".//span[contains(@id,'StoreProductName')]")).getText();
	        CommonUtils.scrollTo(driver, row);
	        if (status.contains("Refund")) {
	        	j++;
	            // Fetch the highlighted amount text
	            String amountText = row.findElement(By.xpath(".//span[contains(@id,'TotalPrice')]")).getText();
	            System.out.println(amountText);
	            
	            // Clean string (remove ₹, commas, spaces) and convert to double
	            String cleanedAmount=amountText.replace("₹.", "");
	            cleanedAmount.replace(",", "");
	            // cleanedAmount = amountText.replaceAll("[^0-9.]", "");
               
	         // If the string ends with a period from the UI text, remove the last character
	         if (cleanedAmount.endsWith(".")) {
	             cleanedAmount = cleanedAmount.substring(0, cleanedAmount.length() - 1);
	         }

	         // Check if there are still multiple points (e.g., "1200.00.00")
	         if (cleanedAmount.indexOf(".") != cleanedAmount.lastIndexOf(".")) {
	             // Keep only the text before the second decimal point
	             int secondPointIndex = cleanedAmount.indexOf(".", cleanedAmount.indexOf(".") + 1);
	             cleanedAmount = cleanedAmount.substring(0, secondPointIndex);
	         }

	         double amount = Double.parseDouble(cleanedAmount);
	            totalCalculatedRefund += amount;
	        }
	        
	    }
	    if(j==0) {
			CommonUtils.captureScreenshot_fail(driver, "Order Status are Not Updated To Refund Approved", "Order Status are Not Updated To Refund Approved");
		}
       
	    System.out.println("Sum of individual refunded products: " + totalCalculatedRefund);
	    Thread.sleep(3000);
	    Actions act =new Actions(driver);
	    act.moveToElement( driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']"))).perform();
   //   CommonUtils.scrollTo(driver, driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']")));
	    // 2. Click the 'Refund Details' button to open the popup
	    Thread.sleep(3000);
	    try {
	    driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']")).click();
	    Thread.sleep(3000);
	    CommonUtils.captureScreenshot_pass(
                driver,
                expectedOrderNo + "_RefundPopup",
                "Refund popup is opened successfully. Current Order Status is: " + OrderStatus);
	    }
	    catch (Exception e) {
			// TODO: handle exception
	    	CommonUtils.Click( driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']")));
	    	  CommonUtils.captureScreenshot_pass(
	                  driver,
	                  expectedOrderNo + "_RefundPopup",
	                  "Refund popup is opened successfully. Current Order Status is: " + OrderStatus);
		}
	   
	   
	    double popupTotalAmount = 0.0;
	    List<WebElement> popupRows = driver.findElements(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)"));
	  
          for(int i=1;i<popupRows.size();i++) {
	 
        	  
	     //   String orderInRow =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)['"+i+1+"']//td[1]")).getText();
	      //  System.out.println(orderInRow);
	        // Validate against the specific Order Number provided
	     //   if (orderInRow.equalsIgnoreCase(expectedOrderNo)) {
	            // Column 4 is 'Total Refund Amount' based on the screenshot provided
	            String refundVal = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)["+(i+1)+"]//td[4]")).getText();
	         // 1. Remove everything except numbers and the decimal point
	            System.out.println(refundVal+" ghh");
	            String cleanedValue = refundVal.replaceAll("[^0-9.]", "");

	            // 2. Handle trailing dots (e.g., "12300.00.")
	            if (cleanedValue.endsWith(".")) {
	                cleanedValue = cleanedValue.substring(0, cleanedValue.length() - 1);
	            }

	            // 3. Logic to ensure only one decimal point exists
	            if (cleanedValue.contains(".")) {
	                int firstDot = cleanedValue.indexOf(".");
	                int lastDot = cleanedValue.lastIndexOf(".");
	                
	               
	            }

	            // 4. Safe conversion
	            try {
	                popupTotalAmount += Double.parseDouble(cleanedValue);
	            } catch (NumberFormatException e) {
	                System.out.println("Could not parse amount: " + cleanedValue + " from raw text: " + refundVal);
	            }
	        }
	       
	    

	    // 4. Final Validation
	    if (totalCalculatedRefund == popupTotalAmount) {
	        System.out.println("Validation Successful: Sum matches Popup Total (" + popupTotalAmount + ")");
	        CommonUtils.captureScreenshot_pass(driver,"Refund details are Matching", "Refund details are Matching");
	    } else {
	        System.out.println("Validation Failed: Expected " + totalCalculatedRefund + " but found " + popupTotalAmount);
	    }
	    
	    WebElement closepoup=driver.findElement(By.xpath("//*[@id=\"OverlayMultipleRefundDetailsPopup\"]/div/div[1]/a"));
	    CommonUtils.Click(closepoup);
	    
	  //  CommonUtils.captureScreenshot_pass(driver, expectedOrderNo+"1", OrderStatus+ " updated");
	    
	    if(OrderStatus.equalsIgnoreCase("Refund Approved")) {
	    	JavascriptExecutor js = (JavascriptExecutor) driver;

		     js.executeScript(
		             "arguments[0].scrollIntoView({block:'center'});",
		             driver.findElement(By.xpath("//div[@class='view-pro-details']")));
	    	CommonUtils.captureScreenshot_fail(driver,"Order status is Not Updated to Refud completed", "The order status has not yet been updated to Refund Completed. It may take up to 3 days for the order status to be updated to Refund Completed.");
	    }
	    else if(OrderStatus.equalsIgnoreCase("Refund Completed")){
	    	CommonUtils.captureScreenshot_pass(driver,"Order status is Not Updated to Refud completed", "Order Status Is Updated to refund completed");
		}
	  //  driver.findElement(By.xpath("//*[@id=\"OverlayMultipleRefundDetailsPopup\"]/div/div[1]/a")).click();
	    
	}
	

public static void validateRefundAmounts1(WebDriver driver, String expectedOrderNo) throws InterruptedException, BiffException, IOException {
	
	driver.navigate().refresh();
	driver.navigate().to(omsurl);
	
	fi = new File("elementlocators.xls");
	wb = Workbook.getWorkbook(fi);
	s = wb.getSheet("Ordermanagement");

	WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));

	fi = new File("TestData.xls");
	wb = Workbook.getWorkbook(fi);
	s = wb.getSheet("OMS");
	ordernumberfield.clear();
	ordernumberfield.sendKeys(expectedOrderNo);
	
			fi = new File("elementlocators.xls");
			wb = Workbook.getWorkbook(fi);
			s = wb.getSheet("Ordermanagement");
			driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
			Thread.sleep(30000);// click on search buttonThread.sleep(10000);
			fi = new File("elementlocators.xls");
			wb = Workbook.getWorkbook(fi);
			s = wb.getSheet("Ordermanagement");
			String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
			OrderStatus = OrderStatus.replace("STATUS :", "");
			System.out.println("oms status is:" + OrderStatus);
			CommonUtils.scroll_down(driver);
			
	Thread.sleep(4000);
    double totalCalculatedRefund = 0.0;
    
    OrderStatus = OrderStatus.trim();

    System.out.println("Order Status Is: [" + OrderStatus + "]");

    if (OrderStatus.equalsIgnoreCase("Refund Initiated")  ||
        OrderStatus.equalsIgnoreCase("REFUND FAILED")||
        OrderStatus.equalsIgnoreCase("Return Initiated")) {

        CommonUtils.captureScreenshot_fail(
                driver,
                "Refund Approved Status Is Not Updated",
                "Current Order Status is: " + OrderStatus);

    }
    else if (OrderStatus.equalsIgnoreCase("Refund Approved")||
            OrderStatus.equalsIgnoreCase("MULTIPLE STATUSES")) {

        

    
    System.out.println("Status Length: " + OrderStatus.length());
    // 3. Handle the Refund Popup Table (Supporting multiple rows)
    
    driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnEdit']")).click();

    // 1. Locate all product rows in the 'ORDER PRODUCT DETAILS' section
    List<WebElement> productRows = driver.findElements(By.xpath("(//div[@class='col-xs-12 formItem margin-bottom-0']//div[@class='gridveiw-block store-order-grid'])"));
     int j=0;
    for (WebElement row : productRows) {
        // Condition: Check if the status contains "Refund"
        String status = row.findElement(By.xpath(".//span[contains(@id,'StoreProductName')]")).getText();
        CommonUtils.scrollTo(driver, row);
        if (status.equalsIgnoreCase("Refund Approved")) {
        	JavascriptExecutor js = (JavascriptExecutor) driver;

		     js.executeScript(
		             "arguments[0].scrollIntoView({block:'center'});",
		             row.findElement(By.xpath(".//span[contains(@id,'StoreProductName')]")));
        	CommonUtils.captureScreenshot_pass(
                    driver,
                    expectedOrderNo + "_RefundApproved",
                    "Refund Approved status is updated successfully. Current Order Status is: " + OrderStatus +" and Product Status is : "+status);
        	j++;
            // Fetch the highlighted amount text
            String amountText = row.findElement(By.xpath(".//span[contains(@id,'TotalPrice')]")).getText();
            System.out.println(amountText);
            
            // Clean string (remove ₹, commas, spaces) and convert to double
            String cleanedAmount=amountText.replace("₹.", "");
            cleanedAmount.replace(",", "");
            // cleanedAmount = amountText.replaceAll("[^0-9.]", "");
           
         // If the string ends with a period from the UI text, remove the last character
         if (cleanedAmount.endsWith(".")) {
             cleanedAmount = cleanedAmount.substring(0, cleanedAmount.length() - 1);
         }

         // Check if there are still multiple points (e.g., "1200.00.00")
         if (cleanedAmount.indexOf(".") != cleanedAmount.lastIndexOf(".")) {
             // Keep only the text before the second decimal point
             int secondPointIndex = cleanedAmount.indexOf(".", cleanedAmount.indexOf(".") + 1);
             cleanedAmount = cleanedAmount.substring(0, secondPointIndex);
         }

         double amount = Double.parseDouble(cleanedAmount);
            totalCalculatedRefund += amount;
        }
        
    }
    if(j==0) {
    	JavascriptExecutor js = (JavascriptExecutor) driver;

	     js.executeScript(
	             "arguments[0].scrollIntoView({block:'center'});",
	             driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']")));
		CommonUtils.captureScreenshot_fail(driver, "Order Status are Not Updated To Refund Approved", "Order Status are Not Updated To Refund Approved");
	}
   
    System.out.println("Sum of individual refunded products: " + totalCalculatedRefund);
    Thread.sleep(3000);
    Actions act =new Actions(driver);
    act.moveToElement( driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']"))).perform();
//   CommonUtils.scrollTo(driver, driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']")));
    // 2. Click the 'Refund Details' button to open the popup
    Thread.sleep(3000);
    try {
    driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']")).click();
    Thread.sleep(3000);
    CommonUtils.captureScreenshot_pass(
            driver,
            expectedOrderNo + "_RefundPopup",
            "Refund popup is opened successfully. Current Order Status is: " + OrderStatus);
    }
    catch (Exception e) {
		// TODO: handle exception
    	CommonUtils.Click( driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']")));
    	  CommonUtils.captureScreenshot_pass(
                  driver,
                  expectedOrderNo + "_RefundPopup",
                  "Refund popup is opened successfully. Current Order Status is: " + OrderStatus);
	}
   
   
    double popupTotalAmount = 0.0;
    List<WebElement> popupRows = driver.findElements(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)"));
  
      for(int i=1;i<popupRows.size();i++) {
 
    	  
     //   String orderInRow =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)['"+i+1+"']//td[1]")).getText();
      //  System.out.println(orderInRow);
        // Validate against the specific Order Number provided
     //   if (orderInRow.equalsIgnoreCase(expectedOrderNo)) {
            // Column 4 is 'Total Refund Amount' based on the screenshot provided
            String refundVal = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)["+(i+1)+"]//td[4]")).getText();
         // 1. Remove everything except numbers and the decimal point
            System.out.println(refundVal+" ghh");
            String cleanedValue = refundVal.replaceAll("[^0-9.]", "");

            // 2. Handle trailing dots (e.g., "12300.00.")
            if (cleanedValue.endsWith(".")) {
                cleanedValue = cleanedValue.substring(0, cleanedValue.length() - 1);
            }

            // 3. Logic to ensure only one decimal point exists
            if (cleanedValue.contains(".")) {
                int firstDot = cleanedValue.indexOf(".");
                int lastDot = cleanedValue.lastIndexOf(".");
                
               
            }

            // 4. Safe conversion
            try {
                popupTotalAmount += Double.parseDouble(cleanedValue);
            } catch (NumberFormatException e) {
                System.out.println("Could not parse amount: " + cleanedValue + " from raw text: " + refundVal);
            }
        }
       
    

    // 4. Final Validation
    if (totalCalculatedRefund == popupTotalAmount) {
        System.out.println("Validation Successful: Sum matches Popup Total (" + popupTotalAmount + ")");
        CommonUtils.captureScreenshot_pass(driver,"Refund details are Matching", "Refund details are Matching");
    } else {
        System.out.println("Validation Failed: Expected " + totalCalculatedRefund + " but found " + popupTotalAmount);
    }
    try {
    WebElement closepoup=driver.findElement(By.xpath("//*[@id=\"OverlayMultipleRefundDetailsPopup\"]/div/div[1]/a"));
    CommonUtils.Click(closepoup);
    }
    catch (Exception e) {
		// TODO: handle exception
	}
    finally {
    	try {
    	 WebElement closepoup=driver.findElement(By.xpath("//*[@id=\"OverlayMultipleRefundDetailsPopup\"]/div/div[1]/a"));
    	    CommonUtils.Click(closepoup);
    	}
    	catch (Exception e) {
			// TODO: handle exception
		}
	}
    
  //  CommonUtils.captureScreenshot_pass(driver, expectedOrderNo+"1", OrderStatus+ " updated");
    
    if(OrderStatus.equalsIgnoreCase("Refund Approved")) {
    	Thread.sleep(3000);
    	JavascriptExecutor js = (JavascriptExecutor) driver;

	     js.executeScript(
	             "arguments[0].scrollIntoView({block:'center'});",
	             driver.findElement(By.xpath("//div[@class='view-pro-details']")));
    	CommonUtils.captureScreenshot_fail(driver,"Order status is Not Updated to Refud completed", "The order status has not yet been updated to Refund Completed. It may take up to 3 days for the order status to be updated to Refund Completed.");
    }
    else if(OrderStatus.equalsIgnoreCase("Refund Completed")){
    	CommonUtils.captureScreenshot_pass(driver,"Order status is Not Updated to Refud completed", "Order Status Is Updated to refund completed");
	}
  //  driver.findElement(By.xpath("//*[@id=\"OverlayMultipleRefundDetailsPopup\"]/div/div[1]/a")).click();
    
}
    else {
    	System.out.println("Order Status Is Updated  "+OrderStatus);
    	System.out.println(" if and else if statement is not executed");
    }
    
   
}

	


    
    
    
}