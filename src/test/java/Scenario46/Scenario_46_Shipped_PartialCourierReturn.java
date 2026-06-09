package Scenario46;

import java.awt.AWTException;
import java.io.File;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import Excels.Excels;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Scenario_46_Shipped_PartialCourierReturn extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public static Scenario_46_OrderPlacing Scenario_46_OrderPlacing;
	public Sheet sheet;
	public Sheet sheet1;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String omsurl = baseUrl + "/ViewOrders";
	public static String SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = "RTS-Invoice";
	public static String READYTOSCAN = "Ready To Scan";
	public static String PACKEDANDREADYTOSHIP = "Packed and Ready to Ship";
	public static String MANIFESTGENERATED = "Manifest Generated";
	public static String SHIPPED = "Shipped";
	public static String DELIVERED = "Delivered";
	String ReturnReasonSelectCourierReturn = "Color Mismatch";
	public static String CourierReturn = "Courier Return";

	public static String MANIFESTFAILURE = "Manifest Failure";

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_46_OrderPlacing = new Scenario_46_OrderPlacing();
		Scenario_46_OrderPlacing.setUp();
		Scenario_46_OrderPlacing.orderpalcingUI();
		driver = getDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
		sheet1=Scenario_46_OrderPlacing.sheet1;

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin

		CommonUtils.AdminLogin(driver);

		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_46//Scenario_46_Shipped_PartialCourierReturn.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_46_Shipped_PartialCourierReturn";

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
		ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
				System.out.println("oms status is:" + OrderStatus);
				// Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_4",
							"order item found as system verified");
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
		driver.navigate().to(baseUrl + "/ViewPendingOrders");
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']"))
				.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
		ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_06",
							"order item found as rts pick");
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
		driver.navigate().to(baseUrl + "/OrderScanForRTS");
		Thread.sleep(5000);
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		// enter order number
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']"))
				.sendKeys(Scenario_46_OrderPlacing.Ordernumber + Keys.ENTER);
		scrolldown(600);
		Thread.sleep(9000);
		driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input"))
				.click();
		Thread.sleep(2000);
		Thread.sleep(3000);

		scrolldown(600);
		Thread.sleep(9000);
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
		ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_07.2",
							"order item found as rts invoice");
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

		for (int i = 0; i <= 5; i++) {
			try {
				driver.navigate().to(omsurl);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
				ordernumberfield.clear();
				ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(30000);// click on search buttonThread.sleep(10000);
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
				if (OrderStatus.contains(READYTOSCAN)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_08",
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
		String Couriername = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblCourierName'])"))
				.getText();
		System.out.println(Couriername);
		String AWBnumber = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber'])"))
				.getText();
		System.out.println(AWBnumber);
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
		ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_09",
							"order item found as scan before manifest");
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
		OrderNumber.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
		ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);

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
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn",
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
		ordernumberfield2.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn",
					"Order_ManifestFailure", "order number is updated to manifest generated");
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
		    ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
		    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
		    Thread.sleep(5000); // Wait for the search results
		    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
		    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
		}

	@Test(priority = 7)
	public void Order_ManifestGenerated() throws Exception {
		// checking status is updated manifest generated form scan before manifest
		// status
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
		ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
		for (int i = 0; i <= 10; i++) {
			try {
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
				Thread.sleep(60000);// click on search buttonThread.sleep(10000);
				fi = new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				Thread.sleep(30000);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_10",
							"order item found as trigger manifest");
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

		  String currentStatus = getCurrentOrderStatus();
			    if (currentStatus.equals(DELIVERED)) {
			        System.out.println("Order status is already " + currentStatus + ". Skipping Shipped check.");
			        return; // Skip this method
			    }
		driver.navigate().to(omsurl);// View Orders page

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfields = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfields.clear();
		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfields.clear();
		ordernumberfields.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(50000);// click on search buttonThread.sleep(10000);

		// checking status is updated to shipped form manifest generated status
		Thread.sleep(4000);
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
			fi = new File("elementlocators.xls");
			wb = Workbook.getWorkbook(fi);
			s = wb.getSheet("Ordermanagement");

			String statusc = s.getCell(2, 76).getContents();
			Thread.sleep(500); // wait untill close appears
			// Thread.sleep(500);
			fi = new File("elementlocators.xls");
			wb = Workbook.getWorkbook(fi);
			s = wb.getSheet("Ordermanagement");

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
		ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_11",
							"order item found as shipped");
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
	public void validatingAmount() throws Exception {
		// getting subtotal and grand total amount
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
		if (Split_Subtotal.contains(CommonUtils.getExcelData(11, 151, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_12.2",
					"subtotal is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_12.2",
					"subtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if (Split_GrandTotal_In_BE.contains(CommonUtils.getExcelData(11, 151, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_12.3",
					"grandtotal is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_12.3",
					"grandtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if (Split_Shipping_In_BE.contains("0.00")) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_12.4",
					"shipping is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_12.4",
					"shipping is not displaying as per excel");
			System.out.println("Fail");
		}

	}

	@Test(priority = 10)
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
		ordernumberfield3.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
		Reason.selectByVisibleText(ReturnReasonSelectCourierReturn);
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
		ordernumberfield.sendKeys(Scenario_46_OrderPlacing.Ordernumber);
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
				if (OrderStatus.contains(CourierReturn)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_46_Shipped_PartialCourierReturn", "TC_13",
							"order item found as courier return");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		driver.close();

	}

}
