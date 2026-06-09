package FossilIndia_Ordeflow;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

import EntirCancel.OrderPlacing;
import Excels.Excels;
import RMP_OrderFlow_CommonMethods.RMP_OrderProcess_Methods;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;
//@Listeners(Listner.TestListener.class) 
public class TC001755_StockDidctfromFossilindia extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public OrderPlacing Scenario_2_OrderPlacing;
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
	public HashMap<String, String>Before=new HashMap<String, String>();
	public HashMap<String, String>After=new HashMap<String, String>();
	
	
	// When order assigned to ware house 
	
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

	// open browser
	@BeforeClass
	public void setUp() throws BiffException, AWTException, Exception {
		
		Scenario_2_OrderPlacing = new OrderPlacing();
		Scenario_2_OrderPlacing.setUp();
		//driver= getDriver();
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		driver.get(baseUrl);
	driver=	Scenario_2_OrderPlacing.driver;
	CommonUtils.AdminLogin(driver);
	//Scenario_2_OrderPlacing.Ordernumber="FIM9937485812";
	//Before=new HashMap<String, String>(Inventorycheck("ME3260"));
	Before=new HashMap<String, String>(Inventorycheck(CommonUtils.getExcelData(3, 3, sheet1)));
	Scenario_2_OrderPlacing.orderpalcingUI();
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
		sheet1 = Scenario_2_OrderPlacing.sheet1;
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath2 + "myexcel.xls", 0);
		System.out.println(" Sheet1 values "+ sheet1);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin

		try {
		CommonUtils.AdminLogin(driver);
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println(" Alrady Loged in ");
		}
		System.out.println("Scenario 1 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("TC001772__ System verify.html", "Regression_Scenarios");TC001755_StockDidctfromFossilindia
		CommonUtils.ModuleName= "Stock_diduct_from_Fossil_india";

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
		ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(10000);// click on search buttonThread.sleep(10000);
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
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver, "TC001772_System_verify", "TC_4",
							"order_number_found_as_system_verified");
					System.out.println("Pass");
					
					//driver.findElement(By.xpath("(//*[text()='Edit'])[2]")).click();
				/*	CommonUtils.scroll_down(driver);
					Thread.sleep(3000);
					driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_hiddenStoreAllocation\"]")).click();
					Thread.sleep(3000);
					String firststore=driver.findElement(By.xpath("//*[@id=\"divStoreDetails\"]/table/tbody/tr/td[3]")).getText();
					System.out.println(" first store is "+firststore);*/
					
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		
		After=new HashMap<String, String>(Inventorycheck(CommonUtils.getExcelData(3, 3, sheet1)));
		//After=new HashMap<String, String>(Inventorycheck("ME3260"));
		ArrayList<String>storecode=new ArrayList<String>(After.keySet());
		System.out.println(After);
		System.out.println(Before);
		
	   for(int i=0;i<After.size();i++) {
		   String code=storecode.get(i);
		   System.out.println(code+ " store code");
		   if(code.equals("1234")) {
			   if(Before.get(code).equals(After.get(code))) {
					System.out.println("fail TC001755");
					CommonUtils.captureScreenshot_fail(driver," stock is not Diduct from Fossil india", " TC001755_stock is not Diduct from Fossil india");
				}
				else {
					System.out.println(" pass");
					CommonUtils.captureScreenshot_pass(driver," stock is  Diduct from fossil inda", " TC001755_stock is  Diduct from fossil india");
				}
		   }
		   else {
			if(Before.get(code).equals(After.get(code))) {
				System.out.println("Pass TC001755");
				CommonUtils.captureScreenshot_pass(driver,"TC001755_stock is not Diduct from store", "TC001755_stock is not Diduct from store");
			}
			else {
				System.out.println(" fail");
				CommonUtils.captureScreenshot_fail(driver,"TC001755_stock is  Diduct from store", "TC001755_stock is  Diduct from store");
			}
		}
	   }
		
	}
	
	public HashMap<String,String> Inventorycheck(String productcode) throws InterruptedException {
		
		driver.get(baseUrl + "/ViewInventoryDisplayReport");
        Thread.sleep(3000);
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
		 return inventory;
	}
	
	//@Test
	public void inventorycheck() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		RMP_OrderProcess_Methods rmporder=new RMP_OrderProcess_Methods();
		rmporder.setup(Scenario_2_OrderPlacing.Ordernumber);
        rmporder.Inventorycheck(CommonUtils.getExcelData(3, 3, sheet1));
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
				.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_cbPendingOrder']")).click();
		Thread.sleep(1000);
		// click on submit
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")).click();
		Thread.sleep(5000);

		//
		driver.navigate().to(omsurl);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
				// Running loop until file order status changed to rts pick
				if (OrderStatus.contains(RTSPICK)) {
					CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_06",
							"order number found as rts pick");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close

	}

	@Test(priority = 3)
	public void OrderScanforRTS() throws Exception {
		// checking status is updated to rts invoice form rts pick status
		// order scan rts invoice
		Thread.sleep(4000);
		driver.navigate().to(baseUrl + "/OrderScanForRTS");
		//driver.findElement(By.xpath("//*[text()='Go To Main Menu']")).click();
		Thread.sleep(2000);
		//Thread.sleep(5000);
		// click on site activity
		//driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
		Thread.sleep(2000);
		// click on order scan rts invoice module
	//	driver.findElement(By.xpath("(//*[text()='Order Scan for RTS-Invoice'])[1]")).click();
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		// enter order number
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']"))
				.sendKeys(Scenario_2_OrderPlacing.Ordernumber + Keys.ENTER);
		String Quanity = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblTotalQuantity'])"))
				.getText();
		System.out.println(Quanity);
		if (Quanity.equals(CommonUtils.getExcelData(8, 3, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_1_Delivered", "TC_7",
					"Quantity is displaying as per oms");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_1_Delivered", "TC_7",
					"Quantity is not displaying as per oms");
			System.out.println("Fail");
		}
		scrolldown(600);
		Thread.sleep(9000);
		driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input"))
				.click();
		Thread.sleep(2000);
		// click on submit
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")).click();
		Thread.sleep(4000);
 
		String SuccessMessage = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblMessage']"))
				.getText();
 
		if (SuccessMessage.contains("Order Processed successfully.")) {
			System.out.println("Success in OrderScan for RTS Invoice-Pass");
		} else {
			System.out.println("Success in OrderScan for RTS Invoice-Fail");
		}
		// click on download orders
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnExtract")).click();// validate downloaded pdf
		driver.navigate().to(omsurl);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
 
		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
 
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
				// Running loop until file order status changed to rts invoice
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_07.2",
							"order number found as rts invoice");
					System.out.println("Pass");
					break;
				}  // if close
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
		ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_08",
							"order number found as ready to scan");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close

	}

	@Test(priority = 5)
	public void Order_PRS_through_SIBM() throws Exception {
		// checking status is updated to scan before manifest form rts status
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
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
		ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_09",
							"order number found as scan before manifest");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
	}

	
	//Sasikanth Comments: Added Manifest failure method for orders which are updated to manifest failure if manifest failure is not there it wil go to catch block and goes to next method
