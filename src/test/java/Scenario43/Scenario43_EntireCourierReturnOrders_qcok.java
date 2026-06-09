package Scenario43;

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

public class Scenario43_EntireCourierReturnOrders_qcok extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public static Scenario_43_OrderPlacing Scenario_43_OrderPlacing;
	public Scenario_43_Shipped_CourierReturn Scenario_43_Shipped_CourierReturn;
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


	public static String omsurl = baseUrl+"/ViewOrders";
	public String returnurl = baseUrl+"/ViewReturnOrders";
	
	
	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_43_OrderPlacing = new Scenario_43_OrderPlacing();
		Scenario_43_Shipped_CourierReturn = new Scenario_43_Shipped_CourierReturn();
		Scenario_43_Shipped_CourierReturn.setUp();
		Scenario_43_Shipped_CourierReturn.Ordernumber_SystemVerified();
		Scenario_43_Shipped_CourierReturn.PendingOrders();
		Scenario_43_Shipped_CourierReturn.OrderScanforRTS();
		Scenario_43_Shipped_CourierReturn.Readytoscan();
		Scenario_43_Shipped_CourierReturn.Order_PRS_through_SIBM();
		Scenario_43_Shipped_CourierReturn.Order_ManifestFailure();
		Scenario_43_Shipped_CourierReturn.Order_ManifestGenerated();
		Scenario_43_Shipped_CourierReturn.Order_Shipped();
		Scenario_43_Shipped_CourierReturn.validatingAmount();
		Scenario_43_Shipped_CourierReturn.Order_Courierreturn();
		driver=Scenario_43_Shipped_CourierReturn.driver;
		//driver = getDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
		sheet1=Scenario_43_Shipped_CourierReturn.sheet1;

		// Login to Admin

	//	CommonUtils.AdminLogin(driver);
		Thread.sleep(4000);
		CommonUtils.Reports("Scenario_43//Scenario43_EntireCourierReturnOrders_qcok.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario43_EntireCourierReturnOrders_qcok";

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
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_43_OrderPlacing.Ordernumber);// enter Order number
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

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Scenario_43_OrderPlacing.Ordernumber);// enter Coments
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
	public void QCOk() throws Exception {
		//checking status is updated to qc ok form courier return generated status
		Actions a=new Actions(driver);
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_43_OrderPlacing.Ordernumber);// enter Order number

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
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Select statuschange4=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));//change to return QC OK 
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		statuschange4.selectByVisibleText(s.getCell(3,18).getContents()); Thread.sleep(4000);//select status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Scenario_43_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.id(s.getCell(2, 58).getContents())).click(); // click on Save
		WebElement checkbox5=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllApplyItems']"));
		a.click(checkbox5).build().perform();Thread.sleep(500);//click on plus icon	

		Thread.sleep(3000);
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
		if (OrderStatus.contains(QCok)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario43_EntireCourierReturnOrders_qcok", "TC_13", "Order Status chnaged to QC Ok");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario43_EntireCourierReturnOrders_qcok", "TC_13",
					"Order Status is not chnaged to QC Ok");

		}
		//driver.close();
	}
	
	
	


	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}







}