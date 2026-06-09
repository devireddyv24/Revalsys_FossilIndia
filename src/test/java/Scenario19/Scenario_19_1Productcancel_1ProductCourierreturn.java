package Scenario19;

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
import Scenario18.Scenario18_OrderPlace;
import junit.framework.Assert;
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

public class Scenario_19_1Productcancel_1ProductCourierreturn extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String Ordernumber;
	public String RefundAmount;
	public JavascriptExecutor JS;
	public static String Multiplestatus = "Multiple Statuses";
	public static String ReturnAWB = "Return AWB Assigned";
	public static String ReturnPicked = "Return Picked";
	public static String ReturnReceived = "Return Received";
	public static String QCok = "Return QC Ok";
	public static String ReturnAccepted = "Return Accepted";
	public static String OMSStatus = "Refund Initiated";
	public static String RTOinitiated = "RTO Initiated";
	public static String CourierReturn = "Courier Return";
	public static String Approved = "Approved";
	String ReasonSelect = "D3-Product quality is not good";
	String ReturnReasonSelect = "E34-Wrong product delivery";
	String ReturnReasonSelectCourierReturn = "E24-Customer Rejected_Refused-RTO";
	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public String returnurl = baseUrl + "/ViewReturnOrders"; // Update url as per requirement
	public static String SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = "RTS-INVOICE";
	public static String READYTOSCAN = "Ready To Scan";
	public static String PACKEDANDREADYTOSHIP = "Packed and Ready to Ship";
	public static String MANIFESTGENERATED = "Manifest Generated";
	public static String SHIPPED = "Shipped";
	public static String DELIVERED = "DELIVERED";
	public static String CANCELLED = "Cancelled";
	public static String RETURNINITIATED = "RETURN INITIATED";
	public static String REFUNDINITIATED = "REFUND INITIATED";
	public static String REFUNDCOMPLETED = "REFUND COMPLETED";
	public Scenario_19_OrderPlacing Scenario_19_OrderPlacing;

	@AfterClass
	public void end() {
		System.out.println(" Scenario 19 ended ");
		try {
			driver.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_19_OrderPlacing = new Scenario_19_OrderPlacing();
		Scenario_19_OrderPlacing.setUp();
		Scenario_19_OrderPlacing.orderpalcingUI();
		driver = getDriver();
		driver.navigate().to(omsurl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page testdata_Sasikanth.xls", 0);
		sheet1=Scenario_19_OrderPlacing.sheet1;
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "WSI - Regression Scenarios.xls", 0);
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath1 + "myexcel.xls", 0);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// CommonUtils.Authonitication_Login();
		CommonUtils.Thread_Sleep(6);
		CommonUtils.AdminLogin(driver);

		System.out.println("Scenario  19 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_19_1Productcancel_1ProductCourierreturn.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_19_1Productcancel_1ProductCourierreturn";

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

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 7; i++) {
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn",
							"TC_4", "order number found as system verified");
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
		//driver.findElement(By.xpath("//*[text()='Pending Orders']")).click();
		Thread.sleep(5000);
		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']"))
				.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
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

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 1; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(3000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:" + OrderStatus);
				// Running loop until file order status changed to rts pick
				if (OrderStatus.contains(RTSPICK)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn",
							"TC_06", "order number found as rts pick");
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
		// driver.findElement(By.xpath("//*[text()='Go To Main
		// Menu']")).click();Thread.sleep(2000);
		CommonUtils.scroll_up(driver);
		Thread.sleep(5000);
		Elements.Mainmenu.click();
		// click on site activity
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "/OrderScanForRTS");
		//driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
		Thread.sleep(2000);
		// click on order scan rts invoice module
		//driver.findElement(By.xpath("(//*[text()='Order Scan for RTS-Invoice'])[1]")).click();
		Thread.sleep(5000);
		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		// enter order number
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']"))
				.sendKeys(Scenario_19_OrderPlacing.Ordernumber + Keys.ENTER);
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
		fi = new File("testdata.xls");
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

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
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
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				// Running loop until file order status changed to rts invoice
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn",
							"TC_07.2", "order number found as rts invoice");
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
	public static void Order_PartialCancel_SV() throws Exception {
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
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
		WebElement checkbox = driver.findElement(
				By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_chkCancelOrder']"));
		a.click(checkbox).build().perform();
		Thread.sleep(500);

		driver.findElement(By.xpath(s.getCell(2, 51).getContents())).click();
		Thread.sleep(5000);// click on cancel selcted order button

		// popup selection
		Select Reason = new Select(driver.findElement(By.id(s.getCell(2, 52).getContents())));

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		Reason.selectByIndex(1);
		Thread.sleep(3000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement Remarks = driver.findElement(By.name(s.getCell(2, 79).getContents()));

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		Remarks.sendKeys(s.getCell(1, 2).getContents());

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 54).getContents())).click(); // click on customer in popup
		Thread.sleep(5000);
		String succeessmsg = s.getCell(2, 55).getContents();
		Thread.sleep(500); // wait untill close appears
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);
		if (OrderStatus.contains(CANCELLED)) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_06",
					"order item found as cancelled");
			System.out.println("order item found as cancelled-Pass");
		} else {
			System.out.println("order item found as cancelled-Fail");
		}

	}

	@Test(priority = 5)
	public void Readytoscan() throws Exception {
		// checking status is updated to rts form rts invoice status
		for (int i = 0; i <= 6; i++) {
			try {
				driver.navigate().to(omsurl);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");

				WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));

				fi = new File("testdata.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("OMS");
				ordernumberfield.clear();
				ordernumberfield.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
				Thread.sleep(4000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(40000);// click on search buttonThread.sleep(10000);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
						.getText();
				System.out.println(OrderStatus);
				// Running loop until file order status changed to rts
				if (OrderStatus.contains(READYTOSCAN)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn",
							"TC_09", "order item found as ready to scan");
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

		for (int i = 0; i <= 2; i++) {
			try {
				driver.navigate().to(omsurl);// View Orders page
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
				ordernumberfield.clear();
				fi = new File("testdata.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("OMS");
				ordernumberfield.clear();
				ordernumberfield.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
						.getText();
				System.out.println(OrderStatus);
				// Running loop until file order status changed to scan before manifest
				if (OrderStatus.contains(PACKEDANDREADYTOSHIP)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn",
							"TC_09", "order number found as scan before manifest");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
	}

	@Test(priority = 7)
	public void Order_ManifestGenerated() throws Exception {
		// checking status is updated manifest generated form scan before manifest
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
		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		OrderNumber.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Others");
		driver.findElement(By.id(s.getCell(2, 8).getContents())).click(); // click on Search button
		Thread.sleep(2000);
		driver.findElement(By.id(s.getCell(2, 9).getContents())).click();// Click on Checkbox
		driver.findElement(By.xpath(s.getCell(2, 6).getContents())).click();// Click on Trigger Manifest buttonwsiprod
		String Success = s.getCell(2, 10).getContents();
		Thread.sleep(500); // wait untill Success

		for (int i = 0; i <= 8; i++) {
			try {
				driver.navigate().to(omsurl);// View Orders page
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
				ordernumberfield.clear();
				fi = new File("testdata.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("OMS");
				ordernumberfield.clear();
				ordernumberfield.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
						.getText();
				System.out.println(OrderStatus);
				// Running loop until file order status changed to trigger manifest
				if (OrderStatus.contains(MANIFESTGENERATED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn",
							"TC_09", "order number found as trigger manifest");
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
		WebElement checkbox = driver
				.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ancShowStatusDetails"));
		a.click(checkbox).build().perform();
		Thread.sleep(500);// click on plus icon
		Select statuschange = new Select(driver
				.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ddlStatus'])")));// change
																														// to
																														// shipped

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3, 4).getContents());
		Thread.sleep(4000);// select status

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement comment = driver
				.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_txtComments"));

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3, 4).getContents());
		// click on save
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_btnUpdateStatus")).click();// click
																													// on
																													// ok
		Thread.sleep(3000);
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
		ordernumberfield.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
						.getText();
				System.out.println(OrderStatus);
				// Running loop until file order status changed to shipped
				if (OrderStatus.contains(SHIPPED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn",
							"TC_10", "order number found as shipped");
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
	public void Order_Courierreturn() throws Exception {
		// Change to Courier Return
		Actions a = new Actions(driver);
		driver.navigate().to(omsurl);
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield3 = driver.findElement(By.id(s.getCell(2, 3).getContents()));

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield3.clear();
		ordernumberfield3.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(10000);// click on search buttonThread.sleep(10000);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);

		// select Courier Return and change

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement checkbox = driver
				.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_chkCourierReturnOrder"));
		a.click(checkbox).build().perform();
		Thread.sleep(500);
		CommonUtils.scrolldown(500);
		Thread.sleep(5000);
		WebElement Button = driver.findElement(By.xpath("(//*[text()='Courier Return Selected Order'])[2]"));// click on
																												// entire
		// button

		a.click(Button).build().perform();
		Thread.sleep(5000);

		Select Reason = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlSubReturnReason")));// Reason
		// DRPDwn
		Reason.selectByIndex(1);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_lbtnEntireRetunnProcessTypeKK\"]"))
				.click();
		Thread.sleep(3000);// click on customer
		try {
			driver.findElement(By.xpath("(//*[text()='Yes'])[2]")).click();
			Thread.sleep(5000);// click on Yes
		} catch (Exception e) {
		}
		Thread.sleep(3000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
				.getText();
		if (OrderStatus.equalsIgnoreCase(CourierReturn)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_11",
					"2nd Product Has been Courier Returned");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_11",
					"2nd Product Has been Courier Returned");

		}

	}
	
	
	@Test(priority = 10)
	public void ReturnReceived() throws Exception {
		//checking status is updated to return received form return picked status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_19_OrderPlacing.Ordernumber);// enter Order number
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
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails")).click();// click on plus
		Thread.sleep(2000);

		Select Status = new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));// Reason DRPDwn
		Status.selectByVisibleText(ReturnReceived);// Select Status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Scenario_19_OrderPlacing.Ordernumber);// enter Coments
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")).click(); // click on Save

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
			CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_12",
					"Order Status chnaged to Return Received");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_12",
					"Order Status is not chnaged to Return Received");

		}
	}


	@Test(priority = 11)
	public void QCOk() throws Exception {
		// checking status is updated to qc ok form return received status
		Actions a = new Actions(driver);
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_19_OrderPlacing.Ordernumber);// enter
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

		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Scenario_19_OrderPlacing.Ordernumber);// enter
																													// Comments
		Thread.sleep(3000);
		driver.findElement(By.id(s.getCell(2, 58).getContents())).click(); // click on Save

		Thread.sleep(5000);// click on Yes
		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(QCok)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_12",
					"Order Status chnaged to QC Ok");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_12",
					"Order Status is not chnaged to QC Ok");

		}
	}

	@Test(priority = 12)
	public void ReturnAcepted() throws Exception {
		driver.navigate().to(returnurl);// View return Orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		// checking status is updated to return accepted form qc ok status by service
		Thread.sleep(40000);
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(5000);// click on search button
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[text()='Return Accept Entire Order'])[1]")).click(); // click on return
																								// accepted Entire Order
		Thread.sleep(10000);

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtReturnComments"))
				.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
		Thread.sleep(3000);

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes

		String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
		OrderStatus = OrderStatus.replace("STATUS :", "");
		System.out.println("retrun status is: " + OrderStatus);

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(ReturnAccepted)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_13",
					"Order Status chnaged to Return Accepted");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_19_1Productcancel_1ProductCourierreturn", "TC_13",
					"Order Status is not chnaged to Return Accepted");

		}
		// Go to OMS and check Refund details
		Thread.sleep(30000);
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
		ordernumberfield.sendKeys(Scenario_19_OrderPlacing.Ordernumber);
		// CLick on Search
		Thread.sleep(50000);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatusOMS + "OrderStatusOMS");
		System.out.println(OMSStatus + "OrderStatusOMS");
		if (OrderStatusOMS.equalsIgnoreCase(OMSStatus)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_18_1Productcancel_1Productreturn", "TC_19",
					"Orderstatus in OMS is RefundInitiated");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_18_1Productcancel_1Productreturn", "TC_19",
					"Orderstatus in OMS is RefundInitiated");

		}
		// click on refund details button
		// click on refund details button
		// click on refund details button
		CommonUtils.scroll_up(driver);
		for (int i = 0; i <= 10; i++) {
			driver.navigate().refresh();
			Thread.sleep(60000);
			try {
				Thread.sleep(10000);

				driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]")).click();
				Thread.sleep(4000);
				RefundAmount = driver
						.findElement(By.xpath(
								"(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple'])/tbody/tr[2]/td[4]"))
						.getText();
				RefundAmount = RefundAmount.replace("₹. ", "");
				Thread.sleep(4000);

				System.out.println(sheet1.getCell(44, 52).getContents());
				break;
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		System.out.println("Scenario  19 ended");
		System.out.println(sheet1.getCell(44, 60).getContents());
		if (RefundAmount.equals(sheet1.getCell(44, 60).getContents())) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_18_1Productcancel_1Productreturn", "TC_13",
					"Refund details displaying correctly after Return");
		} else {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_18_1Productcancel_1Productreturn", "TC_13",
					"Refund details not displaying correctly after Return");

		}
		
		RefundPage.validateRefundAmounts(driver,Scenario_19_OrderPlacing.Ordernumber);
	}

	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}

}
