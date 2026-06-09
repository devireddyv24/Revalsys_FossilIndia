package Scenario39;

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
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.google.common.base.CharMatcher;
import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import Excels.Excels;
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

public class Scenario39_Reship_Delivered extends BaseSetup {
	public static Scenario_39_OrderPlacing Scenario_39_OrderPlacing;
	public Scenario39_EntireReturnOrders_qcok Scenario39_EntireReturnOrders_qcok;
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String Ordernumber;
	public JavascriptExecutor JS;
	public static String Multiplestatus = "Multiple Statuses";
	public static String ReturnAWB = "Return AWB Assigned";
	public static String ReturnPicked = "Return Picked";
	public static String ReturnReceived = "Return Received";
	public static String QCok = "Return QC Ok";
	public static String QCno = "Return QC No";
	public static String ReturnAccepted = "Return Accepted";
	public static String ReturnRejected = "Return Rejected";
	public static String OMSStatus = "Refund Initiated";
	public static String RTOinitiated = "RTO Initiated";
	public static String RTORejected = "RTO Rejected";
	public static String Approved = "Approved";
	public static String Reship = "Reship";
	public static String Reshipoms = "RETURN WITH RESHIP";
	String ReasonSelect = "D3-Product quality is not good";
	String ReturnReasonSelect = "E34-Wrong product delivery";
	public String Reshipnewordernumber;
	public String Recommendedcourier;
	public static String SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	public static String omsurl = baseUrl + "/ViewOrders";
	public String returnurl = baseUrl + "/ViewReturnOrders";
	public static String CourierName = "BlueDart";
	public static String MANIFESTFAILURE = "MANIFEST FAILURE";

	
	@AfterClass
	public void end() {
		System.out.println("____****__Scenario 39 ended____****___");
		try {
			driver.close();
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_39_OrderPlacing = new Scenario_39_OrderPlacing();
		Scenario39_EntireReturnOrders_qcok = new Scenario39_EntireReturnOrders_qcok();
		Scenario39_EntireReturnOrders_qcok.setUp();
		Scenario39_EntireReturnOrders_qcok.Returnproduct();
		Scenario39_EntireReturnOrders_qcok.ReturnApproved();
		Scenario39_EntireReturnOrders_qcok.ReturnAWBAssigned();
		Scenario39_EntireReturnOrders_qcok.ReturnPicked();
		Scenario39_EntireReturnOrders_qcok.ReturnReceived();
		Scenario39_EntireReturnOrders_qcok.QCOk();
		driver=Scenario39_EntireReturnOrders_qcok.driver;
		//driver = getDriver();
		Thread.sleep(3000);
		driver.get(baseUrl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		// sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page
		// TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
		sheet1=Scenario39_EntireReturnOrders_qcok.sheet1;
		// Login to Admin

		//CommonUtils.AdminLogin(driver);
		Thread.sleep(4000);
		CommonUtils.Reports("Scenario_39//Scenario39_Reship_Delivered.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario39_Reship_Delivered";

	}

	// Update QC No to Reship in return orders

	@Test(priority = 1)
	public void Reship() throws Exception {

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
		ordernumberfield.sendKeys(Scenario_39_OrderPlacing.Ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(5000);// click on search buttonThread.sleep(10000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		CommonUtils.scrolldown(200);
		Thread.sleep(3000);
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);
		CommonUtils.scroll_down(driver);
		Thread.sleep(3000);
		CommonUtils.scroll_up(driver);
		Thread.sleep(3000);
		CommonUtils.scrolldown(200);
		Thread.sleep(3000);
		
		//check it and remove
		
		WebElement reship=driver.findElement(By.xpath("(//*[text()='ReShip Entire Order'])[1]")); // click on ReShip Entire Order
		Actions act=new Actions(driver);
		act.moveToElement(reship).perform();
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // 10 seconds timeout
			WebElement button = wait.until(ExpectedConditions.elementToBeClickable(reship));
			button.click();
		}
		catch (Exception e) {
			// TODO: handle exception
			e.getMessage();
		}
		try {
			 JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

	            // Execute JavaScript to click the button
	            jsExecutor.executeScript("arguments[0].click();", reship);
		}
		catch (Exception e) {
			// TODO: handle exception
			e.getMessage();
		}
		
	
		Elements.Manual_courier.click(); // Click on Manual Courier radio button
		CommonUtils.Thread_Sleep(5);
		CommonUtils.selectdropdown(Elements.Courier_dropdown, "visibleText", CourierName);
		CommonUtils.Thread_Sleep(3);
		Elements.AWB_number_textbox.sendKeys("1177" + CommonUtils.generateRandomDigits(5)); // Enter AWB Number
		Elements.Comments_textbox_Reship.sendKeys(Scenario_39_OrderPlacing.Ordernumber); // Enter Comments
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scrollTOElement(Elements.Comments_textbox_Reship, driver);
		CommonUtils.Thread_Sleep(3);
		Elements.Yes_btn.click(); // Click on Yes button
		CommonUtils.Thread_Sleep(3);

		// get reship success message text
		String Reshipsuccessmsg = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblupdatemsg']"))
				.getText();
		System.out.println(Reshipsuccessmsg);
		Reshipnewordernumber = Reshipsuccessmsg
				.replace("RETURN ORDER DETAILS SUCCESSFULLY UPDATED. YOUR RESHIPMENT ORDER NUMBER IS ", "");
		System.out.println(Reshipnewordernumber);
		// Get Status Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		if (OrderStatus.contains(Reship)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_18",
					"Order Status chnaged to Reship");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario39_Reship_Delivered", "TC_18",
					"Order Status is not chnaged to Reship");

		}
	}

	// check old order in reshipped status in oms

	@Test(priority = 2)
	public void Ordernumber_Reshipped() throws Exception {
		// checking new order status is updated to system verified form verified status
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

		ordernumberfield.sendKeys(Scenario_39_OrderPlacing.Ordernumber);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		// getting recommended courier
		Recommendedcourier = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblCourierName'])[1]"))
				.getText();
		System.out.println(Recommendedcourier);
		Thread.sleep(4000);
		driver.navigate().refresh();
		driver.navigate().to(omsurl);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield2 = driver.findElement(By.id(s.getCell(2, 3).getContents()));

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");

		ordernumberfield2.sendKeys(Scenario_39_OrderPlacing.Ordernumber);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(10000);// click on search buttonThread.sleep(10000);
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
				String OrderStatus = driver.findElement(By.xpath("(//*[@class='spndates spnorderstatus'])[2]"))
						.getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:" + OrderStatus);
				// Running loop until file order status changed to Reship
				if (OrderStatus.contains(Reshipoms)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_19",
							"order number found as Return with reship");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
	}

	/*
	 * @Test(priority = 3) public void Ordernumber_SystemVerified() throws
	 * Exception{ //checking new order status is updated to system verified form
	 * verified status //CommonUtils.selectdropdown(driver.findElement(By.xpath(
	 * "(//*[@id='ctl00_ddlSiteChange'])")), "visibleText", "watchstationindia");
	 * Thread.sleep(4000); driver.navigate().refresh();
	 * driver.navigate().to(omsurl); fi=new File("elementlocators.xls");wb =
	 * Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
	 * 
	 * WebElement
	 * ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
	 * 
	 * fi=new File("TestData.xls");wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("OMS"); ordernumberfield.clear();
	 * ordernumberfield.sendKeys(Reshipnewordernumber); fi=new
	 * File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("Ordermanagement");
	 * driver.findElement(By.id(s.getCell(2,4).getContents())).click();
	 * Thread.sleep(10000);//click on search buttonThread.sleep(10000); for(int
	 * i=0;i<=7;i++) { try { fi=new File("elementlocators.xls");wb =
	 * Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
	 * driver.findElement(By.id(s.getCell(2,4).getContents())).click();
	 * Thread.sleep(30000);//click on search buttonThread.sleep(10000); fi=new
	 * File("elementlocators.xls"); wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("Ordermanagement"); String
	 * OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).
	 * getText(); OrderStatus=OrderStatus.replace("STATUS :", "");
	 * System.out.println("oms status is:"+OrderStatus); //Running loop until file
	 * order status changed to system verified if
	 * (OrderStatus.contains(SYSTEMVERIFIED)) {
	 * CommonUtils.captureScreenshot_pass(driver,"Scenario39_Reship_Delivered",
	 * "TC_20","order number found as system verified"); System.out.println("Pass");
	 * break; }//if close }//try close catch(Exception e) {
	 * System.out.println("Fail"); }//catch close }//for close }
	 * 
	 * @Test(priority = 4) public void PendingOrders() throws Exception { //checking
	 * new order status is updated to rts pick form system verified status //pending
	 * orders Elements.Mainmenu.click(); Thread.sleep(5000); //click on site
	 * activity
	 * driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
	 * Thread.sleep(2000); //click pending orders
	 * driver.findElement(By.xpath("//*[text()='Pending Orders']")).click();Thread.
	 * sleep(5000); fi=new File("TestData.xls");wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("OMS");
	 * driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	 * ).sendKeys(Reshipnewordernumber);
	 * driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	 * ).click();Thread.sleep(5000); driver.findElement(By.xpath(
	 * "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_cbPendingOrder']")).
	 * click();Thread.sleep(1000); //click on submit
	 * driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnExtract']"
	 * )).click();Thread.sleep(5000);
	 * 
	 * // driver.navigate().to(omsurl); fi=new File("elementlocators.xls");wb =
	 * Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
	 * 
	 * WebElement
	 * ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
	 * 
	 * fi=new File("TestData.xls");wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("OMS"); ordernumberfield.clear();
	 * ordernumberfield.sendKeys(Reshipnewordernumber); for(int i=0;i<=2;i++) { try
	 * { fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("Ordermanagement");
	 * driver.findElement(By.id(s.getCell(2,4).getContents())).click();
	 * Thread.sleep(5000);//click on search buttonThread.sleep(10000); fi=new
	 * File("elementlocators.xls"); wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("Ordermanagement"); String
	 * OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).
	 * getText(); OrderStatus=OrderStatus.replace("STATUS :", "");
	 * System.out.println("oms status is: "+OrderStatus); //Running loop until file
	 * order status changed to rts pick if (OrderStatus.contains(RTSPICK)) {
	 * CommonUtils.captureScreenshot_pass(driver,"Scenario39_Reship_Delivered",
	 * "TC_21","order number found as rts pick"); System.out.println("Pass"); break;
	 * }//if close }//try close catch(Exception e) { System.out.println("Fail");
	 * }//catch close }//for close
	 * 
	 * }
	 * 
	 * 
	 * @Test(priority = 5) public void OrderScanforRTS() throws Exception {
	 * //checking new order status is updated to rts invoice form rts pick status
	 * //order scan rts invoice
	 * driver.findElement(By.xpath("//*[text()='Go To Main Menu']")).click();Thread.
	 * sleep(2000); Thread.sleep(3000);
	 * 
	 * //click on site activity
	 * driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();
	 * Thread.sleep(2000); //click on order scan rts invoice module
	 * driver.findElement(By.xpath("(//*[text()='Order Scan for RTS-Invoice'])[1]"))
	 * .click();Thread.sleep(5000); fi=new File("TestData.xls");wb =
	 * Workbook.getWorkbook(fi); s = wb.getSheet("OMS"); //enter order number
	 * driver.findElement(By.xpath(
	 * "//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']")).sendKeys(
	 * Reshipnewordernumber+Keys.ENTER); Thread.sleep(3000); String Quanity
	 * =driver.findElement(By.xpath(
	 * "(//*[@id='ctl00_ContentPlaceHolder1_lblTotalQuantity'])")).getText();
	 * System.out.println(Quanity); if(Quanity.equals(CommonUtils.getExcelData(9,
	 * 106, sheet1))) {
	 * CommonUtils.captureScreenshot_pass(driver,"Scenario39_Reship_Delivered",
	 * "TC_7","Quantity is displaying as per oms"); System.out.println("Pass"); }
	 * else {
	 * CommonUtils.captureScreenshot_fail(driver,"Scenario39_Reship_Delivered",
	 * "TC_7","Quantity is not displaying as per oms"); System.out.println("Fail");
	 * } scrolldown(600); Thread.sleep(9000); driver.findElement(By.
	 * xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input"
	 * )).click();Thread.sleep(2000); //click on submit driver.findElement(By.xpath(
	 * "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")).click();Thread.sleep(
	 * 4000);
	 * 
	 * 
	 * String SuccessMessage=driver.findElement(By.xpath(
	 * "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();
	 * 
	 * if(SuccessMessage.contains("Order Processed successfully.")) {
	 * System.out.println("Success in OrderScan for RTS Invoice-Pass"); } else {
	 * System.out.println("Success in OrderScan for RTS Invoice-Fail"); } //click on
	 * download orders
	 * driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnExtract")).click();//
	 * validate downloaded pdf driver.navigate().to(omsurl); fi=new
	 * File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("Ordermanagement");
	 * 
	 * WebElement
	 * ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
	 * 
	 * fi=new File("TestData.xls");wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("OMS"); ordernumberfield.clear();
	 * ordernumberfield.sendKeys(Reshipnewordernumber); for(int i=0;i<=2;i++) { try
	 * { fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("Ordermanagement");
	 * driver.findElement(By.id(s.getCell(2,4).getContents())).click();
	 * Thread.sleep(5000);//click on search buttonThread.sleep(10000); fi=new
	 * File("elementlocators.xls"); wb = Workbook.getWorkbook(fi); s =
	 * wb.getSheet("Ordermanagement"); String
	 * OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).
	 * getText(); OrderStatus=OrderStatus.replace("STATUS :", "");
	 * System.out.println("oms status is: "+OrderStatus); //Running loop until file
	 * order status changed to rts invoice if (OrderStatus.contains(RTSINVOICE)) {
	 * CommonUtils.captureScreenshot_pass(driver,"Scenario39_Reship_Delivered",
	 * "TC_22","order number found as rts invoice"); System.out.println("Pass");
	 * break; }//if close }//try close catch(Exception e) {
	 * System.out.println("Fail"); }//catch close }//for close
	 * 
	 * }
	 */

	@Test(priority = 6)
	public void Readytoscan() throws Exception {
		// checking new order status is updated to rts form rts invoice status
		Thread.sleep(4000);
		driver.navigate().to(omsurl);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Reshipnewordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(50000);// click on search buttonThread.sleep(10000);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_23",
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

	@Test(priority = 7)
	public void Order_PRS_through_SIBM() throws Exception {
		// checking new order status is updated to scan before manifest form rts status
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
		ordernumberfield.sendKeys(Reshipnewordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_24",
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
	@Test(priority = 8)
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
		OrderNumber.sendKeys(Reshipnewordernumber);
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
		ordernumberfield.sendKeys(Reshipnewordernumber);

		for (int i = 0; i <= 6; i++) {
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
                 Thread.sleep(5000);
                 try {
					driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_chkSelectAllApplyItems\"]")).click();
				} catch (Exception e) {
					// TODO: handle exception
				}
					driver.findElement(By.id(s.getCell(2, 58).getContents())).click();// click on ok
					Thread.sleep(5000);// click on Yes
					CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "Order_ManifestFailure",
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
		ordernumberfield2.sendKeys(Reshipnewordernumber);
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "Order_ManifestFailure",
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
		    ordernumberfield.sendKeys(Reshipnewordernumber);
		    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
		    Thread.sleep(5000); // Wait for the search results
		    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
		    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
		}

	@Test(priority = 9)
	public void Order_ManifestGenerated() throws Exception {
		//Added by Vamshidhar
		String currentStatus = getCurrentOrderStatus();
		if (currentStatus.equals(SHIPPED) || currentStatus.equals(DELIVERED)) {
			System.out.println("Order status is already " + currentStatus + ". Skipping Manifest Generated check.");
			return; // Skip this method
		}
		// checking new order status is updated manifest generated form scan before
		// manifest status
		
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
		ordernumberfield.sendKeys(Reshipnewordernumber);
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
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to trigger manifest
				if (OrderStatus.contains(MANIFESTGENERATED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_25",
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

	@Test(priority = 10)
	public void Order_Shipped() throws Exception {
		//Added by Vamshidhar
		String currentStatus = getCurrentOrderStatus();
		if (currentStatus.equals(DELIVERED)) {
			System.out.println("Order status is already " + currentStatus + ". Skipping Shipped check.");
			return; // Skip this method
		}
		// checking new order status is updated shipped form manifest generated status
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
		ordernumberfields.sendKeys(Reshipnewordernumber);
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

		driver.findElement(By.id(s.getCell(2, 58).getContents())).click();// click on ok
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
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Reshipnewordernumber);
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
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to shipped
				if (OrderStatus.contains(SHIPPED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_26",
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

	@Test(priority = 11)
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
		ordernumberfield.sendKeys(Reshipnewordernumber);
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
				String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
				OrderStatus = OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to rts
				if (OrderStatus.contains(DELIVERED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_27",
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

	@Test(priority = 12)
	public void validatingAmount() throws Exception {
		// getting subtotal and grand total amount
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		// getting payment mode
		String PaymentMode = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblPaymentMode'])[1]"))
				.getText();
		System.out.println(PaymentMode);
		if (PaymentMode.contains("Replacement")) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_28",
					"payment mode is displaying as Replacement");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario39_Reship_Delivered", "TC_28",
					"payment mode is not displaying as Replacement");
			System.out.println("Fail");
		}

		/// getting recommended courier
		String Recommendedcouriernew = driver
				.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblRecommendedCourier'])[1]")).getText();
		System.out.println(Recommendedcouriernew);
		// comparing recommended courier with old order

		if (Recommendedcouriernew.contains(Recommendedcourier)) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_28.2",
					"Recommended courier is matching as per old order");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario39_Reship_Delivered", "TC_28.2",
					"Recommended courier is not matching as per old order");
			System.out.println("Fail");
		}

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
		if (Split_Subtotal.contains(CommonUtils.getExcelData(11, 124, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_28.3",
					"subtotal is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario39_Reship_Delivered", "TC_28.3",
					"subtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if (Split_GrandTotal_In_BE.contains(CommonUtils.getExcelData(11, 124, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_28.4",
					"grandtotal is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario39_Reship_Delivered", "TC_28.4",
					"grandtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if (Split_Shipping_In_BE.contains("60.00")) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario39_Reship_Delivered", "TC_28.5",
					"shipping is displaying as per excel");
			System.out.println("Pass");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario39_Reship_Delivered", "TC_28.5",
					"shipping is not displaying as per excel");
			System.out.println("Fail");
		}

	}

}
