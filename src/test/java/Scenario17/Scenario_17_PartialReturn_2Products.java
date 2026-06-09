package Scenario17;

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
import Scenario16.Scenario16_OrderPlace;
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

public class Scenario_17_PartialReturn_2Products extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String Ordernumber;
	public String RefundAmount;
	public String RefundAmount2;
	public String Returnorderno1;
	public String Returnorderno2;
	public JavascriptExecutor JS;
	public static String Multiplestatus = "Multiple Statuses";
	public static String ReturnAWB = "Return AWB Assigned";
	public static String ReturnPicked = "Return Picked";
	public static String ReturnReceived = "Return Received";
	public static String QCok = "Return QC OkReturn QC Ok";
	public static String ReturnAccepted = "Return Accepted";
	public static String OMSStatus = "Refund Initiated";
	public static String RTOinitiated = "RTO Initiated";
	public static String Approved = "Approved";
	String ReasonSelect = "D3-Product quality is not good";
	String ReturnReasonSelect = "E34-Wrong product delivery";
	public String omsurl = baseUrl+"/ViewOrders"; //Update url as per requirement
	public String returnurl = baseUrl+"/ViewReturnOrders"; //Update url as per requirement
	public static String  SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String  RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	public Scenario17_OrderPlace Scenario17_OrderPlace;
	public static String CANCELLED = "CANCELLED";
	public static String RETURNINITIATED ="RETURN INITIATED";
	public static String REFUNDINITIATED = "REFUND INITIATED";
	public static String REFUNDCOMPLETED = "REFUND COMPLETED";
	
	@AfterClass
	public void end() {
		System.out.println(" Scenario 17 ended ");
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
		    ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
		    Thread.sleep(5000); // Wait for the search results
		    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
		    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
		}

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario17_OrderPlace= new Scenario17_OrderPlace();
		Scenario17_OrderPlace.setUp();
		Scenario17_OrderPlace.orderpalcingUI();
		driver = getDriver();
		driver.navigate().to(omsurl);
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page testdata_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "WSI - Regression Scenarios.xls", 0);
		sheet1=Scenario17_OrderPlace.sheet1;
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath1 + "myexcel.xls", 0);

	

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// CommonUtils.Authonitication_Login();
		CommonUtils.Thread_Sleep(6);
		CommonUtils.AdminLogin(driver);
		System.out.println("Scenario  17 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_17_PartialReturn_2Products.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_17_PartialReturn_2Products";


	}

	@Test(priority = 1)
	public  void Ordernumber_SystemVerified() throws Exception{
		//checking status is updated to system verified form verified status
		//CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")), "visibleText", "watchstationindia");
		Thread.sleep(4000);
		driver.navigate().refresh();
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		for(int i=0;i<=7;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click();
				Thread.sleep(30000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:"+OrderStatus);
				//Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_4","order number found as system verified");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close
	}

	@Test(priority = 2)	
	public void PendingOrders() throws Exception {
		//checking status is updated to rts pick form system verified status
		//pending orders
		Thread.sleep(5000);
		Elements.Mainmenu.click();
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "//ViewPendingOrders");
		//click on site activity
	//	driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();Thread.sleep(2000);
		//click pending orders
		//driver.findElement(By.xpath("//*[text()='Pending Orders']")).click();Thread.sleep(5000);
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")).sendKeys(Scenario17_OrderPlace.Ordernumber);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_cbPendingOrder']")).click();Thread.sleep(1000);
		//click on submit
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")).click();Thread.sleep(5000);

		//
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to rts pick
				if (OrderStatus.contains(RTSPICK)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_06","order number found as rts pick");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}


	@Test(priority = 3)
	public void OrderScanforRTS() throws Exception {
		//checking status is updated to rts invoice form rts pick status
		//order scan rts invoice
		//driver.findElement(By.xpath("//*[text()='Go To Main Menu']")).click();Thread.sleep(2000);
		Thread.sleep(5000);
		Elements.Mainmenu.click();
		//click on site activity
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "/OrderScanForRTS");
		//driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();Thread.sleep(2000);
		//click on order scan  rts invoice module
	//	driver.findElement(By.xpath("(//*[text()='Order Scan for RTS-Invoice'])[1]")).click();Thread.sleep(5000);
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		//enter order number
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']")).sendKeys(Scenario17_OrderPlace.Ordernumber+Keys.ENTER);
		scrolldown(600);
		Thread.sleep(9000);
		driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input")).click();Thread.sleep(2000);
		//click on submit
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")), driver);
		Thread.sleep(9000);
		int count = Elements.Cols_Count.size();
		for (int i = 3; i <= count+2-1; i++) {

			driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr["+i+"]/td[7]/span/span/input")).click();Thread.sleep(2000);
		}

		CommonUtils.scroll_up(driver);
		//click on submit
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")).click();Thread.sleep(4000);


		String SuccessMessage=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		if(SuccessMessage.contains(CommonUtils.getExcelData(0, 1, s))) {
			System.out.println("Success in OrderScan for RTS Invoice-Pass");
		}
		else
		{
			System.out.println("Success in OrderScan for RTS Invoice-Fail");
		}
		//click on download orders
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnExtract")).click();//validate downloaded pdf
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to rts invoice
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_07.2","order number found as rts invoice");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}

	@Test(priority = 4)
	public void Readytoscan() throws Exception {
		//checking status is updated to rts  form rts invoice status
		Thread.sleep(4000);
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		for(int i=0;i<=10;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(50000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to rts
				if (OrderStatus.contains(READYTOSCAN)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_08","order number found as ready to scan");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}

	@Test(priority = 5)
	public void Order_PRS_through_SIBM() throws Exception{
		//checking status is updated to scan before manifest form rts status
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		String Couriername =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblCourierName'])")).getText();
		System.out.println(Couriername);
		String AWBnumber =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber'])")).getText();
		System.out.println(AWBnumber);
		fi=new File("url.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet(0);
		driver.navigate().to(baseUrl+"/AddRTSScanUpload");

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		String SingleAWBnumber=s.getCell(2,1).getContents();Thread.sleep(500); //wait until SingleAWBnumber	
		driver.findElement(By.xpath(SingleAWBnumber)).click(); //click on AWB Number
		Thread.sleep(1000);
		Select partner=new Select(driver.findElement(By.xpath(s.getCell(2,2).getContents())));
		partner.selectByValue("1");
		driver.findElement(By.xpath(s.getCell(2,3).getContents())).sendKeys(AWBnumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		CommonUtils.selectdropdown(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlCourier")), "visibleText", Couriername);

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); //click on Save
		String Success=s.getCell(2,5).getContents();Thread.sleep(500); //wait untill Success	
		fi=new File("url.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet(0);
		driver.navigate().to(omsurl);//View Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to scan before manifest
				if (OrderStatus.contains(PACKEDANDREADYTOSHIP)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_09","order number found as scan before manifest");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close
	}

	@Test(priority = 6)
	public  void Order_ManifestGenerated() throws Exception{
		String currentStatus = getCurrentOrderStatus();
	    if (currentStatus.equals(SHIPPED) || currentStatus.equals(DELIVERED)) {
	        System.out.println("Order status is already " + currentStatus + ". Skipping Manifest Generated check.");
	        return; // Skip this method
	    }
 
		//checking status is updated  manifest generated form scan before manifest status
		fi=new File("url.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet(0);
		driver.navigate().to(baseUrl+"/TriggerManifest");//Trigger Manifest
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		String TriggerManifestbutton=s.getCell(2,6).getContents();Thread.sleep(500); //wait untill TriggerManifestbutton	
		WebElement OrderNumber = driver.findElement(By.name(s.getCell(2,7).getContents()));
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		OrderNumber.sendKeys(Scenario17_OrderPlace.Ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		driver.findElement(By.id(s.getCell(2,8).getContents())).click(); //click on Search button
		Thread.sleep(2000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		driver.findElement(By.id(s.getCell(2,9).getContents())).click();//Click on Checkbox
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		driver.findElement(By.xpath(s.getCell(2,6).getContents())).click();//Click on Trigger Manifest button
		String Success=s.getCell(2,10).getContents();Thread.sleep(500); //wait untill Success	
		driver.navigate().to(omsurl);//View Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		for(int i=0;i<=8;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(50000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to trigger manifest
				if (OrderStatus.contains(MANIFESTGENERATED)){
					CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_09","order number found as trigger manifest");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}

	@Test(priority = 7)
	public  void Order_Shipped() throws Exception{
		String currentStatus = getCurrentOrderStatus();
	    if (currentStatus.equals(DELIVERED)) {
	        System.out.println("Order status is already " + currentStatus + ". Skipping Shipped check.");
	        return; // Skip this method
	    }
		//checking status is updated to shipped form manifest generated status
		Thread.sleep(4000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears		 
		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); //scroll
		Actions a=new Actions(driver);
		Thread.sleep(10000);
		driver.navigate().refresh();
		WebElement checkbox=driver.findElement(By.id(s.getCell(2,43).getContents()));
		a.click(checkbox).build().perform();Thread.sleep(500);//click on plus icon	
		Select statuschange=new Select(driver.findElement(By.id(s.getCell(2,44).getContents())));//change to shipped

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3,4).getContents()); Thread.sleep(4000);//select status

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement comment=driver.findElement(By.id(s.getCell(2,45).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3,4).getContents());
		//click on save
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus")).click();//click on ok
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes
		try {
			String statusc=s.getCell(2,76).getContents();Thread.sleep(500); //wait untill close appears
			//Thread.sleep(500);
			driver.findElement(By.xpath(s.getCell(2,76).getContents())).click(); 
			//Thread.sleep(500);
			driver.navigate().to(omsurl);//View Orders page
		}catch (Exception e) {
			//Thread.sleep(500);
			driver.navigate().to(omsurl);//View Orders page
		}
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to shipped
				if (OrderStatus.contains(SHIPPED)){
					CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_10","order number found as shipped");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}

	@Test(priority = 8)
	public  void Order_Delivered() throws Exception{
		//checking status is updated to delivered form shipped status
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears		 
		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); //scroll
		Actions a=new Actions(driver);
		WebElement checkbox=driver.findElement(By.id(s.getCell(2,43).getContents()));
		a.click(checkbox).build().perform();Thread.sleep(500);//click on plus icon	
		Select statuschange=new Select(driver.findElement(By.id(s.getCell(2,44).getContents())));//change to delivered

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3,5).getContents()); Thread.sleep(4000);//select status
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement deliverydate = driver.findElement(By.id(s.getCell(2,84).getContents()));
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		deliverydate.sendKeys(CommonUtils.PresentDate());
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement comment=driver.findElement(By.id(s.getCell(2,45).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3,5).getContents());
		//click on save
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus")).click();//click on ok
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes
		try {
			String statusc=s.getCell(2,76).getContents();Thread.sleep(500); //wait untill close appears
			Thread.sleep(500);
			driver.findElement(By.xpath(s.getCell(2,76).getContents())).click();
			Thread.sleep(500);
			driver.navigate().to(omsurl);//View Orders page
		}catch (Exception e) {
			Thread.sleep(500);
			driver.navigate().to(omsurl);//View Orders page
		}
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to rts
				if (OrderStatus.contains(DELIVERED)){
					CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_11","order number found as delivered");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}

	@Test(priority = 9)
	public void Returnproduct() throws Exception {
	
		

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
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
		WebElement checkbox= driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_chkReturnOrder']"));  
		a.click(checkbox).build().perform();Thread.sleep(500);	



		Thread.sleep(1000);// click on  return selected order 
		driver.findElement(By.xpath("(//*[text()='Return Selected Order'])[2]")).click();
		Thread.sleep(3000);
		// Selct Return Reason
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//popup selection
		Select Reason=new Select(driver.findElement(By.xpath(s.getCell(2,67).getContents())));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		Reason.selectByIndex(1);Thread.sleep(3000); 

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lbtnItemReturnProcessTypeCustomer1'])")).click();
		Thread.sleep(3000);// click on wsi
		//driver.findElement(By.xpath("(//*[text()='Yes'])[2]")).click();
		Thread.sleep(5000);// click on Yes
		try {
			String statusc=s.getCell(2,76).getContents();Thread.sleep(500); //wait untill close appears
			Thread.sleep(500);
			driver.findElement(By.xpath(s.getCell(2,76).getContents())).click();
			Thread.sleep(500);
			driver.navigate().to(omsurl);//View Orders page
		}catch (Exception e) {
			Thread.sleep(500);
			driver.navigate().to(omsurl);//View Orders page
		}
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		Thread.sleep(500);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement Scroll2=driver.findElement(By.xpath("(//*[text()='Return Order Details'])"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll2);Thread.sleep(1500); 
		Thread.sleep(3000);
		 Returnorderno1 =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvReturnOrders_ctl02_lnkbtnTitle'])")).getText();
		System.out.println(Returnorderno1);
		
		
	
		Thread.sleep(3000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);

		WebElement checkbox2= driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_chkReturnOrder']"));  
		a2.click(checkbox2).build().perform();Thread.sleep(500);	

		Thread.sleep(1000);// click on  return selected order 
		driver.findElement(By.xpath("(//*[text()='Return Selected Order'])[2]")).click();
		Thread.sleep(3000);
		// Selct Return Reason
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//popup selection
		Select Reason2=new Select(driver.findElement(By.xpath(s.getCell(2,67).getContents())));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		Reason2.selectByIndex(1);Thread.sleep(3000); 

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lbtnItemReturnProcessTypeCustomer1'])")).click();
		Thread.sleep(3000);// click on wsi
		//driver.findElement(By.xpath("(//*[text()='Yes'])[2]")).click();
		Thread.sleep(50000);// click on Yes
		
		try {
			String statusc=s.getCell(2,76).getContents();Thread.sleep(500); //wait untill close appears
			Thread.sleep(500);
			driver.findElement(By.xpath(s.getCell(2,76).getContents())).click();
			Thread.sleep(500);
			driver.navigate().to(omsurl);//View Orders page
		}catch (Exception e) {
			Thread.sleep(500);
			driver.navigate().to(omsurl);//View Orders page
		}
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield2=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield2.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield2.clear();
		ordernumberfield2.sendKeys(Scenario17_OrderPlace.Ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		Thread.sleep(500);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		Thread.sleep(3000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='Return Order Details'])")), driver);
		Thread.sleep(3000);
		 Returnorderno2 =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvReturnOrders_ctl03_lnkbtnTitle'])")).getText();
		System.out.println(Returnorderno2);
	

		Thread.sleep(3000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		// Get Status Name
		String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
		System.out.println(OrderStatus);
		if(OrderStatus.contains(RETURNINITIATED)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario_17_PartialReturn_2Products", "TC_12","order item found as RTO Inititated");
			System.out.println("order item found as RTO Inititated-Pass");
		}
		else
		{
			System.out.println("order item found as RTO Inititated-Fail");
		} 
	}
	
	// Check Statuses From Return Approved to Return Accepted in Return Orders
	// Module

	@Test(priority =10)
	public void ReturnApproved() throws Exception {
		
		Thread.sleep(3000); 
		driver.navigate().to(returnurl);//View return Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Returnorderno1);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit

		driver.findElement(By.xpath("(//*[text()='Return Approved'])[1]")).click(); // click on Return Approved
		Thread.sleep(10000);

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtApprovedComments")).sendKeys(Returnorderno1);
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario_17_PartialReturn_2Products", "TC_13",
					"Order Status chnaged to Return Approved");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_17_PartialReturn_2Products", "TC_13",
					"Order Status is not chnaged to Return Approved");

		}
	}

	@Test(priority =11)
	public void ReturnApproved2() throws Exception {

		Thread.sleep(3000); 
		driver.navigate().to(returnurl);//View return Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Returnorderno2);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit

		driver.findElement(By.xpath("(//*[text()='Return Approved'])[1]")).click(); // click on Return Approved
		Thread.sleep(10000);

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtApprovedComments")).sendKeys(Returnorderno2);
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_13.2",
					"Order Status chnaged to Return Approved");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_13.2",
					"Order Status is not chnaged to Return Approved");

		}
	}


	@Test(priority = 12)
	public void ReturnAWBAssigned() throws Exception {
		//checking status is updated to return awb assigned form return approved status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno1);// enter Order number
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

		driver.findElement(By.xpath(s.getCell(2, 64).getContents())).sendKeys(Scenario17_OrderPlace.Ordernumber);// enter AWb Number
		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Returnorderno1);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.id(s.getCell(2, 58).getContents())).click(); // click on Save
		Thread.sleep(3000); 
		//driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes

		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);
		if (OrderStatus.equalsIgnoreCase(ReturnAWB)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_14",
					"Order Status chnaged to Return AWB Assigned");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_14",
					"Order Status is not changed to Return AWB Assigned");

		}
	}


	@Test(priority = 13)
	public void ReturnAWBAssigned2() throws Exception {
		//checking status is updated to return awb assigned form return approved status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno2);// enter Order number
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

		driver.findElement(By.xpath(s.getCell(2, 64).getContents())).sendKeys(Returnorderno2);// enter AWb Number
		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Returnorderno2);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.id(s.getCell(2, 58).getContents())).click(); // click on Save
		Thread.sleep(3000); 
		//driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes

		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus);
		if (OrderStatus.equalsIgnoreCase(ReturnAWB)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_14.2",
					"Order Status chnaged to Return AWB Assigned");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_14.2",
					"Order Status is not changed to Return AWB Assigned");

		}
	}


	@Test(priority = 14)
	public void ReturnPicked() throws Exception {
		//checking status is updated to return picked form return awb assigned status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno1);// enter Order number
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
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Returnorderno1);// enter Coments
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")).click(); // click on Save
		Thread.sleep(10000);
		Thread.sleep(3000); 
		//driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes


		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println("ReturnPicked"+OrderStatus);
		System.out.println(ReturnPicked+"ReturnPicked");
		if (OrderStatus.equalsIgnoreCase(ReturnPicked)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_15",
					"Order Status chnaged to Return Picked");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_15",
					"Order Status is not chnaged to Return Picked");

		}
	}

	@Test(priority = 15)
	public void ReturnPicked2() throws Exception {
		//checking status is updated to return picked form return awb assigned status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno2);// enter Order number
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
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Returnorderno2);// enter Coments
		Thread.sleep(3000); 
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")).click(); // click on Save
		Thread.sleep(10000);
		Thread.sleep(3000); 
		//driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes


		// Get Sttaus Name
		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println("ReturnPicked"+OrderStatus);
		System.out.println(ReturnPicked+"ReturnPicked");
		if (OrderStatus.equalsIgnoreCase(ReturnPicked)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_15.2",
					"Order Status chnaged to Return Picked");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_15.2",
					"Order Status is not chnaged to Return Picked");

		}
	}


	@Test(priority = 16)
	public void ReturnReceived() throws Exception {
		//checking status is updated to return received form return picked status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno1);// enter Order number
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

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Returnorderno1);// enter Coments
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")).click(); // click on Save
		Thread.sleep(10000);
		Thread.sleep(3000); 
		//driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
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
		if (OrderStatus.equalsIgnoreCase(ReturnReceived)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_16",
					"Order Status chnaged to Return Received");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_16",
					"Order Status is not chnaged to Return Received");

		}
	}

	@Test(priority = 17)
	public void ReturnReceived2() throws Exception {
		//checking status is updated to return received form return picked status
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno2);// enter Order number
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

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")).sendKeys(Returnorderno2);// enter Coments
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")).click(); // click on Save
		Thread.sleep(10000);
		Thread.sleep(3000); 
		//driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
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
		if (OrderStatus.equalsIgnoreCase(ReturnReceived)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_16.2",
					"Order Status chnaged to Return Received");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_16.2",
					"Order Status is not chnaged to Return Received");

		}
	}

	@Test(priority =18)
	public void QCOk() throws Exception {
		//checking status is updated to qc ok form return received status
		Actions a=new Actions(driver);
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno1);// enter Order number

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
		Thread.sleep(4000);
		statuschange4.selectByVisibleText(s.getCell(3,18).getContents()); Thread.sleep(4000);//select status
		Thread.sleep(5000);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Returnorderno1);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.id(s.getCell(2, 58).getContents())).click(); // click on Save
		Thread.sleep(3000);
		
		Thread.sleep(10000);
		

		Thread.sleep(3000); 
	//	driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_17", "Order Status chnaged to QC Ok");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_17",
					"Order Status is not chnaged to QC Ok");

		}
	}

	@Test(priority =19)
	public void QCOk2() throws Exception {
		//checking status is updated to qc ok form return received status
		Actions a=new Actions(driver);
		driver.navigate().to(returnurl);//View return Orders page
		Thread.sleep(3000);// Open return orders page
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno2);// enter Order number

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

		driver.findElement(By.id(s.getCell(2, 45).getContents())).sendKeys(Returnorderno2);// enter Comments
		Thread.sleep(3000); 
		driver.findElement(By.id(s.getCell(2, 58).getContents())).click(); // click on Save
		Thread.sleep(3000);

		Thread.sleep(10000);

		Thread.sleep(3000); 
		//driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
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
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_17.2", "Order Status chnaged to QC Ok");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_17.2",
					"Order Status is not chnaged to QC Ok");

		}
	}

	@Test(priority = 20)
	public void ReturnAcepted() throws Exception {
		driver.navigate().to(returnurl);//View return Orders page
		//checking status is updated to return accepted form qc ok status by service
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno1);// enter Order number
		Thread.sleep(40000);
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search button
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[text()='Return Accept Entire Order'])[1]")).click(); // click on return accepted Entire Order
		Thread.sleep(10000);

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtReturnComments")).sendKeys(Returnorderno1);
		Thread.sleep(3000); 

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes

		String OrderStatus = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
	
		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(ReturnAccepted)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_17_PartialReturn_2Products", "TC_17", "Order Status chnaged to Return Accepted");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_17_PartialReturn_2Products", "TC_17",
					"Order Status is not chnaged to Return Accepted");

		}
		
		driver.navigate().to(returnurl);//View return Orders page
		//checking status is updated to return accepted form qc ok status by service for 2nd item
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.xpath(s.getCell(2, 57).getContents())).sendKeys(Returnorderno2);// enter Order number
		Thread.sleep(40000);
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search button
		driver.findElement(By.id(s.getCell(2, 12).getContents())).click(); // click on edit
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[text()='Return Accept Entire Order'])[1]")).click(); // click on return accepted Entire Order
		Thread.sleep(10000);

		// Enter Comments
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtReturnComments")).sendKeys(Returnorderno2);
		Thread.sleep(3000); 

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])")).click();
		Thread.sleep(5000);// click on Yes


		// Get Sttaus Name
		String OrderStatus2 = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatus2);
		OrderStatus2=OrderStatus2.replace("STATUS :", "");
		System.out.println("retrun status is: "+OrderStatus2);

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		if (OrderStatus.equalsIgnoreCase(ReturnAccepted)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_17.2", "Order Status chnaged to Return Accepted");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_17.2",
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

		fi = new File("testdata.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(Scenario17_OrderPlace.Ordernumber);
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
		System.out.println(OrderStatusOMS+"OrderStatusOMS");System.out.println(OMSStatus+"OrderStatusOMS");
		if (OrderStatusOMS.equalsIgnoreCase(OMSStatus)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_17_PartialReturn_2Products", "TC0011102",
					"Orderstatus in OMS is RefundInitiated");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_17_PartialReturn_2Products", "TC0011102",
					"Orderstatus in OMS is RefundInitiated");

		}
		String OrderStatusOMS2 = driver
				.findElement(By
						.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])"))
				.getText();
		System.out.println(OrderStatusOMS2+"OrderStatusOMS");System.out.println(OMSStatus+"OrderStatusOMS");
		if (OrderStatusOMS2.equalsIgnoreCase(OMSStatus)) {// COmpare
			CommonUtils.captureScreenshot_pass(driver, "Scenario_16_PartialReturn_2Products", "TC_19.2",
					"Orderstatus in OMS is RefundInitiated");

		} else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_16_PartialReturn_2Products", "TC_19.2",
					"Orderstatus in OMS is RefundInitiated");	// click on refund details button
		CommonUtils.scroll_up(driver);
		for(int i=0;i<=10;i++) {
			driver.navigate().refresh();
			Thread.sleep(60000);
			try {
				Thread.sleep(10000);
 
				driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]")).click();
				Thread.sleep(4000);
				RefundAmount = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple'])/tbody/tr[2]/td[4]"))
						.getText();
				RefundAmount = RefundAmount.replace("₹. ", "");
				Thread.sleep(4000);
				RefundAmount2 = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple'])/tbody/tr[3]/td[4]"))
						.getText();
				RefundAmount2 = RefundAmount2.replace("₹. ", "");
 
				System.out.println(sheet1.getCell(44, 52).getContents());
				break;
			} catch (Exception e) {
				// TODO: handle exception
			}
		}

		}
	
		System.out.println("Scenario  17 ended");
		System.out.println(sheet1.getCell(44, 56).getContents());
		if (RefundAmount.equals(sheet1.getCell(44, 56).getContents()) && RefundAmount2.equals(sheet1.getCell(44, 58).getContents())) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_17_PartialReturn_2Products", "TC_20",
					"Refund details displaying correctly after Return");
		} else {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_17_PartialReturn_2Products", "TC_20",
					"Refund details not displaying correctly after Return");

		}
		RefundPage.validateRefundAmounts(driver,Scenario17_OrderPlace.Ordernumber);
		
	}

	public static void waitexplicit(String e) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(e)));// Waits until element "e" appears

	}

}


