package EntirCancel;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import Excels.Excels;
import FossilIndia_Ordeflow.CancelFromUi;
import Scenario1.Scenario_1_OrderPlacing;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Partial_Cancel extends BaseSetup {
	
	String Productcode="";
	
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public static String SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String SHIPPED = "SHIPPED";	
	public static String DELIVERED = "DELIVERED";
	public OrderPlacing Scenario_2_OrderPlacing;
	public static String MANIFESTFAILURE = "MANIFEST FAILURE";
	public static String CANCELLED = "CANCELLED";
	HashMap<String, String>Before;
	@AfterClass
	public void ended() {
		System.out.println(" Scenario 2 ended");
		try {
			//driver.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_2_OrderPlacing = new OrderPlacing();
		Scenario_2_OrderPlacing.setUp();
		driver.get(baseUrl);
		CommonUtils.AdminLogin(driver);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath2 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1=Scenario_2_OrderPlacing.sheet1;
	
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		//sheet2 = CommonUtils.readExcelSheet(Excels.filepath2 + "myexcel.xls", 0);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin
try {
		CommonUtils.AdminLogin(driver);
}
catch (Exception e) {
	// TODO: handle exception
}
		System.out.println("Scenario 2 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_2_TC0017557/Scenario_2_Delivered_TC0017557.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_2_Delivered_TC001755";

	}
	
	public HashMap<String,String> Inventorycheck(String productcode) throws InterruptedException {
		driver.get(baseUrl + "/ViewInventoryDisplayReport");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).sendKeys(productcode,Keys.ENTER);
		//driver.findElement(By.xpath("//input[@value='Search']")).click();

		Thread.sleep(3000);

		HashMap<String, String> inventory = new HashMap<>();
		List<WebElement> rows = driver.findElements(
		        By.xpath("//*[contains(@class,'viewpage-tbl') and contains(@class,'viewcenter')]//tbody/tr")
		);

		
		System.out.println(rows.size());
		for (int i=1;i<rows.size();i++) {
		    String productCode = driver.findElement(By.xpath("//*[contains(@class,'viewpage-tbl') and contains(@class,'viewcenter')]//tbody/tr["+(i+1)+"]/td[2]")).getText().trim();
		    String stock      = driver.findElement(By.xpath("//*[contains(@class,'viewpage-tbl') and contains(@class,'viewcenter')]//tbody/tr["+(i+1)+"]/td[4]")).getText().trim();
		    inventory.put(productCode, stock);
		}

		
		System.out.println(inventory);
		
		return inventory;
		
		
	}

//	@Test(priority = 1)
	public void Ordernumber_SystemVerified() throws Exception {
		// checking status is updated to system verified form verified status
		// CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")),
		// "visibleText", "WSI UAT");
		Thread.sleep(4000);
//	HashMap<String, String>Before=new HashMap<String, String>(Inventorycheck(Productcode));
		
		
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
		ordernumberfield.sendKeys("FI0442000558");
		for (int i = 0; i <= 10; i++) {
			try {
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
				// Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_2_Delivered", "TC_4",
							"order number found as system verified");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		
		 // Featching the Inventory After Second time assined to store.
		 HashMap<String, String>After=new HashMap<String, String>(Inventorycheck(Productcode));
		// Storing the all the Stores in array list
		 ArrayList<String>storecode=new ArrayList<String>(After.keySet());
		 
	}
	
	@Test
	public void refunddetails() throws Exception {
	//	FSR_Upload_Featch_DataFrom_orderdetail.main(driver);
				
				validateRefundAmounts(driver,"FI2928142484");
				
		
		 
	}
	
	
	public void validateRefundAmounts(WebDriver driver, String expectedOrderNo) throws InterruptedException, BiffException, IOException {
		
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
				driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnEdit']")).click();
		Thread.sleep(4000);
	    double totalCalculatedRefund = 0.0;

	    // 1. Locate all product rows in the 'ORDER PRODUCT DETAILS' section
	    List<WebElement> productRows = driver.findElements(By.xpath("(//div[@class='col-xs-12 formItem margin-bottom-0']//div[@class='gridveiw-block store-order-grid'])"));

	    for (WebElement row : productRows) {
	        // Condition: Check if the status contains "Refund"
	        String status = row.findElement(By.xpath(".//span[contains(@id,'StoreProductName')]")).getText();
	        
	        if (status.contains("Refund")) {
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

	    System.out.println("Sum of individual refunded products: " + totalCalculatedRefund);

	    // 2. Click the 'Refund Details' button to open the popup
	    driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_spnRefundDetails']")).click();

	    // 3. Handle the Refund Popup Table (Supporting multiple rows)
	    Thread.sleep(3000);
	    double popupTotalAmount = 0.0;
	    List<WebElement> popupRows = driver.findElements(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)"));
          for(int i=2;i<popupRows.size()+1;i++) {
	 
        	  
	     //   String orderInRow =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)['"+i+1+"']//td[1]")).getText();
	      //  System.out.println(orderInRow);
	        // Validate against the specific Order Number provided
	     //   if (orderInRow.equalsIgnoreCase(expectedOrderNo)) {
	            // Column 4 is 'Total Refund Amount' based on the screenshot provided
        	  List<WebElement> webelemt=driver.findElements(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)["+i+"]//td[4]"));
	            System.out.println(webelemt);
        	  String refundVal = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)["+i+"]//td[4]")).getText();
	            System.out.println(driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr)["+i+"]//td[4]")));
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
	    
	  //  driver.findElement(By.xpath("//*[@id=\"OverlayMultipleRefundDetailsPopup\"]/div/div[1]/a")).click();
	    
	}
	
	
	
	
//	@Test(priority = 1)
	public void cancelfromui() throws Exception {
         CancelFromUi cancelfromui=new CancelFromUi();
		
		cancelfromui.orderCancelled(Scenario_2_OrderPlacing.Ordernumber);
		
		//verify status changed to CANCELLED
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement searchfield1=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		searchfield1.clear();
		searchfield1.sendKeys(Scenario_2_OrderPlacing.Ordernumber);

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search button
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//check status changed to cancelled
		String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
		OrderStatus=OrderStatus.replace("STATUS: ", "");OrderStatus=OrderStatus.trim();System.out.println(OrderStatus);

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		if(OrderStatus.contains(CANCELLED)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario_7_EntireCancel", "TC_06","order item found as cancelled");
			System.out.println("order item found as cancelled-Pass");
		}
		else
		{
			System.out.println("order item found as cancelled-Fail");
		} 
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(70000);
	//	CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		//Refund initiated
	/*	driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]")).click();
		Thread.sleep(4000);
		String RefundAmount = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple'])/tbody/tr[2]/td[4]"))
				.getText();
		RefundAmount = RefundAmount.replace("₹ ", "");
		if (RefundAmount.equals(sheet1.getCell(44, 26).getContents())) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_7_EntireCancel", "TC_07",
					"Refund details displaying correctly after cancel");
		} else {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_7_EntireCancel", "TC_07",
					"Refund details not displaying correctly after cancel");

		}*/
	}
	
	

	// Helper method to get the current order status
	private String getCurrentOrderStatus() throws Exception {
	    driver.navigate().to(omsurl); // Navigate to the order management system
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
	    ordernumberfield.clear();
	    ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
	    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
	    Thread.sleep(5000); // Wait for the search results
	    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
	    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
	}



}
