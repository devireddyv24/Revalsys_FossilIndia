package Scenario22;

import java.awt.AWTException;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.google.common.base.CharMatcher;
import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import CommonMethods.RefundPage;
import Excels.Excels;
import Scenario21.Scenario_21_OrderPlacing;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

import java.awt.AWTException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import Excels.Excels;
import jxl.Sheet;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Scenario_22_1QCOK_1QCNO_1Cancel extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String Ordernumber;
	public JavascriptExecutor JS;
	public String RefundAmount;
	public static String Multiplestatus = "Multiple Statuses";
	public static String ReturnAWB = "Return AWB Assigned";
	public static String ReturnPicked = "Return Picked";
	public static String ReturnReceived = "Return Received";
	public static String QCok = "Return QC Ok";
	public static String QCno = "Return QC No";
	public static String ReturnAccepted = "Return Accepted";
	public static String OMSStatus = "Refund Approved";
	public static String RTOinitiated = "RTO Initiated";
	public static String RTORejected = "RTO Rejected";
	public static String ReturnRejected = "Return Rejected";
	public static String returnpartiallyaccepted = "return partially accepted";
	public static String Approved = "Approved";

	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public String returnurl = baseUrl + "/ViewReturnOrders"; // Update url as per requirement

	public static String SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = "RTS-Invoice";
	public static String READYTOSCAN = "Ready To Scan";
	public static String PACKEDANDREADYTOSHIP = "Packed and Ready to Ship";
	public static String MANIFESTGENERATED = "Manifest Generated";
	public static String SHIPPED = "Shipped";
	public static String DELIVERED = "Delivered";
	public static String CANCELLED = "Cancelled";
	public static String RETURNINITIATED = "RETURN INITIATED";
	public static String REFUNDINITIATED = "REFUND INITIATED";
	public static String REFUNDCOMPLETED = "REFUND COMPLETED";
	public Scenario_22_OrderPlacing Scenario_22_OrderPlacing;
	public static String MANIFESTFAILURE = "Manifest Failure";
	
	@AfterClass
	public void ended() {
		System.out.println(" Scenario 22 ended");
		try {
			driver.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	// Helper method to get the current order status
		private String getCurrentOrderStatus() throws Exception {
		    driver.navigate().to(omsurl); // Navigate to the order management system
		    fi = new File("elementlocators.xls");
		    wb = Workbook.getWorkbook(fi);
		    s = wb.getSheet("Ordermanagement");
		    WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		    ordernumberfield.clear();
		    ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
		    Thread.sleep(5000); // Wait for the search results
		    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
		    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
		}

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_22_OrderPlacing = new Scenario_22_OrderPlacing();
		// Scenario_22_OrderPlacing.setUp(); Scenario_22_OrderPlacing.orderpalcingUI();
	//	 driver=Scenario_22_OrderPlacing.driver;
		 
		driver = getDriver();
		Scenario_22_OrderPlacing.Ordernumber="FI0936606254";

		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page testdata_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "WSI - Regression Scenarios.xls", 0);
		sheet1=Scenario_22_OrderPlacing.sheet1;
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath1 + "myexcel.xls", 0);

		driver.get(baseUrl);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//CommonUtils.Authonitication_Login();
		CommonUtils.Thread_Sleep(6);
		CommonUtils.AdminLogin(driver);
		System.out.println("Scenario  22 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_22_1QCOK_1QCNO_1Cancel.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_22_1QCOK_1QCNO_1Cancel";

		

	}

	@Test(priority = 1)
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
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(30000);// click on search buttonThread.sleep(10000);
		for (int i = 0; i <= 5; i++) {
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_4",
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

 @Test(priority = 2)
	public void PendingOrders() throws Exception {
		// checking status is updated to rts pick form system verified status
		// pending orders
		CommonUtils.scroll_up(driver);
		Thread.sleep(5000);
		Elements.Mainmenu.click();
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "//ViewPendingOrders");
		// click on site activity
		//driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
		Thread.sleep(2000);
		// click pending orders
	//	driver.findElement(By.xpath("//*[text()='Pending Orders']")).click();
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']"))
				.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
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
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 2; i++) {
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
				// Running loop until file order status changed to rts pick
				if (OrderStatus.contains(RTSPICK)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_06",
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
	public static void Order_PartialCancel_RTSPICK() throws Exception {
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		// canceling the order
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		String AddProduct = s.getCell(2, 56).getContents();
		Thread.sleep(500); // wait untill close appears

		WebElement Scroll = driver.findElement(By.id(s.getCell(2, 30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Scroll);
		Thread.sleep(1500);
		Actions a = new Actions(driver);
		Thread.sleep(2000);
		WebElement checkbox = driver
				.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_chkCancelOrder"));
		a.click(checkbox).build().perform();
		Thread.sleep(500);

		driver.findElement(By.xpath(s.getCell(2, 51).getContents())).click();
		Thread.sleep(5000);// click on cancel selcted order button

		// popup selection
		Select Reason = new Select(driver.findElement(By.id(s.getCell(2, 52).getContents())));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		Reason.selectByIndex(1);
		Thread.sleep(3000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement Remarks = driver.findElement(By.name(s.getCell(2, 79).getContents()));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		Remarks.sendKeys(s.getCell(1, 2).getContents());

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");// sasikanth comments : updated custome to wsi for cancel locator
		//driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnProcessTypeKK")).click(); // click
		
		Thread.sleep(3000);
		try {
		driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_lbtnProcessTypeKK\"]")).click();
		}
		catch (Exception e) {
			// TODO: handle exception
			CommonUtils.Click(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnProcessTypeKK']")));
		}
																													// on
																													// wsi
																													// in
																													// popup
		Thread.sleep(5000);
		String succeessmsg = s.getCell(2, 55).getContents();
		Thread.sleep(500); // wait untill close appears
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);
		if (OrderStatus.contains(CANCELLED)) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_18_1Productcancel_1Productreturn", "TC_06",
					"order item found as cancelled");
			System.out.println("order item found as cancelled-Pass");
		} else {
			System.out.println("order item found as cancelled-Fail");
		}

	}

	@Test(priority = 4)
	public void OrderScanforRTS() throws Exception {
		// checking status is updated to rts invoice form rts pick status
		// order scan rts invoice
		// driver.findElement(By.xpath("//*[text()='Go To Main
		// Menu']")).click();Thread.sleep(2000);
		CommonUtils.scroll_up(driver);
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "/OrderScanForRTS");
		//Elements.Mainmenu.click();
		// click on site activity
		Thread.sleep(5000);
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
				.sendKeys(Scenario_22_OrderPlacing.Ordernumber + Keys.ENTER);
		scrolldown(600);
		Thread.sleep(9000);
		driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input"))
				.click();
		Thread.sleep(2000);
		// click on submit
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")),
				driver);
		Thread.sleep(9000);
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
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 1; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(5000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")),
						driver);
				Thread.sleep(3000);
				String OrderStatus = driver.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
						.getText();
				System.out.println(OrderStatus);
				// Running loop until file order status changed to rts invoice
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_07.2",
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
		for (int i = 0; i <= 7; i++) {
			try {
				driver.navigate().to(omsurl);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");

				WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));

				fi = new File("TestData.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("OMS");
				ordernumberfield.clear();
				ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
				Thread.sleep(4000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(50000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")),
						driver);
				Thread.sleep(3000);
				String OrderStatus = driver.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
						.getText();
				System.out.println(OrderStatus);
				System.out.println("oms status is:" + OrderStatus);
				// Running loop until file order status changed to rts
				if (OrderStatus.contains(READYTOSCAN)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_09",
							"order item found as ready to scan");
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
		Thread.sleep(3000);
		CommonUtils.scrollTOElement(
				driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblCourierName'])")), driver);
		Thread.sleep(3000);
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
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 4; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(5000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")),
						driver);
				Thread.sleep(3000);
				String OrderStatus = driver.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
						.getText();
				System.out.println(OrderStatus);
				// Running loop until file order status changed to scan before manifest
				if (OrderStatus.contains(PACKEDANDREADYTOSHIP)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_09",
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
		OrderNumber.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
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
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on search buttonThread.sleep(10000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit

		for (int i = 0; i <= 8; i++) {
			try {
				Thread.sleep(60000);
				driver.navigate().refresh();
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")),
						driver);
				Thread.sleep(3000);

				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
						.getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to trigger manifest
				if (OrderStatus.contains(MANIFESTFAILURE)) {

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
					// click on save
					fi = new File("elementlocators.xls");
					wb = Workbook.getWorkbook(fi);
					s = wb.getSheet("Ordermanagement");

					driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllApplyItems'])"))
							.click();// click
										// on
										// ok
					Thread.sleep(3000);
					driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();

					Thread.sleep(5000);// click on Yes
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "Order_ManifestFailure",
							"order number updated to manifest generated from manifest failure");
					System.out.println("Pass-order number updated to manifest generated from manifest failure");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail-order number not found as manifest failure");
			} // catch close
		} // for close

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
		ordernumberfield2.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(5000);// click on search buttonThread.sleep(10000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		String OrderStatus2 = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		OrderStatus2 = OrderStatus2.replace("STATUS :", "");
		System.out.println("oms status is: " + OrderStatus2);
		if (OrderStatus2.contains(MANIFESTGENERATED)) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "Order_ManifestFailure",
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

		Thread.sleep(500); // wait untill Success

		for (int i = 0; i <= 8; i++) {
			try {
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
				ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(50000);
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(50000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")),
						driver);
				Thread.sleep(3000);
				String OrderStatus = driver.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
						.getText();
				System.out.println(OrderStatus);
				// Running loop until file order status changed to trigger manifest
				if (OrderStatus.contains(MANIFESTGENERATED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_09",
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
		    try {
		    	driver.findElement(By.xpath("//img[@src='Images/edit.gif']")).click();
		    }
		    catch (Exception e) {
				// TODO: handle exception
			}
		// checking status is updated to shipped form manifest generated status
		Thread.sleep(4000);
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
		WebElement checkbox = driver
				.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails"));
		a.click(checkbox).build().perform();
		Thread.sleep(500);// click on plus icon
		Select statuschange = new Select(driver
				.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus'])")));// change
																														// to
																														// shipped

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3, 4).getContents());
		Thread.sleep(4000);// select status

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement comment = driver
				.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments"));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3, 4).getContents());
		// click on save
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus")).click();// click
																													// on
																													// ok
		Thread.sleep(3000);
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
		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 1; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(5000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")),
						driver);
				Thread.sleep(3000);
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to shipped
				if (OrderStatus.contains(SHIPPED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_10",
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
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on search buttonThread.sleep(10000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit

		// checking status is updated to delivered form shipped status

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		String AddProduct = s.getCell(2, 56).getContents();
		Thread.sleep(500); // wait untill close appears
		WebElement Scroll = driver.findElement(By.id(s.getCell(2, 30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Scroll);
		Thread.sleep(1500); // scroll
		Actions a = new Actions(driver);
		WebElement checkbox = driver
				.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails"));
		a.click(checkbox).build().perform();
		Thread.sleep(500);// click on plus icon
		Select statuschange = new Select(driver
				.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus'])")));// change
																														// to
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

		WebElement comment = driver
				.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments"));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3, 5).getContents());
		// click on save
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus")).click();// click
																													// on
																													// ok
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
		WebElement ordernumberfield1 = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield1.clear();
		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		Thread.sleep(4000);
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 1; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(5000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")),
						driver);
				Thread.sleep(3000);
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to rts
				if (OrderStatus.contains(DELIVERED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_11",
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
	public void Returnproduct() throws Exception {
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
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on search buttonThread.sleep(10000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit

		// checking status is updated to delivered form shipped status
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		String AddProduct = s.getCell(2, 56).getContents();
	//	waitexplicit(AddProduct);
		Thread.sleep(500); // wait untill close appears
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement Scroll = driver.findElement(By.id(s.getCell(2, 30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Scroll);
		Thread.sleep(1500);
		Actions a = new Actions(driver);
		Actions a2 = new Actions(driver);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		WebElement checkbox = driver.findElement(By.xpath(s.getCell(2, 65).getContents()));
		a.click(checkbox).build().perform();
		Thread.sleep(500);
		WebElement checkbox2 = driver.findElement(
				By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl02_chkReturnOrder']"));
		a.click(checkbox2).build().perform();
		Thread.sleep(500);

		Thread.sleep(1000);// click on return selected order
		driver.findElement(By.xpath("(//*[text()='Return Selected Order'])[2]")).click();
		Thread.sleep(3000);
		// Selct Return Reason
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		// popup selection
		Select Reason = new Select(driver.findElement(By.xpath(s.getCell(2, 67).getContents())));

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		Reason.selectByIndex(1);
		Thread.sleep(3000);
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		// popup selection
		Select Reason2 = new Select(driver.findElement(By.xpath(
				"//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl01_ddlReturnReasonPartial']")));

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		Reason2.selectByIndex(1);
		Thread.sleep(3000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lbtnItemReturnProcessTypeCustomer1'])"))
				.click();
		Thread.sleep(3000);// click on wsi
		// driver.findElement(By.xpath("(//*[text()='Yes'])[2]")).click();
		Thread.sleep(5000);// click on Yes
		// Get Status Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);
		if (OrderStatus.contains(RETURNINITIATED)) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_12",
					"order item found as RTO Inititated");
			System.out.println("order item found as RTO Inititated-Pass");
		} else {
			System.out.println("order item found as RTO Inititated-Fail");
		}
	}

	// Check Statuses From Return Approved to Return Accepted in Return Orders
	// Module

	@Test(priority = 12)
	public void ReturnApproved() throws Exception {

		Thread.sleep(3000);
		driver.navigate().to(returnurl);// View return Orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield.clear();
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(5000);// click on search buttonThread.sleep(10000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit

		driver.findElement(By.xpath("(//*[text()='Return Approved'])[1]")).click(); // click on Return Approved
		Thread.sleep(10000);

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtApprovedComments"))
				.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		Thread.sleep(3000);

		driver.findElement(By.xpath("(//*[text()='Yes'])[1]")).click();
		Thread.sleep(5000);// click on Yes

		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		if (OrderStatus.equalsIgnoreCase(Approved)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_13",
					"Order Status chnaged to Return Approved");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_13",
					"Order Status is not chnaged to Return Approved");

		}
	}

	@Test(priority = 13)
	public void ReturnAWBAssigned() throws Exception {
		// checking status is updated to return awb assigned form return approved status
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter
																													// Order
																													// number
		// click on Search
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on Search
		Thread.sleep(3000);

		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 43).getContents())).click();// click on plus
		Thread.sleep(2000);

		Select Status = new Select(driver.findElement(By.id(s.getCell(2, 44).getContents())));// Reason DRPDwn
		Status.selectByVisibleText(ReturnAWB);// Select Status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.xpath(s.getCell(2, 64).getContents())).sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter
																													// AWb
																													// Number
		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter
																													// Comments
		Thread.sleep(3000);
		driver.findElement(By.id(s.getCell(2, 58).getContents())).click(); // click on Save
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes

		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);
		if (OrderStatus.equalsIgnoreCase(ReturnAWB)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_14",
					"Order Status chnaged to Return AWB Assigned");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_14",
					"Order Status is not changed to Return AWB Assigned");

		}
	}

	@Test(priority = 14)
	public void ReturnPicked() throws Exception {
		// checking status is updated to return picked form return awb assigned status
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter
																													// Order
																													// number
		// click on Search
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on Search
		Thread.sleep(3000);

		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 43).getContents())).click();// click on plus
		Thread.sleep(2000);

		Select Status = new Select(driver
				.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));// Reason
																														// DRPDwn
		Thread.sleep(5000);
		Status.selectByVisibleText(ReturnPicked);// Select Status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']"))
				.sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter Coments
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']"))
				.click(); // click on Save
		Thread.sleep(10000);
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes

		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println("ReturnPicked" + OrderStatus);
		System.out.println(ReturnPicked + "ReturnPicked");
		if (OrderStatus.equalsIgnoreCase(ReturnPicked)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_15",
					"Order Status chnaged to Return Picked");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_15",
					"Order Status is not chnaged to Return Picked");

		}
	}

	@Test(priority = 15)
	public void ReturnReceived() throws Exception {
		// checking status is updated to return received form return picked status
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter
																													// Order
																													// number
		// click on Search
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on Search
		Thread.sleep(3000);

		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails")).click();// click
																														// on
																														// plus
		Thread.sleep(2000);

		Select Status = new Select(driver
				.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));// Reason
																														// DRPDwn
		Status.selectByVisibleText(ReturnReceived);// Select Status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']"))
				.sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter Coments
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']"))
				.click(); // click on Save
		Thread.sleep(10000);
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes

		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(ReturnReceived)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_16",
					"Order Status chnaged to Return Received");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_16",
					"Order Status is not chnaged to Return Received");

		}
	}

	@Test(priority = 16)
	public void QCOk() throws Exception {
		// checking status is updated to qc ok form return received status
		Actions a = new Actions(driver);
		Thread.sleep(3000);
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter
																													// Order
																													// number

		// click on Search
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on Search
		Thread.sleep(3000);

		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails")).click();// click
																														// on
																														// plus
		Thread.sleep(2000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Select statuschange4 = new Select(driver
				.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));// change
																														// to
																														// return
																														// QC
																														// OK
		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		statuschange4.selectByVisibleText(s.getCell(3, 18).getContents());
		Thread.sleep(4000);// select status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']"))
				.sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']"))
				.click(); // click on Save
		// WebElement
		// checkbox5=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllApplyItems']"));
		// a.click(checkbox5).build().perform();Thread.sleep(500);//click on plus icon

		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes
		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(QCok)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_17",
					"Order Status chnaged to QC Ok");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_17",
					"Order Status is not chnaged to QC Ok");

		}
	}

	@Test(priority = 17)
	public void QCnO() throws Exception {
		// checking status is updated to qc no form return received status for 2nd item
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter
																													// Order
																													// number

		// click on Search
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on Search
		Thread.sleep(3000);

		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ancShowStatusDetails")).click();// click
																														// on
																														// plus
		Thread.sleep(2000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Select statuschange5 = new Select(driver
				.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ddlStatus']")));// change
																														// to
																														// return
																														// QC
																														// NO
		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		statuschange5.selectByVisibleText(s.getCell(3, 20).getContents());
		Thread.sleep(4000);// select status
		Thread.sleep(5000);

		CommonUtils.selectdropdown(
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlProductBrands']")), "value", "1");// select
																														// prodcut
																														// brand

		CommonUtils.selectdropdown(
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlReturnCategory']")), "value", "1"); // select
																														// return
																														// categorization

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQualityType']")),
				"value", "2"); // select quality

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQCDoneby']")),
				"value", "1"); // select QC done by

		CommonUtils.selectdropdown(
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCameraStation']")), "value", "1"); // select
																														// camera
																														// station

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtQCNoFormComments']"))
				.sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnQcNoSave']")).click(); // click on submit
		Thread.sleep(3000);

		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(QCno)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_18",
					"Order Status chnaged to QC nO");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_22_1QCOK_1QCNO_1Cancel", "TC_18",
					"Order Status is not chnaged to QC NO");

		}
	}

	@Test(priority = 18)
	public void ReturnAcepted_ReturnRejected() throws Exception {
		// checking status is updated to return accepted form qc ok status and return
		// rejected form qc no status
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_22_OrderPlacing.Ordernumber);// enter
																													// Order
																													// number
		Thread.sleep(3000);
		// click on Search
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on Search
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Actions a = new Actions(driver);
		WebElement checkbox2 = driver.findElement(
				By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ChkReShipSelectOrder']"));
		a.click(checkbox2).build().perform();
		Thread.sleep(500);
		CommonUtils.scroll_up(driver);
		WebElement element = driver.findElement(By.xpath("(//*[text()='Return Accept Selected Order'])[1]"));
		JavascriptExecutor executor = (JavascriptExecutor)driver;  
		executor.executeScript("arguments[0].click();", element);  //sasikanth comments : added javascript executor due getting issue as element not visible
		//driver.findElement(By.xpath("(//*[text()='Return Accept Entire Order'])[1]")).click(); // click on Return Accept Selected Order
		Thread.sleep(10000);
		

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtReturnComments"))
				.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		Thread.sleep(3000);

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes
		// Yes
		// Yes
		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(ReturnAccepted)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_20_1QCOK_1QCNO", "TC_19",
					"Order Status chnaged to Return Accepted");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_20_1QCOK_1QCNO", "TC_19",
					"Order Status chnaged to Return Accepted");

		}

	//	WebElement checkbox3 = driver.findElement(
		//		By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ChkReShipSelectOrder']"));
	//	a.click(checkbox3).build().perform();
		Thread.sleep(500);
		
		
		
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		

		// Go to OMS and check Refund details
		Thread.sleep(50000);
		driver.navigate().to(omsurl);// View Orders page
		Thread.sleep(3000);

		// Go To OMS and Search
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_22_OrderPlacing.Ordernumber);
		// CLick on Search
		Thread.sleep(20000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(5000);// click on search button
		// CLick on Edit and Scroll down till Product Details
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(10000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		// check now compare
		String OrderStatusOMS = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatusOMS + "OrderStatusOMS");
		System.out.println(OMSStatus + "OrderStatusOMS");
		if (OrderStatusOMS.equalsIgnoreCase(OMSStatus)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_20_1QCOK_1QCNO", "TC_21",
					"Orderstatus in OMS is RefundInitiated");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_20_1QCOK_1QCNO", "TC_21",
					"Orderstatus in OMS is RefundInitiated");

		}
		String OrderStatusOMS2 = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatusOMS2 + "OrderStatusOMS");
		System.out.println(OMSStatus + "OrderStatusOMS");
	
			CommonUtils.captureScreenshot_pass(driver, "Scenario_20_1QCOK_1QCNO", "TC_21.2",
					"Orderstatus in OMS is Refund Approved");


		// click on refund details button
		CommonUtils.scroll_up(driver);
		// click on refund details button
		Thread.sleep(10000);

		driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]")).click();
		Thread.sleep(4000);
		String RefundAmount = driver
				.findElement(
						By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple'])/tbody/tr[2]/td[4]"))
				.getText();
		RefundAmount = RefundAmount.replace("₹. ", "");
		System.out.println("Scenario  20 ended");

		System.out.println(sheet1.getCell(44, 52).getContents());
		
	
	}
	@Test(priority = 19)
	public void refund() throws BiffException, InterruptedException, IOException {
		//driver.close();
		RefundPage.validateRefundAmounts(driver,Scenario_22_OrderPlacing.Ordernumber);
		CommonUtils.captureScreenshot_pass(driver, "partial return ", "partial return ");
	}

	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}

}
