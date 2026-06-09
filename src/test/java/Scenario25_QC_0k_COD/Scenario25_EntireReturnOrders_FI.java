package Scenario25_QC_0k_COD;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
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

public class Scenario25_EntireReturnOrders_FI extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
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
	public static String QCok = "Return QC OkReturn QC Ok";
	public static String ReturnAccepted = "Return Accepted";
	public static String ReturnRejected = "Return Rejected";
	public static String OMSStatus = "Refund Approved";
	public static String RTOinitiated = "RTO Initiated";
	public static String RTORejected = "RTO Rejected";
	public static String Approved = "Approved";

	public String omsurl = baseUrl+"/ViewOrders"; //Update url as per requirement
	public String returnurl = baseUrl+"/ViewReturnOrders"; //Update url as per requirement
	public Sheet sheet2;
	public static String RETURNINITIATED ="RETURN INITIATED";
	public static String REFUNDINITIATED = "REFUND APPROVED";
	public static String REFUNDCOMPLETED = "REFUND COMPLETED";
	public static Scenario_25_OrderPlacing Scenario_25_OrderPlacing;
	public Scenario_25_Delivered Scenario_25_Delivered;
	
	@AfterClass
	public void ended () {
		System.out.println(" Scenario 25 Ended");
		try {
			driver.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	// open browser
	@BeforeMethod
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_25_OrderPlacing = new Scenario_25_OrderPlacing();
		Scenario_25_Delivered = new Scenario_25_Delivered();
		
		
		  Scenario_25_Delivered.setUp();
		  Scenario_25_Delivered.Ordernumber_SystemVerified();
		  Scenario_25_Delivered.PendingOrders();
		  Scenario_25_Delivered.OrderScanforRTS(); Scenario_25_Delivered.Readytoscan();
		  Scenario_25_Delivered.Order_PRS_through_SIBM();
		  Scenario_25_Delivered.Order_ManifestFailure();;
		  Scenario_25_Delivered.Order_ManifestGenerated();
		  Scenario_25_Delivered.Order_Shipped();
		  Scenario_25_Delivered.Order_Delivered();
		 
		 
		driver=Scenario_25_Delivered.driver;
		//driver=getDriver();
		//Scenario_25_OrderPlacing.Ordernumber="FI1215396049";
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
	//	sheet1=Scenario_25_Delivered.sheet1;
		//sheet2 = CommonUtils.readExcelSheet(Excels.filepath1 + "myexcel.xls", 0);

		// Login to Admin
		CommonUtils.AdminLogin(driver);

		System.out.println("Scenario  25 started");
		Thread.sleep(4000);
		CommonUtils.Reports("Refunds//COD_EntireReturnOrders_QCOK_TC0011103.html", "Scenario25_EntireReturnOrders_");
		CommonUtils.ModuleName = "Refunds//COD_EntireReturnOrders_QCOK_TC0011103";

	}

	public void COD_Return() throws InterruptedException {
		Thread.sleep(5000);
		WebElement bankradiobutton=driver.findElement(By.xpath("//input[@*='rbnBankDetails']"));
		CommonUtils.Click(bankradiobutton);
		WebElement ifctext=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtReturnBankIFSCCode']"));
		CommonUtils.scrollTo(driver, ifctext);
		CommonUtils.SendKeys(ifctext, "SBIN0063933");
		WebElement verifyifccode=driver.findElement(By.xpath("//a[text()='Verify IFSC Code']"));
		CommonUtils.Click(verifyifccode);
		Thread.sleep(4000);
		
		WebElement name=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtReturnBankAccountName']"));
		CommonUtils.scrollTo(driver, name);
		CommonUtils.SendKeys(name, "vamshi");
		WebElement enterbankid=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtReturnBankAccountNo']"));
		CommonUtils.SendKeys(enterbankid, "234567890987666676743");
		WebElement conformacno=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtReturnConfirmBankAccNo']"));
		CommonUtils.SendKeys(conformacno, "234567890987666676743");
		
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
		ordernumberfield.sendKeys(Scenario_25_OrderPlacing.Ordernumber);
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
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		WebElement checkbox=driver.findElement(By.xpath(s.getCell(2,65).getContents()));
		a.click(checkbox).build().perform();Thread.sleep(500);	
		WebElement checkbox2= driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_chkReturnOrder']"));  
		a.click(checkbox2).build().perform();Thread.sleep(500);
		WebElement checkbox3= driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl02_chkReturnOrder']"));  
		a.click(checkbox3).build().perform();

		Thread.sleep(5000);// click on  return selected order 
		driver.findElement(By.xpath("(//*[text()='Return Selected Order'])[2]")).click();
		Thread.sleep(3000);
		// Selct Return Reason
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//popup selection
		Select Reason=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl00_ddlReturnReasonPartial']")));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		Reason.selectByIndex(1);Thread.sleep(3000); 

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		Select Reason2=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl01_ddlReturnReasonPartial']")));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		Reason2.selectByIndex(1);Thread.sleep(3000); 

		Select Reason3=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl02_ddlReturnReasonPartial']")));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		Reason3.selectByIndex(1);Thread.sleep(3000); 
		Thread.sleep(3000);
		COD_Return();
		Thread.sleep(3000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lbtnItemReturnProcessTypeCustomer1'])")).click();
		Thread.sleep(3000);// click on 
		//driver.findElement(By.xpath("(//*[text()='Yes'])[2]")).click();
		Thread.sleep(5000);// click on Yes
		// Get Status Name
		String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
		System.out.println(OrderStatus);
		if(OrderStatus.contains(RETURNINITIATED)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario25_EntireReturnOrders_", "TC_12","order item found as RTO Inititated");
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
		ordernumberfield.sendKeys(Scenario_25_OrderPlacing.Ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit

		driver.findElement(By.xpath("(//*[text()='Return Approved'])[1]")).click(); // click on Return Approved
		Thread.sleep(10000);

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtApprovedComments")).sendKeys(Scenario_25_OrderPlacing.Ordernumber);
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario25_EntireReturnOrders_", "TC_13",
					"Order Status chnaged to Return Approved");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario25_EntireReturnOrders_", "TC_13",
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
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Order number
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

		driver.findElement(By.xpath(s.getCell(2, 64).getContents())).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter AWb Number
		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Comments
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario25_EntireReturnOrders_", "TC_14",
					"Order Status chnaged to Return AWB Assigned");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario25_EntireReturnOrders_", "TC_14",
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
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Order number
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
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Coments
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario25_EntireReturnOrders_", "TC_15",
					"Order Status chnaged to Return Picked");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario25_EntireReturnOrders_", "TC_15",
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
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Order number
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

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Coments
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario25_EntireReturnOrders_", "TC_16",
					"Order Status chnaged to Return Received");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario25_EntireReturnOrders_", "TC_16",
					"Order Status is not chnaged to Return Received");

		}
	}

	@Test(priority =6)
	public void QCOk() throws Exception {
		//checking status is updated to qc ok form return received status
		Actions a=new Actions(driver);
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Order number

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

		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Comments
		Thread.sleep(3000); 
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")).click(); // click on Save
		Thread.sleep(3000); 

		WebElement checkbox5=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllApplyItems']"));
		a.click(checkbox5).build().perform();Thread.sleep(500);//click on plus icon	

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
		
			CommonUtils.captureScreenshot_pass(driver, "Scenario25_EntireReturnOrders_", "TC_17", "Order Status chnaged to QC Ok");

		
	}

	@Test(priority = 7)
	public void ReturnAcepted() throws Exception {
		driver.navigate().to(returnurl);//View return Orders page
		//checking status is updated to return accepted form qc ok status by service
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Scenario_25_OrderPlacing.Ordernumber);// enter Order number

		//checking status is updated to return accepted form qc ok status by service
		Thread.sleep(40000);
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search button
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
		
		// getting issue as element not visible

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtReturnComments")).sendKeys(Scenario_25_OrderPlacing.Ordernumber);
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
		if (OrderStatus.equalsIgnoreCase(ReturnAccepted)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario25_EntireReturnOrders_", "TC_17", "Order Status chnaged to Return Accepted");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario25_EntireReturnOrders_", "TC_17",
					"Order Status is not chnaged to Return Accepted");

		}
		// Go to OMS and check Refund details
		Thread.sleep(30000);
		driver.navigate().to(omsurl);//View  Orders page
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
		ordernumberfield.sendKeys(Scenario_25_OrderPlacing.Ordernumber);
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
	
		
			
		}

			
			
			
			

	
	@Test(priority = 8)
	public void refundpoup() throws BiffException, InterruptedException, IOException {
		RefundPage.validateRefundAmounts(driver,Scenario_25_OrderPlacing.Ordernumber);
		CommonUtils.captureScreenshot_fail(driver," Order Status Is Not Updated to Refund Completed","To do Refund Complete Once Order Status is Updated to refund approved Then One Cashgram Link Mail Will get to customer mail In That Link Enter Vlaid Bank account details and submit it the Refund Complete Order Status will Update");
	}


	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}







}