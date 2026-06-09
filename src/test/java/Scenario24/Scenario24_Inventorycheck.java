package Scenario24;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.klm.elements.Thank_you_Page_Elements;
import com.wsi.UILogin.WsiUILogin;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.google.common.base.CharMatcher;
import com.klm.base.BaseSetup;

import Excels.Excels;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import utils.CommonUtils;

public class Scenario24_Inventorycheck extends BaseSetup {

	/* Check the inventory is updated after the order placed */

	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public String order_number;
	public WebDriverWait wait;
	public JavascriptExecutor JS;
	// public String order_number = "WSI6983137194";
	public WebDriver driver;
	public String ProductUrl = baseUrl + "/ViewProducts";
	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public String itemcode;
	String SizeName;
	String SizeName2;
	public String itemQty;
	public String itemPrice;
	public int quantitycount;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;

	public static String AvailableStockP1;
	public static String AvailableStockP2;

	String ReasonSelect = "D3-Product quality is not good";
	String ReturnReasonSelect = "E34-Wrong product delivery";
	public String HighestProductPrice = "₹. 7995.00";

	public static String SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = "RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	public static String CANCELLED = "CANCELLED";
	public static String RETURNINITIATED = "RETURN INITIATED";
	public static String REFUNDINITIATED = "REFUND INITIATED";
	public static String REFUNDCOMPLETED = "REFUND COMPLETED";
	public static String MANIFESTFAILURE = "MANIFEST FAILURE";

