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
public class StoreEditOption extends BaseSetup {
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
	
		//driver = getDriver();
		// Login to UI
		driver.get(baseUrl);
		// driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath2 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
	//	sheet1 = Scenario_1_OrderPlacing.sheet1;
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
		CommonUtils.Reports("Store Allocation Conditions.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Store Allocation Conditions";

	}
	
	//@Test(priority = 0)
	public void EditStore() throws InterruptedException {
		StorePageObjects storepage=new StorePageObjects(driver);
		storepage.searchAndEditStore("3832");
		
	//	storepage.updateRadius("100");
		storepage.updateOrderCapacity("50");
		storepage.updateCloseTime("22:04");
		storepage.saveChanges();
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
	public String Ordernumber_SystemVerified1() throws Exception {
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
		// rmporder.Reject();
		 
	//	 Thread.sleep(5000);
		 // Verifyinh the Order status  in rmp store.
		// rmporder.RejectedByStore();
		 
		 // Cross Verifying that Order status Is Updated Realocated to Store
		// Ordernumber_Realocated_to_Store();
		 
	//	 CommonUtils.captureScreenshot_pass(driver,"TC001762_First time Store rejected", "TC001762_First time Store rejected");
		 
		 // Featching the Next nearest store Code.
		// String rmpcodeafter=rmporder.SystemVerified();
		 
	//	 CommonUtils.captureScreenshot_pass(driver,"TC001762_First time Store rejected", "TC001762_First time Store rejected");
		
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
						System.out.println("fail TC0013452");
						CommonUtils.captureScreenshot_fail(driver,"TC0013452_stock is not Diduct from Fossil india", "TC0013452_stock is not Diduct from Fossil india");
					}
					else {
						System.out.println(" pass");
						CommonUtils.captureScreenshot_pass(driver,"TC0013452_stock is  Diduct from fossil inda", "TC0013452_stock is  Diduct from fossil india");
					}
			   }
			   else {
				if(Before.get(code).equals(After.get(code))) {
					System.out.println("Pass TC0013452");
					CommonUtils.captureScreenshot_pass(driver,"TC0013454_stock is not Diduct from store", "TC0013454_stock is not Diduct from store");
				}
				else {
					System.out.println(" fail");
					CommonUtils.captureScreenshot_fail(driver,"TC0013454_stock is  Diduct from store", "TC0013454_stock is  Diduct from store");
				}
			}
		   }
		   return rmpcode;
		 
		 
		
		
	}
	

	//@Test(priority = 1)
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
	 
	
		 
		 // Featching the Next nearest store Code.
		 String rmpcodeafter=rmporder.SystemVerified();
		 
		 CommonUtils.captureScreenshot_pass(driver,"TC001762_First time Store rejected", "TC001762_First time Store rejected");
		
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
						System.out.println("fail TC001762");
						CommonUtils.captureScreenshot_fail(driver,"TC0013452_stock is not Diduct from Fossil india", "TC0013452_stock is not Diduct from Fossil india");
					}
					else {
						System.out.println(" pass");
						CommonUtils.captureScreenshot_pass(driver,"TC0013452_stock is  Diduct from fossil inda", "TC0013452_stock is  Diduct from fossil india");
					}
			   }
			   else {
				if(Before.get(code).equals(After.get(code))) {
					System.out.println("Pass TC001762");
					CommonUtils.captureScreenshot_pass(driver,"TC0013454_stock is not Diduct from store", "TC0013454_stock is not Diduct from store");
				}
				else {
					System.out.println(" fail");
					CommonUtils.captureScreenshot_fail(driver,"TC0013454_stock is  Diduct from store", "TC0013454_stock is  Diduct from store");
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
	

	//@Test(priority = 2)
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

//	@Test(priority = 3)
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
	
	public static String Storecode;
	
	@Test(priority = 1)
	public void Storecapacityreached() throws Exception {
		
	 Storecode=Ordernumber_SystemVerified1();
		StorePageObjects storepage=new StorePageObjects(driver);
		storepage.searchAndEditStore(Storecode);
		storepage.updateOrderCapacity("1");
		storepage.saveChanges();
		Ordernumber_SystemVerified();
		PendingOrders();
		OrderScanforRTS();
		Scenario_1_OrderPlacing.orderpalcingUI();
		String Second=Ordernumber_SystemVerified1();
		if(Storecode.equals(Second)) {
			System.out.println("fail same store it is assined");
			CommonUtils.captureScreenshot_pass(driver, Storecode, Second);
		}
		else {
			System.out.println("pass not same store it is assined");
			CommonUtils.captureScreenshot_pass(driver, Storecode, Second);
		}
		
		
	}
	
	@Test(priority = 2)
	public void StoreClosed() throws Exception {
		StorePageObjects storepage=new StorePageObjects(driver);
		storepage.searchAndEditStore(Storecode);
		storepage.updateRadius("100");
		storepage.updateCloseTime("06:04");
		storepage.saveChanges();
		Scenario_1_OrderPlacing.orderpalcingUI();
		String Second=Ordernumber_SystemVerified1();
		if(Storecode.equals(Second)) {
			System.out.println("fail same store it is assined");
			CommonUtils.captureScreenshot_pass(driver, Storecode, Second);
		}
		else {
			System.out.println("pass not same store it is assined");
			CommonUtils.captureScreenshot_pass(driver, Storecode, Second);
		}
		
	}
	@Test(priority = 3)
	public void Radiusexteded() throws Exception {
		StorePageObjects storepage=new StorePageObjects(driver);
		storepage.searchAndEditStore(Storecode);
		storepage.updateRadius("1");
		storepage.updateCloseTime("22:04");
		storepage.updateOrderCapacity("100");
		storepage.saveChanges();
		Scenario_1_OrderPlacing.orderpalcingUI();
		String Second=Ordernumber_SystemVerified1();
		if(Storecode.equals(Second)) {
			System.out.println("fail same store it is assined");
			CommonUtils.captureScreenshot_pass(driver, Storecode, Second);
		}
		else {
			System.out.println("pass not same store it is assined");
			CommonUtils.captureScreenshot_pass(driver, Storecode, Second);
		}
		
		storepage.searchAndEditStore(Storecode);
		storepage.updateRadius("100");
		storepage.updateCloseTime("22:04");
		storepage.updateOrderCapacity("100");
		storepage.saveChanges();
		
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





}