//	@Test(priority = 6)
	public void Order_ManifestFailure() throws Exception {
		// checking status is updated manifest failure form scan before manifest
		// status

		fi = new File("url.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet(0);
		driver.navigate().to(baseUrl + "/TriggerManifest");// Trigger Manifest
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Others");
		String TriggerManifestbutton = s.getCell(2, 6).getContents();
		Thread.sleep(500); // wait untill TriggerManifestbutton
		WebElement OrderNumber = driver.findElement(By.name(s.getCell(2, 7).getContents()));
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		OrderNumber.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Others");
		driver.findElement(By.id(s.getCell(2, 8).getContents())).click();
		// click on Search button
		Thread.sleep(2000);
		driver.findElement(By.id(s.getCell(2, 9).getContents())).click();// Click on Checkbox
		driver.findElement(By.xpath(s.getCell(2, 6).getContents())).click();
		// Click on Trigger Manifest button
		String Success = s.getCell(2, 10).getContents();

		Thread.sleep(500); // wait untill Success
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
		ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);

		for (int i = 0; i <= 3; i++) {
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
				// Running loop until file order status changed to trigger manifest
				if (OrderStatus.contains(MANIFESTFAILURE)) {
					fi = new File("elementlocators.xls");
					wb = Workbook.getWorkbook(fi);
					s = wb.getSheet("Ordermanagement");
					driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
					Actions a = new Actions(driver);
					Thread.sleep(10000);
					driver.navigate().refresh();
					WebElement checkbox = driver.findElement(By.id(s.getCell(2, 43).getContents()));
					a.click(checkbox).build().perform();
					Thread.sleep(500);// click on plus icon
					Select statuschange = new Select(driver.findElement(By.id(s.getCell(2, 44).getContents())));// change
																												// to
																												// manifest
																												// generated

					fi = new File("TestData.xls");
					wb = Workbook.getWorkbook(fi);
					s = wb.getSheet("OMS");

					statuschange.selectByVisibleText(s.getCell(3, 21).getContents());
					Thread.sleep(4000);// select status

					fi = new File("elementlocators.xls");
					wb = Workbook.getWorkbook(fi);
					s = wb.getSheet("Ordermanagement");

					WebElement comment = driver.findElement(By.id(s.getCell(2, 45).getContents()));

					fi = new File("TestData.xls");
					wb = Workbook.getWorkbook(fi);
					s = wb.getSheet("OMS");

					comment.sendKeys(s.getCell(3, 21).getContents());
					// click on save
					fi = new File("elementlocators.xls");
					wb = Workbook.getWorkbook(fi);
					s = wb.getSheet("Ordermanagement");

					driver.findElement(By.id(s.getCell(2, 58).getContents())).click();// click on ok
					Thread.sleep(5000);// click on Yes
					CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "Order_ManifestFailure",
							"order number updated to manifest generated from manifest failure");
					System.out.println("Pass-order number updated to manifest generated from manifest failure");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail-order number not found as manifest failure");
			} // catch close
		} // for close

		// Running loop until file order status changed to trigger manifest

		try {
			String statusc = s.getCell(2, 76).getContents();
			Thread.sleep(500); // wait untill close appears
			// Thread.sleep(500);
			driver.findElement(By.xpath(s.getCell(2, 76).getContents())).click();
			// Thread.sleep(500);
			driver.navigate().to(omsurl);// View Orders page
		} catch (Exception e) {
			// Thread.sleep(500);
			driver.navigate().to(omsurl);// View Orders page
		}
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield2 = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield2.clear();
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield2.clear();
		ordernumberfield2.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(5000);// click on search buttonThread.sleep(10000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		String OrderStatus2 = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
		OrderStatus2 = OrderStatus2.replace("STATUS :", "");
		System.out.println("oms status is: " + OrderStatus2);
		if (OrderStatus2.contains(MANIFESTGENERATED)||(OrderStatus2.contains(SHIPPED)||(OrderStatus2.contains(DELIVERED)))) {
			CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "Order_ManifestFailure",
					"order number is updated to manifest generated");
			System.out.println("order is updated to manifest generated");

		} else {// if close
			System.out.println("order is not updated to manifest generated");
		}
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
	    ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
	                CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_09",
	                        "order number found as trigger manifest");
	                System.out.println("Pass");
	                break;
	            } // if close
	        } // try close
	        catch (Exception e) {
	            System.out.println("Fail");
	        } // catch close
	    } // for close
	}

	@Test(priority = 8)
	public void Order_Shipped() throws Exception {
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
	    ordernumberfields.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
	    a.click(checkbox).build().perform();
	    Thread.sleep(500); // click on plus icon
	    Select statuschange = new Select(driver.findElement(By.id(s.getCell(2, 44).getContents()))); // change to shipped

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

	        driver.findElement(By.xpath(s.getCell(2, 76).getContents())).click();
	        driver.navigate().to(omsurl); // View Orders page
	    } catch (Exception e) {
	        driver.navigate().to(omsurl); // View Orders page
	    }
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
	    ordernumberfield.clear();
	    fi = new File("TestData.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("OMS");
	    ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
	    for (int i = 0; i <= 2; i++) {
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
	                CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_10",
	                        "order number found as shipped");
	                System.out.println("Pass");
	                break;
	            } // if close
	        } // try close
	        catch (Exception e) {
	            System.out.println("Fail");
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
	    ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
		ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_11",
							"order number found as delivered");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close

	}

