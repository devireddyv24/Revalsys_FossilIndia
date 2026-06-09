package Scenario44_DN3;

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

public class Scenario44_EntireCourierReturnOrders_qcno extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public static Scenario_44_OrderPlacing Scenario_44_OrderPlacing;
	public Scenario_44_Shipped_CourierReturn Scenario_44_Shipped_CourierReturn;
	public Sheet sheet;
	public Sheet sheet1;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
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
	public static String RETURNINITIATED ="RETURN INITIATED";
	public static String Approved = "Approved";
	String ReasonSelect = "D3-Product quality is not good";
	String ReturnReasonSelect = "E34-Wrong product delivery";
	private static final CharSequence Refundaproved = "Refund Approved";


	public static String omsurl = baseUrl+"/ViewOrders";
	public String returnurl = baseUrl+"/ViewReturnOrders";
	
	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_44_OrderPlacing = new Scenario_44_OrderPlacing();
		Scenario_44_Shipped_CourierReturn = new Scenario_44_Shipped_CourierReturn();
		Scenario_44_Shipped_CourierReturn.setUp();
		Scenario_44_Shipped_CourierReturn.Ordernumber_SystemVerified();
		Scenario_44_Shipped_CourierReturn.PendingOrders();
		Scenario_44_Shipped_CourierReturn.OrderScanforRTS();
		Scenario_44_Shipped_CourierReturn.Readytoscan();
		Scenario_44_Shipped_CourierReturn.Order_PRS_through_SIBM();
		Scenario_44_Shipped_CourierReturn.Order_ManifestFailure();
		Scenario_44_Shipped_CourierReturn.Order_ManifestGenerated();
		Scenario_44_Shipped_CourierReturn.Order_Shipped();
		Scenario_44_Shipped_CourierReturn.validatingAmount();
		Scenario_44_Shipped_CourierReturn.Order_Courierreturn();
		driver=Scenario_44_Shipped_CourierReturn.driver;
		//driver = getDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
		sheet1=Scenario_44_Shipped_CourierReturn.sheet1;
		
		// Login to Admin

	//	CommonUtils.AdminLogin(driver);
		Thread.sleep(4000);
		CommonUtils.Reports("Scenario_44//Scenario44_EntireCourierReturnOrders_qcnoDN3.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario44_EntireCourierReturnOrders_qcno_DN3";

	}



	// Module

	@Test(priority = 1)
	public void ReturnReceived() throws Exception {
		//checking status is updated to return received form return picked status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_44_OrderPlacing.Ordernumber);// enter Order number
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

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Scenario_44_OrderPlacing.Ordernumber);// enter Coments
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")).click(); // click on Save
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario42_EntireReturnOrders_partialqcok", "TC_16",
					"Order Status chnaged to Return Received");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario42_EntireReturnOrders_partialqcok", "TC_16",
					"Order Status is not chnaged to Return Received");

		}
	}

	@Test(priority =2)
	public void QCNo() throws Exception {
		//checking status is updated to qc no form courier return generated status
		Actions a=new Actions(driver);
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_44_OrderPlacing.Ordernumber);// enter Order number

		// click on Search
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // click on Search
		Thread.sleep(3000);

		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		// Scroll down

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails")).click();// click on plus
		Thread.sleep(2000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Select statuschange4=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));//change to return QC NO 
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		statuschange4.selectByVisibleText(s.getCell(3,20).getContents()); Thread.sleep(4000);//select status
		Thread.sleep(5000);

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlProductBrands']")), "value", "1");//select prodcut brand

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlReturnCategory']")), "value", "1"); //select return categorization

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQualityType']")), "value", "3"); //select quality


		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQCDoneby']")), "value", "1"); //select QC done by

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCameraStation']")), "value", "1"); //select camera station

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtQCNoFormComments']")).sendKeys(Scenario_44_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnQcNoSave']")).click(); // click on submit
		Thread.sleep(3000);

		
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ancShowStatusDetails")).click();// click on plus
		Thread.sleep(2000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Select statuschange5=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ddlStatus']")));//change to return QC NO 
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		statuschange5.selectByVisibleText(s.getCell(3,20).getContents()); Thread.sleep(4000);//select status
		Thread.sleep(5000);

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlProductBrands']")), "value", "1");//select prodcut brand

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlReturnCategory']")), "value", "1"); //select return categorization

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQualityType']")), "value", "3"); //select quality


		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQCDoneby']")), "value", "1"); //select QC done by

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCameraStation']")), "value", "1"); //select camera station

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtQCNoFormComments']")).sendKeys(Scenario_44_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnQcNoSave']")).click(); // click on submit
		Thread.sleep(3000);

		
		
		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.contains(QCno)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario44_EntireCourierReturnOrders_qcno", "TC_13", "Order Status chnaged to QC no");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario44_EntireCourierReturnOrders_qcno", "TC_13",
					"Order Status is not chnaged to QC no");

		}
	      Thread.sleep(8000);
		RefundPage refund=new RefundPage(driver);
		refund.processRefundApprove_Multiple(Scenario_44_OrderPlacing.Ordernumber,"TC0011106_Prepaid order");
		Ordernumber_Refundapprove();
			
	}
	
	public void Ordernumber_Refundapprove() throws Exception {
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
		ordernumberfield.sendKeys(Scenario_44_OrderPlacing.Ordernumber);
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
				if (OrderStatus.contains(Refundaproved)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_33_Delivered", "TC0011107",
							"order number found as Refundaproved");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		RefundPage.validateRefundAmounts(driver,Scenario_44_OrderPlacing.Ordernumber);
	}

	

	






	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}
	@AfterClass
	public void end() {
	//	System.out.println(" Senario 44 ended   ____******_____");
	//	driver.close();
	}







}