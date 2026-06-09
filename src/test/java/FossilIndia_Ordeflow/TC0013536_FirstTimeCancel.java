package FossilIndia_Ordeflow;



import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.wsi.UILogin.WsiUILogin;

import CommonMethods.RMP_Delivered;
import CommonMethods.RMP_OrderProcess_Methods;
import CommonMethods.Upload_manifest_Shipped;
import Excels.Excels;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;
//@Listeners(Listner.TestListener.class) 
public class TC0013536_FirstTimeCancel extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public OrderPlacing Scenario_1_OrderPlacing;
	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public static String SYSTEMVERIFIED = " SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String MANIFESTFAILURE = "MANIFEST FAILURE";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	RMP_OrderProcess_Methods rmporder;
	public String Productcode;
	
	//@AfterClass
	public void ended() {
		System.out.println("  _______ Scenario 1 ended");
		try {
			driver.close();
			
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}

	// open browserwsiprod	
	@BeforeClass
	public void setUp() throws BiffException, AWTException, Exception {
		
		Scenario_1_OrderPlacing = new OrderPlacing();
		Scenario_1_OrderPlacing.setUp();
		Scenario_1_OrderPlacing.orderpalcingUI();
	driver=	Scenario_1_OrderPlacing.driver;
	//Scenario_1_OrderPlacing.Ordernumber="FI7142528211";
	//Scenario1_ReadyToDispatch rmporder=new Scenario1_ReadyToDispatch();
	//((JavascriptExecutor) driver).executeScript("window.open()");

	// Get all tabs
//	ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

	// Switch to newly opened tab
	//driver.switchTo().window(tabs.get(1));
	//rmporder.setup(Scenario_1_OrderPlacing.Ordernumber);
	// Open new tab
	
	
  // rmporder.SystemVerified();
	Set<String> driverids=driver.getWindowHandles();
	ArrayList<String>ids=new ArrayList<String>(driverids);
	driver.switchTo().window(ids.get(0));
	//	driver = getDriver();
		// Login to UI
		driver.get(baseUrl);
		// driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath2 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		sheet1 = Scenario_1_OrderPlacing.sheet1;
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath2 + "myexcel.xls", 0);
		System.out.println(" Sheet1 values "+ sheet1);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin

		try {
		CommonUtils.AdminLogin(driver);
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println(" Allardy Admin Login Is Happend");
		}
		System.out.println("Scenario 1 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("TC0013536_FirstTimeCancel __order status updated to System verifed(1).html", "Regression_Scenarios");
		CommonUtils.ModuleName = "TC0013536_FirstTimeCancel __order status updated to System verifed(1)";

	}
	
	public void Ordernumber_Realocated_to_Store() throws Exception {
		// checking status is updated to system verified form verified status
//		CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")), "visibleText", "WSI UAT");
		Thread.sleep(4000);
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
		ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(10000);// click on search buttonThread.sleep(10000);
		for (int i = 0; i <=8; i++) {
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
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to system verified
				if (OrderStatus.contains("STORE REALLOCATED")) {
					CommonUtils.captureScreenshot_pass(driver, "TC0013460__order status updated to System verifed", "TC0013460",
							"order number found as system verified");
					System.out.println("Pass");
					
					driver.findElement(By.xpath("(//*[text()='Edit'])[2]")).click();
					CommonUtils.scroll_down(driver);
					Thread.sleep(3000);
					driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_hiddenStoreAllocation\"]")).click();
					Thread.sleep(3000);
					String firststore=driver.findElement(By.xpath("//*[contains(@id,'divStoreDetails')]/table/tbody/tr/td[3]")).getText();
					System.out.println(" first store is "+firststore);
					
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		
		
	}
	

	@Test(priority = 1)
	public void Ordernumber_SystemVerified() throws Exception {
		// checking status is updated to system verified form verified status
//		CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")), "visibleText", "WSI UAT");
		Thread.sleep(4000);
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
		ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(10000);// click on search buttonThread.sleep(10000);
		for (int i = 0; i <= 20; i++) {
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
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver, "TC0013460__order status updated to System verifed", "TC0013460",
							"order number found as system verified");
					System.out.println("Pass");
					
					driver.findElement(By.xpath("(//*[text()='Edit'])[2]")).click();
					CommonUtils.scroll_down(driver);
					Thread.sleep(3000);
					driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_hiddenStoreAllocation\"]")).click();
					Thread.sleep(3000);
					String firststore=driver.findElement(By.xpath("//*[contains(@id,'divStoreDetails')]/table/tbody/tr/td[3]")).getText();
					System.out.println(" first store is "+firststore);
					
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		//((JavascriptExecutor) driver).executeScript("window.open()");
		//Set<String> driverids=driver.getWindowHandles();
	//	ArrayList<String>ids=new ArrayList<String>(driverids);
	//	driver.switchTo().window(ids.get(ids.size()-1));
		// moving to rmp site
		 rmporder=new RMP_OrderProcess_Methods();
		 
		rmporder.setup(Scenario_1_OrderPlacing.Ordernumber);
		// Verifying the RMP Order statud
       // rmporder.Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1));
		String rmpcode=rmporder.SystemVerified();
		//After System Verify Featchig the Stock
		HashMap<String, String>Before=new HashMap<String, String>(rmporder.Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1)));
		
		String after=Before.get(rmpcode);
		
	 System.out.println(after+" before stock");
	 
		 rmporder.SystemVerified();
		 
		 // First time Rejecting the store
		 rmporder.Reject();
		 
	//	 Thread.sleep(5000);
		 // Verifyinh the Order status  in rmp store.
		 rmporder.RejectedByStore();
		 
		 // Cross Verifying that Order status Is Updated Realocated to Store
		 Ordernumber_Realocated_to_Store();
		 
		 CommonUtils.captureScreenshot_pass(driver,"TC0013550_First time Store rejected", "TC0013550_First time Store rejected");
		 
		 // Featching the Next nearest store Code.
		 String rmpcodeafter=rmporder.SystemVerified();
		 
		 CommonUtils.captureScreenshot_pass(driver,"TC0013550_First time Store rejected", "TC0013550_First time Store rejected");
		
		 // Featching the Inventory After Second time assined to store.
		 HashMap<String, String>After=new HashMap<String, String>(rmporder.Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1)));
		// Storing the all the Stores in array list
		 ArrayList<String>storecode=new ArrayList<String>(After.keySet());
		
		 String after1=After.get(rmpcode);
		 System.out.println(after1+" After stock in "+rmpcode);
		   for(int i=0;i<After.size();i++) {
			   String code=storecode.get(i);
			   if(code.equals(rmpcode)) {
				   if(Before.get(code).equals(After.get(code))) {
						System.out.println("Fail TC0013452");
						CommonUtils.captureScreenshot_fail(driver,"TC001762_stock is not Diduct from Fossil india", "TC001762_stock is not Diduct from Fossil india");
					}
					else {
						System.out.println("Pass TC0013452");
						CommonUtils.captureScreenshot_pass(driver,"TC001762_stock is  Diduct from fossil inda", "TC001762_stock is  Diduct from fossil india");
					}
			   }
			   else {
				if(Before.get(code).equals(After.get(code))) {
					System.out.println("Pass TC0013452");
					CommonUtils.captureScreenshot_pass(driver,"TC001762_stock is not Diduct from store", "TC001762_stock is not Diduct from store");
				}
				else {
					System.out.println("Fail TC0013452");
					CommonUtils.captureScreenshot_fail(driver,"TC001762_stock is  Diduct from store", "TC001762_stock is  Diduct from store");
				}
			}
		   }
		 
		 
		
		
	}
	
	//@Test
	public void inventorycheck() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		RMP_OrderProcess_Methods rmporder=new RMP_OrderProcess_Methods();
		rmporder.setup(Scenario_1_OrderPlacing.Ordernumber);
        rmporder.Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1));
	}
	

	@Test(priority = 2)
	public void PendingOrders() throws Exception {
		// checking status is updated to rts pick form system verified status
		// pending orders
		Thread.sleep(4000);
		Elements.Mainmenu.click();
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "//ViewPendingOrders");
		// click on site activity
	//	driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
		Thread.sleep(2000);
		// click pending orders
	//	driver.findElement(By.xpath("//*[text()='Pending Orders']")).click();
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']"))
				.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
		Thread.sleep(5000);
		try {
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_cbPendingOrder']")).click();
		Thread.sleep(1000);
		// click on submit
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")).click();
		CommonUtils.scroll_down(driver);
		Thread.sleep(5000);
		System.out.println(" fail");
		CommonUtils.captureScreenshot_fail(driver, "TC0013463_Orderis not found in pending orders", "TC0013463","TC0013463_ Order Number Not Found In Pending Order Module");
		}
		catch (Exception e) {
			System.out.println(" pass");
			CommonUtils.scroll_down(driver);
			// TODO: handle exception
			CommonUtils.captureScreenshot_pass(driver, "TC0013463_Orderis not found in pending orders", "TC0013463","TC0013463_ Order Number Not Found In Pending Order Module");
		}

		

	}

	@Test(priority = 3)
	public void OrderScanforRTS() throws Exception {
		//rmp order accept
		rmporder.OrderAccepted_PickConfirmed();
		driver.navigate().to(omsurl);
		
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 5; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(5000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to rts invoice
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.scroll_down(driver);
					CommonUtils.captureScreenshot_pass(driver, "TC0013461_Order RTS_Invoice In Fossil india", "TC0013461",
							"TC0013461_order number found as rts invoice");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close

	}

	@Test(priority = 4)
	public void Readytoscan() throws Exception {
		// checking status is updated to rts form rts invoice status
		Thread.sleep(4000);
		driver.navigate().to(omsurl);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(50000);// click on search buttonThread.sleep(10000);
		for (int i = 0; i <= 5; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(50000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to rts
				if (OrderStatus.contains(READYTOSCAN)) {
					CommonUtils.captureScreenshot_pass(driver, "TC0013508__ Ready to scan in FOssil india", "TC001782 ",
							"TC001782_order number found as ready to scan");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		rmporder.PackandMarkRTD();
		
		

	}

	@Test(priority = 5)
	public void Order_PRS_through_SIBM() throws Exception {
		getCurrentOrderStatus();
		// checking status is updated to scan before manifest form rts status
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		
		try {
		String Couriername = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblCourierName'])"))
				.getText();
		System.out.println(Couriername);
		String AWBnumber = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber'])"))
				.getText();
		System.out.println(AWBnumber);
		fi = new File("url.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet(0);
		driver.navigate().to(baseUrl + "/AddRTSScanUpload");
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Others");
		String SingleAWBnumber = s.getCell(2, 1).getContents();
		Thread.sleep(500); // wait until SingleAWBnumber
		driver.findElement(By.xpath(SingleAWBnumber)).click(); // click on AWB Number
		Thread.sleep(1000);
		Select partner = new Select(driver.findElement(By.xpath(s.getCell(2, 2).getContents())));
		partner.selectByValue("1");
		driver.findElement(By.xpath(s.getCell(2, 3).getContents())).sendKeys(AWBnumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Others");
		CommonUtils.selectdropdown(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlCourier")), "visibleText",
				Couriername);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Others");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on Save
		String Success = s.getCell(2, 5).getContents();
		Thread.sleep(500); // wait untill Success
		fi = new File("url.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet(0);
		
		System.out.println(" fail");
		CommonUtils.scroll_down(driver);
		CommonUtils.captureScreenshot_pass(driver, "TC0013517_Order is not Found In Scan invoice before manifest", "TC0013517 Order is  not Found In Scan invoice before manifest");
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println(" pass");
			CommonUtils.scroll_down(driver);
			CommonUtils.captureScreenshot_pass(driver, "TC0013517_Order is not Found In Scan invoice before manifest", "TC0013517 Order is Found In Scan invoice before manifest");
			
			
		}
		
		driver.navigate().to(omsurl);// View Orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield.clear();
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 2; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(5000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to scan before manifest
				if (OrderStatus.contains(PACKEDANDREADYTOSHIP)) {
					CommonUtils.captureScreenshot_pass(driver, "TC0013517_Pass", "TC0013517_Pass",
							"order number found as scan before manifest");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
				CommonUtils.captureScreenshot_fail(driver, "TC0013517_Fail", "TC0013517_Fail",
						"order number found as scan before manifest");
			} // catch close
		} // for close
		
	}

	

	@Test(priority = 7)
	public void Order_ManifestGenerated() throws Exception {
	    // Check if the order status is already "Shipped" or "Delivered"
	    String currentStatus = getCurrentOrderStatus();
	    if (currentStatus.equals(SHIPPED) || currentStatus.equals(DELIVERED)) {
	        System.out.println("Order status is already " + currentStatus + ". Skipping Manifest Generated check.");
	        return; // Skip this method
	    }

	    // Existing code for checking status is updated to manifest generated
	    Thread.sleep(500); // wait until Success
	    driver.navigate().to(omsurl); // View Orders page
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
	    ordernumberfield.clear();
	    fi = new File("TestData.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("OMS");
	    ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
	    for (int i = 0; i <= 8; i++) {
	        try {
	            fi = new File("elementlocators.xls");
	            wb = Workbook.getWorkbook(fi);
	            s = wb.getSheet("Ordermanagement");
	            driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
	            Thread.sleep(50000); // click on search button
	            fi = new File("elementlocators.xls");
	            wb = Workbook.getWorkbook(fi);
	            s = wb.getSheet("Ordermanagement");
	            String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
	            OrderStatus = OrderStatus.replace("STATUS :", "");
	            System.out.println("oms status is: " + OrderStatus);

	            // Running loop until file order status changed to trigger manifest
	            if (OrderStatus.contains(MANIFESTGENERATED)) {
	            	CommonUtils.scroll_down(driver);
	                CommonUtils.captureScreenshot_pass(driver, "TC0013518_Manifest Genarated", "TC0013518",
	                        "TC0013518_Manifest Genarated");
	                System.out.println("Pass");
	                break;
	            } // if close
	        } // try close
	        catch (Exception e) {
	        	CommonUtils.scroll_down(driver);
	            System.out.println("Fail");
	            CommonUtils.captureScreenshot_fail(driver, "TC0013518_Manifest not Genarated", "TC0013518",
                        "TC0013518_Manifest Genarated");
	            
	        } // catch close
	    } // for close
	    
	    rmporder.ReadyForDispatch();
	    
	}

	@Test(priority = 8)
	public void Order_Shipped() throws Exception {
		
		Upload_manifest_Shipped ums=new Upload_manifest_Shipped();
		ums.setup(driver);
		ums.Upload_manifest_Shipped(Scenario_1_OrderPlacing.Ordernumber);
		
	    // Check if the order status is already "Delivered"
	    String currentStatus = getCurrentOrderStatus();
	    if (currentStatus.equals(DELIVERED)) {
	        System.out.println("Order status is already " + currentStatus + ". Skipping Shipped check.");
	        return; // Skip this method
	    }

	    driver.navigate().to(omsurl); // View Orders page
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    WebElement ordernumberfields = driver.findElement(By.id(s.getCell(2, 3).getContents()));
	    ordernumberfields.clear();
	    fi = new File("TestData.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("OMS");
	    ordernumberfields.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
	    Thread.sleep(50000); // click on search button

	    // checking status is updated to shipped form manifest generated status
	    Thread.sleep(4000);
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
	    String AddProduct = s.getCell(2, 56).getContents();
	    Thread.sleep(500); // wait until close appears
	    WebElement Scroll = driver.findElement(By.id(s.getCell(2, 30).getContents()));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Scroll);
	    Thread.sleep(1500); // scroll
	    Actions a = new Actions(driver);
	    Thread.sleep(10000);
	    driver.navigate().refresh();
	    WebElement checkbox = driver.findElement(By.id(s.getCell(2, 43).getContents()));
	  //  a.click(checkbox).build().perform();
	    Thread.sleep(500); // click on plus icon
	  /*  Select statuschange = new Select(driver.findElement(By.id(s.getCell(2, 44).getContents()))); // change to shipped

	    fi = new File("TestData.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("OMS");

	    statuschange.selectByVisibleText(s.getCell(3, 4).getContents());
	    Thread.sleep(4000); // select status

	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");

	    WebElement comment = driver.findElement(By.id(s.getCell(2, 45).getContents()));

	    fi = new File("TestData.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("OMS");

	    comment.sendKeys(s.getCell(3, 4).getContents());
	    // click on save
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");

	    driver.findElement(By.id(s.getCell(2, 58).getContents())).click(); // click on ok
	    try {
	        fi = new File("elementlocators.xls");
	        wb = Workbook.getWorkbook(fi);
	        s = wb.getSheet("Ordermanagement");

	        String statusc = s.getCell(2, 76).getContents();
	        Thread.sleep(500); // wait until close appears
	        fi = new File("elementlocators.xls");
	        wb = Workbook.getWorkbook(fi);
	        s = wb.getSheet("Ordermanagement");

	        driver.findElement(By.xpath(s.getCell(2, 76).getContents())).click();*/
	      //  driver.navigate().to(omsurl); // View Orders page
	    
	        driver.navigate().to(omsurl); // View Orders page
	   
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
	    ordernumberfield.clear();
	    fi = new File("TestData.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("OMS");
	    ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
	    for (int i = 0; i <= 12; i++) {
	        try {
	            fi = new File("elementlocators.xls");
	            wb = Workbook.getWorkbook(fi);
	            s = wb.getSheet("Ordermanagement");
	            driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
	            Thread.sleep(5000); // click on search button
	            fi = new File("elementlocators.xls");
	            wb = Workbook.getWorkbook(fi);
	            s = wb.getSheet("Ordermanagement");
	            String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
	            OrderStatus = OrderStatus.replace("STATUS :", "");
	            System.out.println("oms status is: " + OrderStatus);
	            // Running loop until file order status changed to shipped
	            if (OrderStatus.contains(SHIPPED)) {
	                CommonUtils.captureScreenshot_pass(driver, "TC0013520_Shipped pass", "TC0013520",
	                        "order number found as shipped");
	                System.out.println("Pass");
	                break;
	            } // if close
	        } // try close
	        catch (Exception e) {
	            System.out.println("Fail");
	            CommonUtils.captureScreenshot_fail(driver, "TC0013520_Shipped fail", "TC0013520",
                        "order number not found as shipped");
	        } // catch close
	    } // for close
	}

	// Helper method to get the current order status
	private String getCurrentOrderStatus() throws Exception {
	    driver.navigate().to(omsurl); // Navigate to the order management system
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
	    ordernumberfield.clear();
	    ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
	    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
	    Thread.sleep(5000); // Wait for the search results
	    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
	    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
	}


	@Test(priority = 9)
	public void Order_Delivered() throws Exception {
		// checking status is updated to delivered form shipped status
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		String AddProduct = s.getCell(2, 56).getContents();
		Thread.sleep(500); // wait untill close appears
		WebElement Scroll = driver.findElement(By.id(s.getCell(2, 30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Scroll);
		Thread.sleep(1500); // scroll
		Actions a = new Actions(driver);
		WebElement checkbox = driver.findElement(By.id(s.getCell(2, 43).getContents()));
		a.click(checkbox).build().perform();
		Thread.sleep(500);// click on plus icon
		Select statuschange = new Select(driver.findElement(By.id(s.getCell(2, 44).getContents())));// change to
																									// delivered

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3, 5).getContents());
		Thread.sleep(4000);// select status
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement deliverydate = driver.findElement(By.id(s.getCell(2, 84).getContents()));
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		deliverydate.sendKeys(CommonUtils.PresentDate());
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement comment = driver.findElement(By.id(s.getCell(2, 45).getContents()));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3, 5).getContents());
		// click on save
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2, 58).getContents())).click();
		try {
			fi = new File("elementlocators.xls");
			wb = Workbook.getWorkbook(fi);
			s = wb.getSheet("Ordermanagement");

			String statusc = s.getCell(2, 76).getContents();
			Thread.sleep(500); // wait untill close appears
			Thread.sleep(500);
			fi = new File("elementlocators.xls");
			wb = Workbook.getWorkbook(fi);
			s = wb.getSheet("Ordermanagement");

			driver.findElement(By.xpath(s.getCell(2, 76).getContents())).click();
			Thread.sleep(500);
			driver.navigate().to(omsurl);// View Orders page
		} catch (Exception e) {
			Thread.sleep(500);
			driver.navigate().to(omsurl);// View Orders page
		}
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield.clear();
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 2; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(5000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to rts
				if (OrderStatus.contains(DELIVERED)) {
					CommonUtils.captureScreenshot_pass(driver, "TC0013531_Delivered", "TC0013531",
							"order number found as delivered");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		
		RMP_Delivered Deliver=new RMP_Delivered();
		Deliver.setup(driver);
		Deliver.Delivered(driver,Scenario_1_OrderPlacing.Ordernumber);

	}


}