//	@Test(priority = 10)
	public void validatingAmount() throws Exception {
		// getting subtotal and grand total amount
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		String SubTotal_In_BE = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblOrderValue'])[1]"))
				.getText();
		System.out.println(SubTotal_In_BE);
		String Split_Subtotal = SubTotal_In_BE.replace("₹.", "");
		System.out.println(Split_Subtotal);
		String Shipping_In_BE = driver
				.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblShippingCharges'])")).getText();
		System.out.println(Shipping_In_BE);
		String Split_Shipping_In_BE = Shipping_In_BE.replace("₹.", "");
		System.out.println(Split_Shipping_In_BE);

		String GrandTotal_In_BE = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAmount'])[1]"))
				.getText();
		System.out.println(GrandTotal_In_BE);
		String Split_GrandTotal_In_BE = GrandTotal_In_BE.replace("₹.", "");
		System.out.println(Split_GrandTotal_In_BE);
		System.out.println("Scenario 1 ended");
		// comparing getting data with excel
		if (Split_Subtotal.contains(CommonUtils.getExcelData(7, 2, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_12.2",
					"subtotal is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "TC001772__ System verify ", "TC_12.2",
					"subtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if (Split_GrandTotal_In_BE.contains(CommonUtils.getExcelData(10, 2, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_12.3",
					"grandtotal is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "TC001772__ System verify ", "TC_12.3",
					"grandtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if (Split_Shipping_In_BE.contains("0.00")) {
			CommonUtils.captureScreenshot_pass(driver, "TC001772__ System verify ", "TC_12.4",
					"shipping is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "TC001772__ System verify ", "TC_12.4",
					"shipping is not displaying as per excel");
			System.out.println("Fail");
		}

	}

}
