package Scenario52;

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

public class Scenario52_ReturnCancel_1sttime extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public static Scenario_52_OrderPlacing Scenario_52_OrderPlacing;
	public Scenario_52_Delivered Scenario_52_Delivered;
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
	public static String Cancelled = "Return Cancelled";
	String ReasonSelect = "D3-Product quality is not good";
	String ReturnReasonSelect = "E34-Wrong product delivery";
	public static String DELIVERED = "DELIVERED";


	public static String omsurl = baseUrl+"/ViewOrders";
	public String returnurl = baseUrl+"/ViewReturnOrders";

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_52_OrderPlacing = new Scenario_52_OrderPlacing();
		Scenario_52_Delivered = new Scenario_52_Delivered();
		Scenario_52_Delivered.setUp();
		Scenario_52_Delivered.Ordernumber_SystemVerified();
		Scenario_52_Delivered.PendingOrders();
		Scenario_52_Delivered.OrderScanforRTS();
		Scenario_52_Delivered.Readytoscan();
		Scenario_52_Delivered.Order_PRS_through_SIBM();
		Scenario_52_Delivered.Order_ManifestFailure();
		Scenario_52_Delivered.Order_ManifestGenerated();
		Scenario_52_Delivered.Order_Shipped();
		Scenario_52_Delivered.Order_Delivered();
		Scenario_52_Delivered.validatingAmount();
		driver = getDriver();
		driver.get(baseUrl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
		sheet1=Scenario_52_Delivered.sheet1;

		// Login to Admin

		CommonUtils.AdminLogin(driver);
		Thread.sleep(4000);
		CommonUtils.Reports("Scenario_52//Scenario52_ReturnCancel_1sttime.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario52_ReturnCancel_1sttime";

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
		ordernumberfield.sendKeys(Scenario_52_OrderPlacing.Ordernumber);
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
		WebElement reason2 = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetailsNotForReturn_ctl01_ddlReturnReasonPartial']/option[2]"));
		reason2.click();
		
		Thread.sleep(3000); 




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
			CommonUtils.captureScreenshot_pass(driver,"Scenario52_ReturnCancel_1sttime", "TC_12","order item found as RTO Inititated");
			System.out.println("order item found as RTO Inititated-Pass");
		}
		else
		{
			System.out.println("order item found as RTO Inititated-Fail");
		} 
	}




	// Check Statuses to Return Cancelled in Return Orders
	// Module

	@Test(priority =2)
	public void ReturnCancel() throws Exception {

		Thread.sleep(3000); 
		driver.navigate().to(returnurl);//View return Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("TestData.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_52_OrderPlacing.Ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit

		driver.findElement(By.xpath("(//*[text()='Cancel Return'])[1]")).click(); // click on Cancel Return
		Thread.sleep(10000);

		// Enter Comments
		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCancelReason']")), "visibleText", "Cancellation-Others");
		Thread.sleep(3000); 

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_ReturnCancelPopupYes'])[1]")).click();
		Thread.sleep(5000);// click on Yes

		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);

		if (OrderStatus.equalsIgnoreCase(Cancelled)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario52_ReturnCancel_1sttime", "TC_13",
					"Order Status chnaged to Return Cancelled");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario52_ReturnCancel_1sttime", "TC_13",
					"Order Status is not chnaged to Return Cancelled");

		}
	}

	@Test(priority = 3)
	public  void Ordernumber_delivered() throws Exception{
		//checking status is updated to delivered form return initiated status
		//CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")), "visibleText", "watchstationindia");
		Thread.sleep(4000);
		driver.navigate().refresh();
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("TestData.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario_52_OrderPlacing.Ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(10000);//click on search buttonThread.sleep(10000);
		for(int i=0;i<=7;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(30000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:"+OrderStatus);
				//Running loop until file order status changed to delivered
				if (OrderStatus.contains(DELIVERED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario52_ReturnCancel_1sttime", "TC_14","order number found as delivered");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close
		driver.close();
	}
	
	
	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}







}