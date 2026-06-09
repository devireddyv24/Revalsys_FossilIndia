package Scenario31;

import java.awt.AWTException;
import java.io.File;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import CommonMethods.RefundPage;
import Excels.Excels;
import Scenario30.Scenario_30_OrderPlacing;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Scenario31_PartialCourierReturn extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String RefundAmount;
	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public String returnurl = baseUrl + "/ViewReturnOrders"; // Update url as per requirement

	public static String CourierReturn = "Courier Return";
	public static String QCok = "Return QC Ok";
	public static String SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String ReturnAccepted = "Return Accepted";
	public static String OMSStatus = "Refund Initiated";
	public static String ReturnReceived = "Return Received";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = "RTS-Invoice";
	public static String READYTOSCAN = "Ready To Scan";
	public static String PACKEDANDREADYTOSHIP = "Packed and Ready to Ship";
	public static String MANIFESTGENERATED = "Manifest Generated";
	public static String SHIPPED = "Shipped";
	public static String DELIVERED = "Delivered";
	public Scenario_31_OrderPlacing Scenario_31_OrderPlacing;
	public static String MANIFESTFAILURE = "Manifest Failure";
	
	@AfterClass
	public void ended () {
		System.out.println(" Scenario 31 Ended");
		try {
			driver.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_31_OrderPlacing = new Scenario_31_OrderPlacing();
		Scenario_31_OrderPlacing.setUp();
		Scenario_31_OrderPlacing.orderpalcingUI();
		driver=Scenario_31_OrderPlacing.driver;
		//driver = getDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
		sheet1=Scenario_31_OrderPlacing.sheet1;
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath1 + "myexcel.xls", 0);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin
		Thread.sleep(4000);
		CommonUtils.AdminLogin(driver);
		System.out.println("Scenario  31 started");

		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario31_PartialCourierReturn.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario31_PartialCourierReturn";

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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_4",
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
		Elements.Mainmenu.click();
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "//ViewPendingOrders");
		// click on site activity
	//	driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
		Thread.sleep(2000);
		// click pending orders
		//driver.findElement(By.xpath("//*[text()='Pending Orders']")).click();
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']"))
				.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_06",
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
		//Elements.Mainmenu.click();
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "/OrderScanForRTS");
		// click on site activity
		//driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
		Thread.sleep(2000);
		// click on order scan rts invoice module
		//driver.findElement(By.xpath("(//*[text()='Order Scan for RTS-Invoice'])[1]")).click();
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		// enter order number
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']"))
				.sendKeys(Scenario_31_OrderPlacing.Ordernumber + Keys.ENTER);
		scrolldown(600);
		Thread.sleep(9000);
		driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input"))
				.click();
		Thread.sleep(2000);
		// click on submit
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")),
				driver);
		Thread.sleep(9000);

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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
						.getText();
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to rts invoice
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_07.2",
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

	@Test(priority = 4)
	public void Readytoscan() throws Exception {
		// checking status is updated to rts form rts invoice status
		for (int i = 0; i <= 8; i++) {
			try {
				Thread.sleep(50000);
				driver.navigate().refresh();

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
				// Running loop until file order status changed to rts
				if (OrderStatus.contains(READYTOSCAN)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_08",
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

	@Test(priority = 5)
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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
						.getText();
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to scan before manifest
				if (OrderStatus.contains(PACKEDANDREADYTOSHIP)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_09",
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
	@Test(priority = 6)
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
		OrderNumber.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);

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
					Thread.sleep(5000);// click on Yes
					CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn",
							"Order_ManifestFailure",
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
		ordernumberfield2.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "Order_ManifestFailure",
					"order number is updated to manifest generated");
			System.out.println("order is updated to manifest generated");

		} else {// if close
			System.out.println("order is not updated to manifest generated");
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
		    ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
		    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
		    Thread.sleep(5000); // Wait for the search results
		    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
		    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
		}

	@Test(priority = 7)
	public void Order_ManifestGenerated() throws Exception {
		// checking status is updated manifest generated form scan before manifest
		// status
		
		//Added by Vamshidhar
		String currentStatus = getCurrentOrderStatus();
		if (currentStatus.equals(SHIPPED) || currentStatus.equals(DELIVERED)) {
			System.out.println("Order status is already " + currentStatus + ". Skipping Manifest Generated check.");
			return; // Skip this method
		}
		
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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 8; i++) {
			try {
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
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to trigger manifest
				if (OrderStatus.contains(MANIFESTGENERATED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_09",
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
		// checking status is updated to shipped form manifest generated status
		//Added by Vamshidhar
		String currentStatus = getCurrentOrderStatus();
	    if (currentStatus.equals(DELIVERED)) {
	        System.out.println("Order status is already " + currentStatus + ". Skipping Shipped check.");
	        return; // Skip this method
	    }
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

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus")).click();// click
																													// on
																													// ok
		Thread.sleep(3000);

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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
						.getText();
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to shipped
				if (OrderStatus.equals(SHIPPED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_10",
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

	@Test(priority = 9)
	public void Order_PartialCourierreturn() throws Exception {
		// Change to Courier Return
		Actions a = new Actions(driver);
		driver.navigate().to(omsurl);
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield3 = driver.findElement(By.id(s.getCell(2, 3).getContents()));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield3.clear();
		ordernumberfield3.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
		Thread.sleep(3000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='Courier Return Selected Order'])[1]")),
				driver);
		Thread.sleep(3000);
		CommonUtils.scrolldown(500);
		Thread.sleep(5000);
		WebElement Scroll = driver.findElement(By.id(s.getCell(2, 30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Scroll);
		Thread.sleep(1500);
		Actions a2 = new Actions(driver);
		Thread.sleep(2000);
		WebElement checkbox = driver.findElement(
				By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_chkCourierReturnOrder'])[1]"));
		a2.click(checkbox).build().perform();
		Thread.sleep(500);
		WebElement Button = driver.findElement(By.xpath("(//*[text()='Courier Return Selected Order'])[2]"));// click on
																												// courier
																												// selected
		// button

		a2.click(Button).build().perform();
		Thread.sleep(5000);

		Select Reason = new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlSubReturnReason")));// Reason
		// DRPDwn
		Reason.selectByIndex(1);
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lbtnEntireRetunnProcessTypeKK'])")).click();
		Thread.sleep(3000);// click on customer
		try {
			driver.findElement(By.xpath("(//*[text()='Yes'])[2]")).click();
			Thread.sleep(5000);// click on Yes
		} catch (Exception e) {
		}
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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 1; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(10000);// click on search buttonThread.sleep(10000);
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
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to courier returned
				if (OrderStatus.equalsIgnoreCase(CourierReturn)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_30_EntireCourierReturn_Shipping", "TC_11",
							"order number found as courier return");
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
	public void validatingAmount() throws Exception {
		// getting subtotal and grand total amount
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		CommonUtils.scrollTOElement(
				driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblOrderValue'])[1]")), driver);
		Thread.sleep(3000);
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
		// comparing getting data with excel
		if (Split_Subtotal.contains(CommonUtils.getExcelData(10, 105, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_12.2",
					"subtotal is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario31_PartialCourierReturn", "TC_12.2",
					"subtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if (Split_GrandTotal_In_BE.contains(CommonUtils.getExcelData(10, 105, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_12.3",
					"grandtotal is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario31_PartialCourierReturn", "TC_12.3",
					"grandtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if (Split_Shipping_In_BE.contains("0.00")) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_12.4",
					"shipping is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario31_PartialCourierReturn", "TC_12.4",
					"shipping is not displaying as per excel");
			System.out.println("Fail");
		}

	}

	@Test(priority = 11)
	public void ReturnReceived() throws Exception {
		// checking status is updated to return received form return picked status
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_31_OrderPlacing.Ordernumber);// enter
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
				.sendKeys(Scenario_31_OrderPlacing.Ordernumber);// enter Coments
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']"))
				.click(); // click on Save
		Thread.sleep(10000);
		Thread.sleep(3000);
//		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario31_EntireReturnOrders_wsi", "TC_16",
					"Order Status chnaged to Return Received");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario31_EntireReturnOrders_wsi", "TC_16",
					"Order Status is not chnaged to Return Received");

		}
	}

	// Check Statuses From QC OK to Return Accepted in Return Orders
	// Module

	@Test(priority = 12)
	public void QCOk() throws Exception {
		// checking status is updated to qc ok form return received status
		Actions a = new Actions(driver);
		driver.navigate().to(returnurl);// View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_31_OrderPlacing.Ordernumber);// enter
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

		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Scenario_31_OrderPlacing.Ordernumber);// enter
																													// Comments
		Thread.sleep(3000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']"))
				.click(); // click on Save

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
			CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_13",
					"Order Status chnaged to QC Ok");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario31_PartialCourierReturn", "TC_13",
					"Order Status is not chnaged to QC Ok");

		}
	}

	@Test(priority = 13)
	public void ReturnAcepted() throws Exception {
		driver.navigate().to(returnurl);// View return Orders page
		// checking status is updated to return accepted form qc ok status by service
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		// checking status is updated to return accepted form qc ok status by service
		Thread.sleep(40000);
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(5000);// click on search button
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);
		CommonUtils.scrolldown(200);
		Thread.sleep(500);
		CommonUtils.scroll_up(driver);
		WebElement element = driver.findElement(By.xpath("(//*[text()='Return Accept Entire Order'])[1]"));
		JavascriptExecutor executor = (JavascriptExecutor)driver;  
		executor.executeScript("arguments[0].click();", element);  //sasikanth comments : added javascript executor due getting issue as element not visible
		//driver.findElement(By.xpath("(//*[text()='Return Accept Entire Order'])[1]")).click(); // click on Return Accept Selected Order
		Thread.sleep(10000);
		

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtReturnComments"))
				.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
		Thread.sleep(3000);

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		OrderStatus = OrderStatus.replace("STATUS :", "");
		System.out.println("retrun status is: " + OrderStatus);
		if (OrderStatus.equalsIgnoreCase(ReturnAccepted)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario31_PartialCourierReturn", "TC_14",
					"Order Status chnaged to Return Accepted");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario31_PartialCourierReturn", "TC_14",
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
		ordernumberfield.sendKeys(Scenario_31_OrderPlacing.Ordernumber);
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
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatusOMS + "OrderStatusOMS");
		System.out.println(OMSStatus + "OrderStatusOMS");
		
		System.out.println("Scenario  31 ended");
		RefundPage.validateRefundAmounts(driver,Scenario_31_OrderPlacing.Ordernumber);
			

		}


		
		

	

	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}
}
