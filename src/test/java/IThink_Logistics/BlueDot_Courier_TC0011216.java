package IThink_Logistics;

import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import utils.CommonUtils;

public class BlueDot_Courier_TC0011216 extends BaseSetup {
    public String orderNo;
    public String orderDate;
    public String customerName;
    public String mobile;
    public String email;
    public String billingAddress;
    public String shippingAddress;
    public String paymentMode;
    public String ShippingCharges;
    public String CODCharges;
    public String AWBnumber;
    public String couriername;
    public String Orderdate;
    public String Orderid="FI7984626495";  //  Every Time Change the Order Number which is assined to Wher house
    public Map<String, ProductDetails> productMap = new HashMap<>();
    
    
    @Test
    public void test() throws Exception {
    	
    	
    	validateStoreOrderInvoice1(Orderid);
    }
    
    
    
    public static String getLatestDownloadedFilePath(String downloadPath) {
        File dir = new File(downloadPath);
        long endTime = System.currentTimeMillis() + 15000; // 15 second timeout

        while (System.currentTimeMillis() < endTime) {
            File[] files = dir.listFiles((d, name) -> name.toLowerCase().endsWith(".pdf"));
            
            if (files != null && files.length > 0) {
                // Sort to get the absolute newest file
                Arrays.sort(files, Comparator.comparingLong(File::lastModified).reversed());
                return files[0].getAbsolutePath();
            }
            
            try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        }
        return null; // Return null if no PDF appears within timeout
    }
    
    
    
 
    public String validateStoreOrderInvoice() throws Exception {
        // ... [Previous logic to click download] ...
        
        // 1. Ensure the directory path is exact
        String downloadFolder = "C:\\Downloads\\InvoicePDF"; 
        
        // 2. Fetch latest PDF (the helper now handles the waiting/timeout)
        String filePath = getLatestDownloadedFilePath(downloadFolder);
        
        if (filePath != null) {
            System.out.println("Successfully found latest invoice: " + filePath);
            
            // 3. Read PDF
           // String pdfText = PdfReader.readPdf(filePath);
            
            // 4. Pass the fetched OrderDetails and pdfText to validation
            // Assuming 'order' was created by readStoreOrderDetails(driver)
          //  validateInvoiceData(order, pdfText); 
            
        } else {
            // This triggers if the file doesn't appear within the 15s timeout
            CommonUtils.captureScreenshot_fail(driver, "Invoice_Download", "TC_Download_01", "PDF_Not_Found_In_Folder");
            Assert.fail("No PDF file found in " + downloadFolder + " after waiting 15 seconds.");
        }
        
        return filePath;
    }
    
    
    public static String Convertiondate(String inputDateStr) {
        // Your input string from the system
       // String inputDateStr = "11 May 2026 10:47 AM";

        // 1. Define the format of your input string
        // 'MMM' is for short month names (May, Jun, etc.)
        // 'hh' is for 12-hour format, 'a' is for AM/PM marker
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy hh:mm a", Locale.ENGLISH);

        // 2. Parse the input string into a LocalDateTime object
        LocalDateTime date = LocalDateTime.parse(inputDateStr, inputFormatter);

        // 3. Define the desired output format (11-05-2026)
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // 4. Format the date
        String formattedDate = date.format(outputFormatter);

        // Result: 11-05-2026
        System.out.println("Formatted Date for PDF Validation: " + formattedDate);
        return formattedDate;
    }

    
    public BlueDot_Courier_TC0011216 readStoreOrderDetails(WebDriver driver) throws Exception {
           Thread.sleep(4000);
        BlueDot_Courier_TC0011216 od = new BlueDot_Courier_TC0011216();

        od.orderNo = driver.findElement(By.xpath("//*[text()='Order No']/../following-sibling::span")).getText();
        od.orderDate = driver.findElement(By.xpath("//*[text()='Order Date']/following-sibling::span")).getText();
        od.customerName = driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblSFirstName']")).getText();
        od.mobile = driver.findElement(By.xpath("//*[@*='ctl00_ContentPlaceHolder1_lblBmobile']")).getText();
        od.email = driver.findElement(By.xpath("//*[@*='ctl00_ContentPlaceHolder1_lblCustomerEmail']")).getText();
        od.billingAddress = driver.findElement(By.xpath("//*[@*='ctl00_ContentPlaceHolder1_lblCustomerName']/../..//span[@id='ctl00_ContentPlaceHolder1_lblBillingAddressText']/following::div[@class='col-xs-12 padding-0'][1]")).getText();
        od.shippingAddress = driver.findElement(By.xpath("//*[@*='ctl00_ContentPlaceHolder1_lblCustomerEmail']/../..//span[@id='ctl00_ContentPlaceHolder1_lblShippingAddress']/following::div[@class='col-xs-12 padding-0'][1]")).getText();
        od.paymentMode = driver.findElement(By.xpath("//label[text()='Payment Mode']/following-sibling::span")).getText();
        od.ShippingCharges = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblShippingCharges']")).getText();
        od.CODCharges = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblCODCharges']")).getText();
        od.AWBnumber=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber']")).getText();
        Thread.sleep(3000);
      //  od.couriername=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblCourierName']")).getText();
      WebElement courier = driver.findElement(
    	        By.id("ctl00_ContentPlaceHolder1_lblCourierName"));

      od.couriername = courier.getAttribute("textContent").trim();

    	System.out.println(od.couriername);
           
            
            JavascriptExecutor js = (JavascriptExecutor) driver;

		     js.executeScript(
		             "arguments[0].scrollIntoView({block:'center'});",
		             driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblCourierName']")));
        try {
        	System.out.println(od.couriername);

            Assert.assertEquals(od.couriername, "BlueDart");

            CommonUtils.captureScreenshot_pass(
                    driver,
                    "Order is assigned to BlueDart Courier",
                    "TC0011216_Order_is_assigned_to_BlueDart_Courier");

            System.out.println("Courier Name Verified Successfully");

        } catch (AssertionError e) {

            CommonUtils.captureScreenshot_fail(
                    driver,
                    "Courier assignment validation failed",
                    "TC0011216_Courier_Assignment_Failed");

            System.out.println("Courier Name Verification Failed");

            throw e;
        }
      
        od.orderDate=Convertiondate(driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblOrderDate']")).getText());
        System.out.println(od.billingAddress);
        List<WebElement> products = driver.findElements(By.xpath("((//div[@class='gridveiw-block store-order-grid']/../../..//tr)//a[contains(@id,'btnInvoicePdf')])"));

        for (WebElement p : products) {

        	String productText = p.findElement(
        		    By.xpath("./../../../..//span[contains(@id,'lblPID')]/parent::span"))
        		    .getText();

        		String productCode = productText
        		        .replace("PID :", "")
        		        .split("/")[0]
        		        .trim();

        		System.out.println(productCode);
          //  int qty = Integer.parseInt(p.findElement(By.xpath(".//span[contains(text(),'Qty')]")).getText().replace("Qty :", "").trim());
            double amount = CommonUtil.convertAmount(
                    p.findElement(By.xpath("./../../../..//span[contains(@id, 'lblTotalPrice')]")).getText()
            );

            // If same product appears twice → Sum qty & amount
            if (od.productMap.containsKey(productCode)) {
                ProductDetails existing = od.productMap.get(productCode);
              //  existing.quantity += qty;
                existing.amount += amount;
            } else {
                od.productMap.put(productCode, new ProductDetails(productCode,1, amount));
            }
        }

        return od;
    }
    
    public void validateInvoiceData(BlueDot_Courier_TC0011216 od, String pdfText) throws IOException {
    	// Initialize a StringBuilder to collect all validation results for the report
    	StringBuilder validationReport = new StringBuilder();
    	boolean isTestFailed = false;

    //	try {
    	    // 1. Basic Header Validation
    	    checkField("Order No "+od.orderNo, od.orderNo, pdfText, validationReport);
    	    checkField("Customer Name", od.customerName, pdfText, validationReport);
    	    checkField("Mobile", od.mobile, pdfText, validationReport);
    	    checkField("AWB Number", od.AWBnumber, pdfText, validationReport);
    	    checkField("Courier Name", od.couriername, pdfText, validationReport);
    	    checkField("TC0010680_Orderdate", od.orderDate,"TC0010680 " +pdfText, validationReport);
    	    
    	    // 2. Address Validation (First Line)
    	    checkField("TC0010677_Billing Address", od.billingAddress.split("\n")[0],"TC0010677 "+pdfText, validationReport);
    	    checkField("TC0010678_Shipping Address", od.shippingAddress.split("\n")[0], "TC0010678 "+pdfText, validationReport);

    	    // 3. Charges Validation
    	    int shippingCharges = Integer.parseInt(od.ShippingCharges.replace("₹.", "").replace(".00", "").trim());
    	    int codCharges = Integer.parseInt(od.CODCharges.replace("₹.", "").replace(".00", "").trim());
    	    
    	    checkField("TC0010693_Shipping Charges", String.valueOf(shippingCharges), pdfText, validationReport);
    	    checkField("TC0010694_COD Charges", String.valueOf(codCharges), pdfText, validationReport);

    	    // 4. Product Loop Validation
    	    int calculatedTotalAmount = 0;
    	    for (ProductDetails p : od.productMap.values()) {
    	        checkField("TC0010681_Product Code " + p.productCode, p.productCode,"TC0010681_ "+ pdfText, validationReport);
    	        checkField("Quantity for " + p.productCode, String.valueOf(p.quantity), pdfText, validationReport);
    	        
    	        int amountAsInt = (int) p.amount;
    	        calculatedTotalAmount += amountAsInt;
    	     // Method 1: Using DecimalFormat (Most Precise for your exact string)
    	        DecimalFormat df = new DecimalFormat("##,##,###.00");
    	        String formattedAmount = "₹" + df.format(amountAsInt); 

    	        System.out.println(formattedAmount); // Output: ₹24,495.00
    	        checkField("TC0010682_TC0010683_Amount for_" + p.productCode, formattedAmount, pdfText, validationReport);
    	    }

    	    // 5. Grand Total Validation
    	    int finalGrandTotal = calculatedTotalAmount + codCharges + shippingCharges;
    	    
    	    
    	 // Method 1: Using DecimalFormat (Most Precise for your exact string)
    	    DecimalFormat df = new DecimalFormat("##,##,###.00");
    	    String  totalStr = "₹" + df.format(finalGrandTotal); 

    	    System.out.println(finalGrandTotal); // Output: ₹24,495.00
    	    totalStr = String.valueOf( totalStr);
    	    
    	    // Manual check for Final Total to trigger specific screenshot logic
    	    if (pdfText.contains(totalStr)) {
    	        validationReport.append("PASS: Grand Total matched: ").append(totalStr).append("\n");
    	        CommonUtils.captureScreenshot_pass(driver, "Grand Total Is Getting Valid_TC0010689_TC0010703", "Grand Total Is Getting Valid_TC0010689_TC0010703", 
    	            "Grand Total Is Getting Valid_TC0010689");
    	    } else {
    	        isTestFailed = true;
    	        validationReport.append("FAIL: Grand Total mismatch. Expected: ").append(totalStr).append("\n");
    	        System.out.println("Fail: Grand Total mismatch");
    	        CommonUtils.captureScreenshot_fail(driver, "Grand Total Is Getting not Valid_TC0010689", "Grand Total Is Getting not Valid_TC0010689", 
        	            "Grand Total Is Getting not Valid_TC0010689");
    	    }

    //	} catch (Exception e) {
    	 //   System.out.println("Error during PDF Validation: " + e.getMessage());
    	//    isTestFailed = true;
    	 //   CommonUtils.captureScreenshot_fail(driver, "PDF Validation failed_Verifyed", "PDF Validation failed_Verifyed");
    	//}

    	// Final Assertion to mark the test result in TestNG/JUnit
    	//Assert.assertFalse(isTestFailed, "PDF Validation failed for one or more fields. Check console logs.");
    	//CommonUtils.captureScreenshot_pass(driver, "PDF Validation pass_Verifyed", "PDF Validation pass_Verifyed");
    	    
    	    validateStaticInvoiceData(pdfText);
    	    
        
        
    }
    
    public static void validateStaticInvoiceData(String pdfText) throws IOException {
        StringBuilder staticReport = new StringBuilder();
        boolean isStaticFailed = false;

        // 1. Normalize the PDF text: removes newlines and extra spaces for stable matching
        String normalizedPdf = pdfText.replaceAll("\\s+", " ").trim();

        // 2. Define static strings (I've added the address and declaration from your console output)
        String[] expectedStaticData = {
            "Fossil India Pvt Ltd",
            "PAN No : ABCDE1234F_Test",
            "CIN No : U18101KA2007PTC071705_Test",
            "RCM Not Applicable",
            "Original For Buyer",
            "Tax - Invoice",
            "Declaration : The goods sold as part of this shipment are intended for end-user consumption and not for retail sale.",
            "C/o Mahindra Logistics Ltd. 1st Floor, No 103, PB Soft-Tech, Sy no. 41, Plot no 25, Electronic City Phase II Industrial area, Begur, Hobli, Bangalore, Karnataka – 560100.",
            "Authorised Signatory"
        };

        System.out.println("--- Starting Static Data Validation ---");

        // 3. Loop and Validate against normalized text
        for (String staticText : expectedStaticData) {
            // We normalize the search string too just in case of formatting in the code
            String cleanExpected = staticText.replaceAll("\\s+", " ");
            
            if (normalizedPdf.contains(cleanExpected)) {
                staticReport.append("PASS: Found: [").append(cleanExpected.substring(0, Math.min(20, cleanExpected.length()))).append("...]\n");
            } else {
                isStaticFailed = true;
                staticReport.append("FAIL: Missing: [").append(cleanExpected).append("]\n");
                System.err.println("Static Data Missing: " + cleanExpected);
            }
        }
        
        String text="Logo is displayed clearly; “Original for Buyer” text appears correctly; “Tax Invoice” heading and “RCM Not Applicable” label are present; the address matches the fulfillment location; GSTIN corresponds to the specific warehouse; and the phone/fax numbers are correct.";

        // 4. Reporting Logic with Cleaned Screenshot Messages
        if (!isStaticFailed) {
            // Using a safe string for the screenshot filename
            CommonUtils.captureScreenshot_pass(driver, "Invoice_Validation", "TC0010673_TC0010674_Static_Data_Is_Getting_Correct",text);
            System.out.println("All static data verified successfully.");
        } else {
            // Only pass the first 50 chars of the report to the screenshot to avoid Windows filename errors
            String shortReport = staticReport.toString().length() > 50 ? "Mismatch_Detected" : staticReport.toString();
            CommonUtils.captureScreenshot_fail(driver, "Invoice_Validation__", "TC_Static_01", shortReport);
            
            Assert.fail("Static data validation failed. Check console for missing elements.");
        }
    }
    
 
    
    
    
    
    /**
     * Helper method to validate fields without stopping the script execution
     * @throws IOException 
     */
    private void checkField(String fieldName, String expectedValue, String pdfText, StringBuilder report) throws IOException {
String input = expectedValue;
        
        if (input == null || input.isEmpty()) {
            System.out.println(input);
            return;
        }

        // Method: Capitalize first letter
        String formatted = input.substring(0, 1).toUpperCase() + input.substring(1);

        // Result: Vamshi
        System.out.println("Original: " + input);
        System.out.println("Formatted: " + formatted);
        
        expectedValue=formatted;
        if (pdfText.contains(expectedValue)) {
            report.append("PASS: ").append(fieldName).append(" [").append(expectedValue).append("] found.\n");
            CommonUtils.captureScreenshot_pass(driver, fieldName+" getting validated"  , fieldName+" is getting correctly validated in the invoice");
        } else {
            report.append("FAIL: ").append(fieldName).append(" [").append(expectedValue).append("] NOT found.\n");
            System.out.println("Validation Fail: " + fieldName + " expected " + expectedValue);
            CommonUtils.captureScreenshot_fail(driver, fieldName+" getting invalid"  , fieldName+" is getting incorrectly validated in the invoice. Please cross-check manually.");
        }
    }
    
  
    
  
    
  //  @Test
    public void validateStoreOrderInvoice1(String ordernumner) throws Exception {

         driver = getDriver();
        CommonUtils.AdminLogin(driver);
        driver.get(baseUrl+"/ViewOrders");
        Thread.sleep(3000);
        CommonUtils.Reports("IThink Logistics//TC0011216_QeickCome_Order_is_assined_to_Bluedart.html", "IThink Logistics");
		CommonUtils.ModuleName = "IThink Logistics//TC0011216_QeickCome_Order_is_assined_to_Bluedart";
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).sendKeys(ordernumner);
        driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
        Thread.sleep(3000);
        CommonUtils.scroll_down(driver);
        Thread.sleep(3000);
        driver.findElement(By.xpath("//img[@src='Images/edit.gif']")).click();
        CommonUtils.scroll_down(driver);
        // 1. Read UI data
        BlueDot_Courier_TC0011216 order = readStoreOrderDetails(driver);

        // 2. Click Invoice → Download PDF
     WebElement invoice= driver.findElement(By.xpath("((//div[@class='gridveiw-block store-order-grid']/../../..//tr)//a[contains(@id,'btnInvoicePdf')])"));
     Thread.sleep(5000);
     CommonUtils.scrollTo(driver, invoice);
     JavascriptExecutor js = (JavascriptExecutor) driver;

     js.executeScript(
             "arguments[0].scrollIntoView({block:'center'});",
             invoice);

     Thread.sleep(1000);

     invoice.click();
   //  CommonUtils.Click(invoice);
      //  Thread.sleep(5000);
    Thread.sleep(5000);
     
     String filePath = validateStoreOrderInvoice();

       // String filePath = "C:\\Users\\vamshidhar\\Downloads\\invoicedetails-fi3565835544_11_may_2026_10_52_27_am.pdf";

        // 3. Read PDF
        String pdfText = PdfReader.readPdf(filePath);

        // 4. Validate PDF vs UI
        validateInvoiceData(order, pdfText);

      
    }


public void validateStoreOrderInvoice(String ordernumner) throws Exception {

   //  driver = getDriver();
   // CommonUtils.AdminLogin(driver);
    driver.get(baseUrl+"/ViewOrders");
    Thread.sleep(3000);
 //   CommonUtils.Reports("Invoice//PDF_Invoicedata Validation.html", "Invoicedata Validation");
//	CommonUtils.ModuleName = "Invoice//PDF_Invoicedata Validation";
    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).sendKeys(ordernumner);
    driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
    Thread.sleep(3000);
    CommonUtils.scroll_down(driver);
    Thread.sleep(3000);
    driver.findElement(By.xpath("//img[@src='Images/edit.gif']")).click();
    CommonUtils.scroll_down(driver);
    // 1. Read UI data
    BlueDot_Courier_TC0011216 order = readStoreOrderDetails(driver);

    // 2. Click Invoice → Download PDF
 WebElement invoice= driver.findElement(By.xpath("((//div[@class='gridveiw-block store-order-grid']/../../..//tr)//a[contains(@id,'btnInvoicePdf')])"));
 Thread.sleep(5000);
 CommonUtils.scrollTo(driver, invoice);
 JavascriptExecutor js = (JavascriptExecutor) driver;

 js.executeScript(
         "arguments[0].scrollIntoView({block:'center'});",
         invoice);

 Thread.sleep(1000);

 invoice.click();
//  CommonUtils.Click(invoice);
  //  Thread.sleep(5000);
Thread.sleep(5000);
 
 String filePath = validateStoreOrderInvoice();

   // String filePath = "C:\\Users\\vamshidhar\\Downloads\\invoicedetails-fi3565835544_11_may_2026_10_52_27_am.pdf";

    // 3. Read PDF
    String pdfText = PdfReader.readPdf(filePath);

    // 4. Validate PDF vs UI
    validateInvoiceData(order, pdfText);

  
}
}