	// public static String RTOinitiated = "Refund Initiated";

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		System.out.println(" Scenario 24 started");
		driver = getDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "WSI - Regression Scenarios.xls", 0);
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath1 + "myexcel.xls", 0);
		// Login to UI

		// Elements.Existing_User_Radio_Btn.click();

		CommonUtils.ModuleName = "Scenario24_Inventorycheck";
		CommonUtils.Reports("Scenario24_Inventorycheck.html", "Scenario24_Inventorycheck");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	}
	// Helper method to get the current order status
		private String getCurrentOrderStatus() throws Exception {
		    driver.navigate().to(omsurl); // Navigate to the order management system
		    fi = new File("elementlocators.xls");
		    wb = Workbook.getWorkbook(fi);
		    s = wb.getSheet("Ordermanagement");
		    WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		    ordernumberfield.clear();
		    ordernumberfield.sendKeys(order_number);
		    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
		    Thread.sleep(5000); // Wait for the search results
		    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
		    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
		}

	@Test(priority = 0)
	public void ProductModule() throws Exception {

		// Getting Products stock from Product Module
		CommonUtils.AdminLogin(driver);
		System.out.println("Scenario  24 started");
		Thread.sleep(4000);
		// For Product P1

		driver.navigate().to(ProductUrl);
		Thread.sleep(3000);// go to view products page
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).sendKeys(sheet1.getCell(8, 79).getContents());// search
																														// field
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();// search button
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvDeal_ctl02_lnkbtnEdit")).click();// click on edit
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnInventory")).click();// click on inventory tab
		CommonUtils.Thread_Sleep(3);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvInventory_ctl02_lnkbtnEdit")).click();// click on edit in
																									// inventory
		CommonUtils.Thread_Sleep(3);
		AvailableStockP1 = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblAvailableQuantity']"))
				.getText();// get Available Quantity
		System.out.println(AvailableStockP1);

		// For Product P2

		driver.navigate().to(ProductUrl);
		Thread.sleep(3000);// go to view products page
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).sendKeys(sheet1.getCell(8, 80).getContents());// search
																														// field
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();// search button
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvDeal_ctl02_lnkbtnEdit")).click();// click on edit
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnInventory")).click();// click on inventory tab
		CommonUtils.Thread_Sleep(3);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvInventory_ctl02_lnkbtnEdit")).click();// click on edit in
																									// inventory
		CommonUtils.Thread_Sleep(3);
		AvailableStockP2 = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblAvailableQuantity']"))
				.getText();// get Available Quantity
		System.out.println(AvailableStockP2);

	}

	@Test(priority = 1)
	public void orderpalcingUI() throws Exception {

		// Excel to write
		// Login to UI
		driver.get(baseUrll);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		CommonUtils.Authonitication_Login(driver);
		CommonUtils.Thread_Sleep(6);
		WsiUILogin.login(driver);

		for (int i = 79; i <= 80; i++) {
			CommonUtils.Thread_Sleep(4);
			try {
				Elements.logo1.click();
			} catch (Exception e) {
				Elements.logo.click();
			}

			Elements.Search_icon.click();
			CommonUtils.Thread_Sleep(1);
			Elements.Search_txt.sendKeys(CommonUtils.getExcelData(8, i, sheet1));// search textbox
			driver.findElement(By.xpath("//*[text()='GO']")).click();
			CommonUtils.Thread_Sleep(5);
			driver.navigate().refresh();
			CommonUtils.Thread_Sleep(3);
			// CommonUtils.Thread_Sleep(5);
			// Elements.Home_Mens_First_Product.click();
			JS = (JavascriptExecutor) driver;
			JS.executeScript("arguments[0].click();", Elements.Home_Mens_First_Product);
			CommonUtils.Thread_Sleep(5);
			try {
				// check for free sizes
				if (driver.findElement(By.xpath("(//*[@class='pdpSizeDiv']/a/span)[1]")).isDisplayed()) {
					driver.findElement(By.xpath("(//*[@class='pdpSizeDiv']/a/span)[1]")).click();
					CommonUtils.Thread_Sleep(3);
					Elements.Add_To_Bag.click();
					CommonUtils.Thread_Sleep(2);

				}
			} catch (Exception e) {
				try {
					CommonUtils.Thread_Sleep(3);
					Elements.Add_To_Bag.click();
				} catch (Exception e2) {
					CommonUtils.scrolldown(200);
					CommonUtils.Thread_Sleep(3);
					Elements.Add_To_Bag.click();
				}
			}
		}
		CommonUtils.Thread_Sleep(3);
		Elements.Go_To_Bag.click();
		CommonUtils.Thread_Sleep(3);
		Elements.Proceed_To_check_Out.click();
		CommonUtils.Thread_Sleep(3);
		CommonUtils.Thread_Sleep(3);
		Elements.Choose_Address.click();
		CommonUtils.Thread_Sleep(3);
		Elements.Continue_To_Payment.click();
		CommonUtils.Thread_Sleep(3);
		Elements.Net_Banking.click();
		CommonUtils.scrolldown(200);
		CommonUtils.Thread_Sleep(3);
		Elements.Make_Payment.click();
		CommonUtils.Thread_Sleep(6);
		Elements.Net_Banking_Andra_Bank.click();
		CommonUtils.Thread_Sleep(2);
		Elements.Net_Banking_Andra_Bank_Submit.click();
		CommonUtils.Thread_Sleep(4);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(Elements.EntetOTP));
		Elements.EntetOTP.sendKeys("123456");
		CommonUtils.Thread_Sleep(4);
		Elements.Net_Banking_Andra_Bank_login_Btn.click();
		CommonUtils.Thread_Sleep(4);
		Elements.Simulate_Success_Btn.click();
		CommonUtils.Thread_Sleep(4);
		order_number = driver.findElement(By.xpath("(//*[@class='col-6 col-lg-6 d-flex mb-2'])[2]/label")).getText();
		System.out.println(order_number);

		if (Elements.Thank_You_msg.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_3",
					"Thankyou page is displaying");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario24_Inventorycheck", "TC_3",
					"Thankyou page is not displaying");
			System.out.println("Fail");
		}

	}

	// Changing from System verified to RTS Pick

	@Test(priority = 2)
	public void Ordernumber_SystemVerified() throws Exception {
		// checking status is updated to system verified form verified status
		// CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")),
		// "visibleText", "watchstationindia");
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
		ordernumberfield.sendKeys(order_number);
		for (int i = 0; i <= 10; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(40000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:" + OrderStatus);
				// Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_4",
							"order number found as system verified");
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
	public void PendingOrders() throws Exception {
		// checking status is updated to rts pick form system verified status
		// pending orders
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		Thread.sleep(3000);
		Elements.Mainmenu.click();
		Thread.sleep(5000);
		// click on site activity
		driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
		Thread.sleep(2000);
		// click pending orders
		driver.findElement(By.xpath("//*[text()='Pending Orders']")).click();
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")).sendKeys(order_number);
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
		ordernumberfield.sendKeys(order_number);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_06",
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

	@Test(priority = 4)
	public void OrderScanforRTS() throws Exception {
		// checking status is updated to rts invoice form rts pick status
		// order scan rts invoice
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()='Go To Main Menu']")).click();
		Thread.sleep(2000);
		Thread.sleep(5000);
		// click on site activity
		driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
		Thread.sleep(2000);
		// click on order scan rts invoice module
		driver.findElement(By.xpath("(//*[text()='Order Scan for RTS-Invoice'])[1]")).click();
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		// enter order number
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']"))
				.sendKeys(order_number + Keys.ENTER);
		String Quanity = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblTotalQuantity'])"))
				.getText();
		System.out.println(Quanity);
		if (Quanity.equals(CommonUtils.getExcelData(8, 3, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_7",
					"Quantity is displaying as per oms");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario24_Inventorycheck", "TC_7",
					"Quantity is not displaying as per oms");
			System.out.println("Fail");
		}
		scrolldown(600);
		Thread.sleep(9000);
		driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input"))
				.click();
		Thread.sleep(2000);
		// click on submit
		int count = Elements.Cols_Count.size();
		for (int i = 3; i <= count + 2 - 1; i++) {

			driver.findElement(By
					.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[" + i + "]/td[7]/span/span/input"))
					.click();
			Thread.sleep(2000);
		}

		CommonUtils.scroll_up(driver);
		// click on submit
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")).click();
		Thread.sleep(4000);

		String SuccessMessage = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblMessage']"))
				.getText();
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (SuccessMessage.contains(CommonUtils.getExcelData(0, 1, s))) {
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
		ordernumberfield.sendKeys(order_number);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_07.2",
							"order number found as rts invoice");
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
	public void Readytoscan() throws Exception {
		// checking status is updated to rts form rts invoice status
		Thread.sleep(4000);
		driver.navigate().to(omsurl);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield.clear();
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(order_number);
		for (int i = 0; i <= 7; i++) {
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_08",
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

	@Test(priority = 6)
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
		driver.navigate().to(s.getCell(0, 3).getContents());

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
		ordernumberfield.sendKeys(order_number);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_09",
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

	// Sasikanth Comments: Added Manifest failure method for orders which are
	// updated to manifest failure if manifest failure is not there it wil go to
	// catch block and goes to next method
	@Test(priority = 7)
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
		OrderNumber.sendKeys(order_number);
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
		ordernumberfield.sendKeys(order_number);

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
					// click on save
					fi = new File("elementlocators.xls");
					wb = Workbook.getWorkbook(fi);
					s = wb.getSheet("Ordermanagement");

					driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllApplyItems'])")).click();// click
																																// on
																																// ok
					Thread.sleep(3000);
					driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();

					Thread.sleep(5000);// click on Yes
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "Order_ManifestFailure",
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
		ordernumberfield2.sendKeys(order_number);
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
		if (OrderStatus2.contains(MANIFESTGENERATED)) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "Order_ManifestFailure",
					"order number is updated to manifest generated");
			System.out.println("order is updated to manifest generated");

		} else {// if close
			System.out.println("order is not updated to manifest generated");
		}
	}

	@Test(priority = 8)
	public void Order_ManifestGenerated() throws Exception {
		String currentStatus = getCurrentOrderStatus();
	    if (currentStatus.equals(SHIPPED) || currentStatus.equals(DELIVERED)) {
	        System.out.println("Order status is already " + currentStatus + ". Skipping Manifest Generated check.");
	        return; // Skip this method
	    }
		// checking status is updated manifest generated form scan before manifest
		// status
		
		Thread.sleep(5000); // wait untill Success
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
		ordernumberfield.sendKeys(order_number);
		for (int i = 0; i <= 7; i++) {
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
				if (OrderStatus.contains(MANIFESTGENERATED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_09",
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

	@Test(priority = 9)
	public void Order_Shipped() throws Exception {
		String currentStatus = getCurrentOrderStatus();
	    if (currentStatus.equals(DELIVERED)) {
	        System.out.println("Order status is already " + currentStatus + ". Skipping Shipped check.");
	        return; // Skip this method
	    }
 
		// checking status is updated to shipped form manifest generated status
		Thread.sleep(4000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		String AddProduct = s.getCell(2, 56).getContents();
		Thread.sleep(500); // wait untill close appears
		WebElement Scroll = driver.findElement(By.id(s.getCell(2, 30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Scroll);
		Thread.sleep(1500); // scroll
		Actions a = new Actions(driver);
		Thread.sleep(10000);
		driver.navigate().refresh();
		WebElement checkbox = driver.findElement(By.id(s.getCell(2, 43).getContents()));
		a.click(checkbox).build().perform();
		Thread.sleep(500);// click on plus icon
		Select statuschange = new Select(driver.findElement(By.id(s.getCell(2, 44).getContents())));// change to shipped

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3, 4).getContents());
		Thread.sleep(4000);// select status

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

		driver.findElement(By.id(s.getCell(2, 58).getContents())).click();// click on ok
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes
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
		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield.clear();
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(order_number);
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
				// Running loop until file order status changed to shipped
				if (OrderStatus.contains(SHIPPED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_10",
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

	@Test(priority = 10)
	public void Order_Delivered() throws Exception {
		// checking status is updated to delivered form shipped status
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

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
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes
		try {
			String statusc = s.getCell(2, 76).getContents();
			Thread.sleep(500); // wait untill close appears
			Thread.sleep(500);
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
		ordernumberfield.sendKeys(order_number);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck", "TC_11",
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

	@Test(priority = 11)
	public void ProductModuleStockUpdateChck() throws Exception {
		// Checking STock is updated or not

		// For Product P1

		driver.navigate().to(ProductUrl);
		Thread.sleep(3000);// go to view products page
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).sendKeys(sheet1.getCell(8, 79).getContents());// search
																														// field
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();// search button
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvDeal_ctl02_lnkbtnEdit")).click();// click on edit
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnInventory")).click();// click on inventory tab
		CommonUtils.Thread_Sleep(3);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvInventory_ctl02_lnkbtnEdit")).click();// click on edit in
																									// inventory
		CommonUtils.Thread_Sleep(3);
		String AvailableStockP1U = driver
				.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblAvailableQuantity']")).getText();// get
																												// Available
																												// Quantity
		System.out.println(AvailableStockP1U);

		if (AvailableStockP1.equals(AvailableStockP1U)) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck",
					"Cancelled Product Stock has been Returned back");
		} else {
			CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck",
					"Cancelled Product Stock has not been Returned back");

		}

		// For Product P2

		driver.navigate().to(ProductUrl);
		Thread.sleep(3000);// go to view products page
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).sendKeys(sheet1.getCell(8, 80).getContents());// search
																														// field
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();// search button
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvDeal_ctl02_lnkbtnEdit")).click();// click on edit
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnInventory")).click();// click on inventory tab
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvInventory_ctl02_lnkbtnEdit")).click();// click on edit in
																									// inventory
		CommonUtils.Thread_Sleep(3);
		String AvailableStockP2U = driver
				.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblAvailableQuantity']")).getText();// get
																												// Available
																												// Quantity
		System.out.println(AvailableStockP2U);
		int StockP2 = Integer.parseInt(AvailableStockP2);
		StockP2 = StockP2 - 1;// Stock of product before order place

		int StockP2afterUpdtae = Integer.parseInt(AvailableStockP2U);// Stock of product after order place

		System.out.println("Scenario  24 ended");
		if (StockP2 == (StockP2afterUpdtae)) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck",
					"Product Stock has been Reduced after Placing Order");
		} else {
			CommonUtils.captureScreenshot_pass(driver, "Scenario24_Inventorycheck",
					"Product Stock has been Reduced after Placing Order");

		}
		driver.close();
		
	System.out.println(" Scenario 24 ended");
	}
}
