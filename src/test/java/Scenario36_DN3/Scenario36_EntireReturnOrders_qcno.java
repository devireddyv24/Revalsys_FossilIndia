package Scenario36_DN3;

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

public class Scenario36_EntireReturnOrders_qcno extends  BaseSetup {
	private static final CharSequence Refundaproved = "REFUND APPROVED";
	public Thank_You_Page_Script_Elements Elements;
	public static Scenario_36_OrderPlacing Scenario_36_OrderPlacing;
	public Scenario_36_Delivered Scenario_36_Delivered;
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
		Scenario_36_OrderPlacing = new Scenario_36_OrderPlacing();
		Scenario_36_Delivered = new Scenario_36_Delivered();
		
		
		
		/*
		 * Scenario_36_Delivered.setUp();
		 * Scenario_36_Delivered.Ordernumber_SystemVerified();
		 * Scenario_36_Delivered.PendingOrders();
		 * Scenario_36_Delivered.OrderScanforRTS(); Scenario_36_Delivered.Readytoscan();
		 * Scenario_36_Delivered.Order_PRS_through_SIBM();
		 * Scenario_36_Delivered.Order_ManifestFailure();
		 * Scenario_36_Delivered.Order_ManifestGenerated();
		 * Scenario_36_Delivered.Order_Shipped();
		 * Scenario_36_Delivered.Order_Delivered();
		 * Scenario_36_Delivered.validatingAmount();
		 * driver=Scenario_36_Delivered.driver;
		 */
		 
		 
		Scenario_36_OrderPlacing.Ordernumber="FI1492442970";
		driver = getDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1=Scenario_36_Delivered.sheet1;
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
	//	Scenario_36_OrderPlacing.Ordernumber=CommonUtils.getExcelData(2,113, sheet1);
		// Login to Admin

		CommonUtils.AdminLogin(driver);
		Thread.sleep(4000);
		CommonUtils.Reports("Scenario_36//Scenario36_EntireReturnOrders_qcno_DN3.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_36//Scenario36_EntireReturnOrders_qcno_DN3";

	}

	@Test(priority = 1)
	public void Returnproduct() throws Exception {
		Thread.sleep(3000); 
		driver.navigate().to(omsurl);//View oms Orders page
		Thread.sleep(3000); 
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("TestData.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_36_OrderPlacing.Ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); //click on search buttonThread.sleep(10000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);

		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		String AddProduct=s.getCell(2,56).getContents();waitexplicit(AddProduct);Thread.sleep(500); //wait untill close appears
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); 
		Actions a=new Actions(driver);
		Actions a2=new Actions(driver);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='AWB Number'])")), driver);
		Thread.sleep(3000);


		Thread.sleep(1000);// click on  Return Entire Order 
		driver.findElement(By.xpath("(//*[text()='Return Entire Order'])[1]")).click();
		Thread.sleep(3000);
		// Selct Return Reason
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//popup selection
		WebElement reason1 = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl00_ddlReturnReasonPartial']/option[2]"));
		reason1.click(); 

		// Selct Return Reason
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//popup selection
		WebElement reason2 = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl01_ddlReturnReasonPartial']/option[2]"));
		reason2.click();



		// Selct Return Reason
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//popup selection
		WebElement reason3 = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl02_ddlReturnReasonPartial']/option[2]"));
		reason3.click(); 

		// Selct Return Reason
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//popup selection
		WebElement reason4 = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl03_ddlReturnReasonPartial']/option[2]"));
		reason4.click(); 



		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lbtnItemReturnProcessTypeCustomer1'])")).click();
		Thread.sleep(3000);// click on wsi
		//driver.findElement(By.xpath("(//*[text()='Yes'])[2]")).click();
		Thread.sleep(5000);// click on Yes
		// Get Status Name
		String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
		System.out.println(OrderStatus);
		if(OrderStatus.contains(RETURNINITIATED)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario36_EntireReturnOrders_qcno", "TC_12","order item found as RTO Inititated");
			System.out.println("order item found as RTO Inititated-Pass");
		}
		else
		{
			System.out.println("order item found as RTO Inititated-Fail");
		} 
	}




	// Check Statuses From Return Approved to Return Accepted in Return Orders
	// Module

	@Test(priority =2)
	public void ReturnApproved() throws Exception {

		Thread.sleep(3000); 
		driver.navigate().to(returnurl);//View return Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("TestData.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_36_OrderPlacing.Ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit

		driver.findElement(By.xpath("(//*[text()='Return Approved'])[1]")).click(); // click on Return Approved
		Thread.sleep(10000);

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtApprovedComments")).sendKeys(Scenario_36_OrderPlacing.Ordernumber);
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario36_EntireReturnOrders_qcno", "TC_13",
					"Order Status chnaged to Return Approved");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario36_EntireReturnOrders_qcno", "TC_13",
					"Order Status is not chnaged to Return Approved");

		}
	}

	@Test(priority = 3)
	public void ReturnAWBAssigned() throws Exception {
		//checking status is updated to return awb assigned form return approved status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Order number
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
		

		Select Status = new Select(driver.findElement(By.id(s.getCell(2, 44).getContents())));// Reason DRPDwn
		Status.selectByVisibleText(ReturnAWB);// Select Status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(5000);
		driver.findElement(By.xpath(s.getCell(2, 64).getContents())).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter AWb Number
		
		Thread.sleep(5000);
		WebElement courier=driver.findElement(By.xpath("//select[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlCourier']"));
		Select cor=new Select(courier);
		cor.selectByIndex(1);
		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Comments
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario36_EntireReturnOrders_qcno", "TC_14",
					"Order Status chnaged to Return AWB Assigned");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario36_EntireReturnOrders_qcno", "TC_14",
					"Order Status is not changed to Return AWB Assigned");

		}
	}

	@Test(priority = 4 )
	public void ReturnPicked() throws Exception {
		//checking status is updated to return picked form return awb assigned status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Order number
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

		Select Status = new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));// Reason DRPDwn
		Thread.sleep(5000);
		Status.selectByVisibleText(ReturnPicked);// Select Status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Coments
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
		System.out.println("ReturnPicked"+OrderStatus);
		System.out.println(ReturnPicked+"ReturnPicked");
		if (OrderStatus.equalsIgnoreCase(ReturnPicked)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario36_EntireReturnOrders_qcno", "TC_15",
					"Order Status chnaged to Return Picked");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario36_EntireReturnOrders_qcno", "TC_15",
					"Order Status is not chnaged to Return Picked");

		}
	}

	@Test(priority = 5)
	public void ReturnReceived() throws Exception {
		//checking status is updated to return received form return picked status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Order number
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

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Coments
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario36_EntireReturnOrders_qcno", "TC_16",
					"Order Status chnaged to Return Received");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario36_EntireReturnOrders_qcno", "TC_16",
					"Order Status is not chnaged to Return Received");

		}
	}

	@Test(priority =6)
	public void QCnO() throws Exception {
		//checking status is updated to qc no form return received status for 2nd item
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Order number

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
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtQCNoFormComments']")).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Comments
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
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtQCNoFormComments']")).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnQcNoSave']")).click(); // click on submit
		Thread.sleep(3000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl02_ancShowStatusDetails")).click();// click on plus
		Thread.sleep(2000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Select statuschange6=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl02_ddlStatus']")));//change to return QC NO 
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		statuschange6.selectByVisibleText(s.getCell(3,20).getContents()); Thread.sleep(4000);//select status
		Thread.sleep(5000);

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlProductBrands']")), "value", "1");//select prodcut brand

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlReturnCategory']")), "value", "1"); //select return categorization

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQualityType']")), "value", "3"); //select quality


		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQCDoneby']")), "value", "1"); //select QC done by

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCameraStation']")), "value", "1"); //select camera station

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtQCNoFormComments']")).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnQcNoSave']")).click(); // click on submit
		Thread.sleep(3000);

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl03_ancShowStatusDetails")).click();// click on plus
		Thread.sleep(2000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Select statuschange7=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl03_ddlStatus']")));//change to return QC NO 
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		statuschange7.selectByVisibleText(s.getCell(3,20).getContents()); Thread.sleep(4000);//select status
		Thread.sleep(5000);

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlProductBrands']")), "value", "1");//select prodcut brand

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlReturnCategory']")), "value", "1"); //select return categorization

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQualityType']")), "value", "3"); //select quality


		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlQCDoneby']")), "value", "1"); //select QC done by

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCameraStation']")), "value", "1"); //select camera station

		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtQCNoFormComments']")).sendKeys(Scenario_36_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnQcNoSave']")).click(); // click on submit



		Thread.sleep(5000);
		// Get Status Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		fi = new File("TestData.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(QCno)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario36_EntireReturnOrders_qcno", "TC_17", "Order Status chnaged to QC nO");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario36_EntireReturnOrders_qcno", "TC_17",
					"Order Status is not chnaged to QC NO");

		}
		
		RefundPage refund=new RefundPage(driver);
		refund.processRefundApprove_Multiple(Scenario_36_OrderPlacing.Ordernumber,"TC0011106_Prepaid order");
		Ordernumber_Refundapprove();
		
		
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
		ordernumberfield.sendKeys(Scenario_36_OrderPlacing.Ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver, "Scenario_33_Delivered", "TC0011105",
							"order number found as Refundaproved");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		//RefundPage.validateRefundAmounts(driver,Scenario_36_OrderPlacing.Ordernumber);
	}
	
	@Test(priority =8)
	
	public void Refund() throws BiffException, InterruptedException, IOException {
		RefundPage.validateRefundAmounts(driver,Scenario_36_OrderPlacing.Ordernumber);
		
	}



	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}







}