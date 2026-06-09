package Scenario10;

import java.awt.AWTException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DecimalFormat;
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

public class Scenario_10_PartialCancel_Lessthan_Shippingcharges extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public static Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String Ordernumber;
	public JavascriptExecutor JS;
	public static String omsurl = "https://admin.watchstationindia.com/ViewOrders"; //Update url as per requirement
	public static String ordernumber = "MWS2758972152";  //update order number here
	public static String  SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String  RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	public static String CANCELLED = "CANCELLED";
	
	public static String REFUNDINITIATED = "REFUND INITIATED";
	public static String REFUNDCOMPLETED = "REFUND COMPLETED";
	
	@AfterClass
	public void ended() {
		System.out.println(" Scenario 10 ended     ");
		try {
			driver.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}


	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		driver = getDriver();
		driver.get(baseUrl);

		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath2 + "Thank You Page testdata_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath2 + "myexcel.xls", 0);
		Ordernumber=CommonUtils.getExcelData(2,4, sheet1);
	

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//CommonUtils.Authonitication_Login(driver);
		CommonUtils.Thread_Sleep(6);
		CommonUtils.AdminLogin(driver);

		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_10_PartialCancel_Lessthan_Shippingcharges.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_10_PartialCancel_Lessthan_Shippingcharges";


	}


	@Test(priority = 1)
	public  void Ordernumber_SystemVerified() throws Exception{
		//checking status is updated to system verified form verified status
		Thread.sleep(4000);
		//CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")), "visibleText", "watchstationindia");
		Thread.sleep(4000);
		driver.navigate().refresh();
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(ordernumber);
		for(int i=0;i<=5;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(30000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:"+OrderStatus);
				//Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_4","order number found as system verified");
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
		driver.navigate().to(baseUrl + "//ViewPendingOrders");
		Thread.sleep(5000);
		//click on site activity
	//	driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();Thread.sleep(2000);
		//click pending orders
	//	driver.findElement(By.xpath("//*[text()='Pending Orders']")).click();Thread.sleep(5000);
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")).sendKeys(ordernumber);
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
		ordernumberfield.sendKeys(ordernumber);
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
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_05","order number found as rts pick");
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
	public static void Order_Cancel() throws Exception{
		//canceling the order
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears


		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); 
		Actions a=new Actions(driver);
		WebElement checkbox=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_chkCancelOrder"));
		a.click(checkbox).build().perform();Thread.sleep(500);


		driver.findElement(By.xpath(s.getCell(2,51).getContents())).click();Thread.sleep(5000);//click on cancel selcted order button

		//popup selection
		Select Reason=new Select(driver.findElement(By.id(s.getCell(2,52).getContents())));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		Reason.selectByVisibleText(s.getCell(1,10).getContents());Thread.sleep(3000); 

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement Remarks = driver.findElement(By.name(s.getCell(2,79).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		Remarks.sendKeys(s.getCell(1,2).getContents());

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,54).getContents())).click(); //click on customer in popup
		String succeessmsg=s.getCell(2,55).getContents();Thread.sleep(500); //wait untill close appears
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])")).getText();
		System.out.println(OrderStatus);
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		if(OrderStatus.contains(CANCELLED)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_06","order item found as cancelled");
			System.out.println("order item found as cancelled-Pass");
		}
		else
		{
			System.out.println("order item found as cancelled-Fail");
		} 
			 
	}
	
	@Test(priority = 4)
	public static void Order_checkpartialCancelled() throws Exception{
		Thread.sleep(5000);
		driver.findElement(By.id(s.getCell(2,14).getContents())).click(); 
	
		WebElement searchfield1=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		searchfield1.clear();
		searchfield1.sendKeys(ordernumber);

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search button

		//check status changed to multiple status
		String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
		OrderStatus=OrderStatus.replace("STATUS: ", "");OrderStatus=OrderStatus.trim();System.out.println(OrderStatus);

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		if(OrderStatus.equalsIgnoreCase(s.getCell(2,5).getContents())){
			CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_07","order number found as multiple status");
			System.out.println("Partial cancel from system verified state-Pass");
		}
		else
		{
			System.out.println("Partial cancel from system verified state-Fail");
		} 
			 
	}

	


	@Test(priority = 5)
	public void OrderScanforRTS() throws Exception {
		//checking status is updated to rts invoice form rts pick status
		//order scan rts invoice
		//driver.findElement(By.xpath("//*[text()='Go To Main Menu']")).click();Thread.sleep(2000);
		Thread.sleep(5000);
		Elements.Mainmenu.click();
		//click on site activity
		driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();Thread.sleep(2000);
		//click on order scan  rts invoice module
		driver.findElement(By.xpath("(//*[text()='Order Scan for RTS-Invoice'])[1]")).click();Thread.sleep(5000);
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		//enter order number
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']")).sendKeys(ordernumber+Keys.ENTER);
	
		scrolldown(600);
        Thread.sleep(9000);
		driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input")).click();Thread.sleep(2000);
		//click on submit
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")).click();Thread.sleep(4000);


		String SuccessMessage=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();

		if(SuccessMessage.contains("Order Processed successfully.")) {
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
		ordernumberfield.sendKeys(ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000); 
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
				System.out.println(OrderStatus);
				//Running loop until file order status changed to rts invoice
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_08","order item found as rts invoice");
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
	public void Readytoscan() throws Exception {
		//checking status is updated to rts  form rts invoice status
		for(int i=0;i<=10;i++) {
			try {
				driver.navigate().to(omsurl);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

				WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));

				fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
				ordernumberfield.clear();
				ordernumberfield.sendKeys(ordernumber);
				Thread.sleep(4000);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click();Thread.sleep(40000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000); 
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
				System.out.println(OrderStatus);
				//Running loop until file order status changed to rts
				if (OrderStatus.contains(READYTOSCAN)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_09","order item found as ready to scan");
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
	public void Order_PRS_through_SIBM() throws Exception{
		//checking status is updated to scan before manifest form rts status
		String Couriername =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblCourierName'])")).getText();
		System.out.println(Couriername);
		String AWBnumber =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber'])")).getText();
		System.out.println(AWBnumber);
		fi=new File("url.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet(0);
		driver.navigate().to(s.getCell(0,3).getContents());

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
		ordernumberfield.sendKeys(ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000); 
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
				System.out.println(OrderStatus);
				//Running loop until file order status changed to scan before manifest
				if (OrderStatus.contains(PACKEDANDREADYTOSHIP)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_10","order item found as scan before manifest");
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
	public  void Order_ManifestGenerated() throws Exception{
		//checking status is updated  manifest generated form scan before manifest status
		fi=new File("url.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet(0);
		driver.navigate().to(s.getCell(0,5).getContents());//Trigger Manifest
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		String TriggerManifestbutton=s.getCell(2,6).getContents();Thread.sleep(500); //wait untill TriggerManifestbutton	
		WebElement OrderNumber = driver.findElement(By.name(s.getCell(2,7).getContents()));
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		OrderNumber.sendKeys(ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Others");
		driver.findElement(By.id(s.getCell(2,8).getContents())).click(); //click on Search button
		Thread.sleep(2000);
		driver.findElement(By.id(s.getCell(2,9).getContents())).click();//Click on Checkbox
		driver.findElement(By.xpath(s.getCell(2,6).getContents())).click();//Click on Trigger Manifest button
		String Success=s.getCell(2,10).getContents();Thread.sleep(500); //wait untill Success	
		for(int i=0;i<=5;i++) {
			try {
				driver.navigate().to(omsurl);//View Orders page
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
				ordernumberfield.clear();
				fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
				ordernumberfield.clear();
				ordernumberfield.sendKeys(ordernumber);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(50000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
				System.out.println(OrderStatus);
				if (OrderStatus.contains(MANIFESTGENERATED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_11","order item found as trigger manifest");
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
	public  void Order_Shipped() throws Exception{
		//checking status is updated to shipped form manifest generated status
		Thread.sleep(4000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		//String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears		 
		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); //scroll
		Actions a=new Actions(driver);
		Thread.sleep(10000);
		//WebElement checkbox=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails"));
		//a.click(checkbox).build().perform();Thread.sleep(500);//click on plus icon	
		Select statuschange=new Select(driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus'])")));//change to shipped

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3,4).getContents()); Thread.sleep(4000);//select status

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement comment=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments'])"));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3,4).getContents());
		//click on save
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus'])")).click();//click on ok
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
		ordernumberfield.sendKeys(ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000); 
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
				System.out.println(OrderStatus);
				if (OrderStatus.contains(SHIPPED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_12","orderitem found as shipped");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}

	@Test(priority = 10)
	public  void Order_Delivered() throws Exception{
		//checking status is updated to delivered form shipped status
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears		 
		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); //scroll
		Actions a=new Actions(driver);
		//WebElement checkbox=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails"));
		//a.click(checkbox).build().perform();Thread.sleep(500);//click on plus icon	
		Select statuschange=new Select(driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus'])")));//change to delivered

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3,5).getContents()); Thread.sleep(4000);//select status
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement deliverydate = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtDeliveryDate'])"));
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		deliverydate.sendKeys(CommonUtils.PresentDate());
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement comment=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments'])"));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3,5).getContents());
		//click on save
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus'])")).click();//click on ok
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
		ordernumberfield.sendKeys(ordernumber);
		for(int i=0;i<=2;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000); 
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")).getText();
				System.out.println(OrderStatus);
				if (OrderStatus.contains(SHIPPED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_13","orderitem found as delivered");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}
	
	@Test(priority = 11)
	public  void Order_Refundinitiated() throws Exception{
		//checking refund inititated status
		for(int i=0;i<=4;i++) {
			try {
				Thread.sleep(40000);
				driver.navigate().refresh();
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])")).getText();
				System.out.println(OrderStatus);
				if (OrderStatus.contains(REFUNDINITIATED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14","orderitem found as refund initiated");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}

	
	@Test(priority = 12)
	public  void Order_Refundcompleted() throws Exception{
		//changing status to refund completed
		fi=new File("url.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet(0);
		driver.navigate().to(s.getCell(0,6).getContents());//Refund approve
		
		CommonUtils.Thread_Sleep(5);
		//enter order number
		Elements.SearchBox.sendKeys(ordernumber);
		Elements.SerachButton_oms.click();
		CommonUtils.Thread_Sleep(2);
		String RefundInRefundMDL = Elements.Refund_Amt.getText();
		String SubTotal_RefundInRefundMDL = RefundInRefundMDL.replace("₹", "");
		System.out.println("Total IN REFUND MDL:"+SubTotal_RefundInRefundMDL);
		if(SubTotal_RefundInRefundMDL.contains(CommonUtils.getExcelData(44, 35, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, SubTotal_RefundInRefundMDL, "TC15", "Refund details matched as per OMS");
    		System.out.println("pass - Refund details matched as per OMS (cancel)");
		}else {
			CommonUtils.captureScreenshot_fail(driver, SubTotal_RefundInRefundMDL, "TC15", "Refund details not matched as per OMS");
    		System.out.println("fail - Refund details not matched as per OMS (cancel)");
		}
		String RefundInPGRefundAmtMDL = Elements.PG_Refund_Amt.getText();
		String SubTotal_RefundInPGRefundAmtMDL = RefundInPGRefundAmtMDL.replace("₹", "");
		System.out.println("Total IN pg refund MDL:"+SubTotal_RefundInPGRefundAmtMDL);
		if(SubTotal_RefundInPGRefundAmtMDL.contains(CommonUtils.getExcelData(44, 35, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver, SubTotal_RefundInPGRefundAmtMDL, "TC15.2", "PG Refund details matched as per OMS");
    		System.out.println("pass - PG Refund details matched as per OMS (cancel)");
		}else {
			CommonUtils.captureScreenshot_fail(driver, SubTotal_RefundInPGRefundAmtMDL, "TC15.2", "PG Refund details not matched as per OMS");
    		System.out.println("fail - PG Refund details not matched as per OMS (cancel)");
		}
		Elements.FirstCheckBox.click();
		//approve  refund
		Elements.RefundApproveButton.click();
		CommonUtils.Thread_Sleep(5);
		
		fi=new File("url.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet(0);
		driver.navigate().to(omsurl);//View Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		
		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); //scroll
		Actions a=new Actions(driver);
		WebElement checkbox=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ancShowStatusDetails"));
		a.click(checkbox).build().perform();Thread.sleep(500);//click on plus icon	
		Select statuschange=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ddlStatus")));//change to refund completed

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		statuschange.selectByVisibleText(s.getCell(3,8).getContents()); Thread.sleep(4000);//select status
		
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement comment=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_txtComments"));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3,5).getContents());
		//click on save
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_btnUpdateStatus")).click();//click on ok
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
		fi=new File("url.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet(0);
		driver.navigate().to(omsurl);//View Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield2=driver.findElement(By.id(s.getCell(2,3).getContents()));
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield2.clear();
		ordernumberfield2.sendKeys(ordernumber);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search buttonThread.sleep(10000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		for(int i=0;i<=4;i++) {
			try {
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])")).getText();
				System.out.println(OrderStatus);
				if (OrderStatus.contains(REFUNDCOMPLETED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_16","orderitem found as refund completed");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close

	}

	@Test(priority = 13)
	public  void validatingAmount() throws Exception{
		//getting subtotal and grand total amount
		String SubTotal_In_BE =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblOrderValue'])[1]")).getText();
		System.out.println(SubTotal_In_BE);
		String Split_Subtotal =SubTotal_In_BE.replace("₹.", "");
		System.out.println(Split_Subtotal);
		String Shipping_In_BE =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblShippingCharges'])")).getText();
		System.out.println(Shipping_In_BE);
		String Split_Shipping_In_BE =Shipping_In_BE.replace("₹.", "");
		System.out.println(Split_Shipping_In_BE);
		
		String GrandTotal_In_BE =driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAmount'])[1]")).getText();
		System.out.println(GrandTotal_In_BE);
		String Split_GrandTotal_In_BE =GrandTotal_In_BE.replace("₹.", "");
		System.out.println(Split_GrandTotal_In_BE);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='CUSTOMER INFORMATION'])")), driver);
		Thread.sleep(3000); 
		driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_btnRefundDetails'])")).click();
		
		
		String Total_RefundAmt =driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr[2]//td[3]")).getAttribute("innerHTML");
		System.out.println(Total_RefundAmt);
		String Split_Total_RefundAmt =Total_RefundAmt.replace("                                ₹", "");
		double doublecalSplit_Total_RefundAmt = Double.parseDouble(Split_Total_RefundAmt);
		System.out.println(Split_Total_RefundAmt);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String Orderitem=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblTotalPrice'])")).getText();
		String SplitOrderitem_BE =Orderitem.replace("₹.", "");
		double doublecalSplitOrderitem_BE = Double.parseDouble(SplitOrderitem_BE);
		System.out.println(SplitOrderitem_BE);
		double  Finalcal = doublecalSplitOrderitem_BE-60;
		System.out.println(Finalcal);
		
		Assert.assertEquals(Finalcal, Split_Total_RefundAmt);
		
		String PG_RefundAmt =driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple']//tr[2]//td[3]")).getAttribute("innerHTML");
		System.out.println(PG_RefundAmt);
		String Split_PG_RefundAmt =PG_RefundAmt.replace("                                ₹", "");
		System.out.println(Split_PG_RefundAmt);
		Thread.sleep(3000); 
		driver.findElement(By.xpath("(//*[@id='OverlayMultipleRefundDetailsPopup'])/div/div/span//following::a[1]")).click();
		//comparing getting data with excel
		if(Split_GrandTotal_In_BE.contains(CommonUtils.getExcelData(10, 36, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14.1","grandtotal is displaying as per excel");
			System.out.println("Pass");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14.2","grandtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if(Split_Shipping_In_BE.contains("0.00")) {
			CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14.2","shipping is displaying as per excel");
			System.out.println("Pass");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14.2","shipping is not displaying as per excel");
			System.out.println("Fail");
		}
		if(Split_Total_RefundAmt.contains(CommonUtils.getExcelData(44, 35, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14.2","Total refund amount is displaying as per excel");
			System.out.println("Pass");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14.2","Total refund amount is not displaying as per excel");
			System.out.println("Fail");
		}
		if(Split_PG_RefundAmt.contains(CommonUtils.getExcelData(44, 35, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14.3","PG refund amount is displaying as per excel");
			System.out.println("Pass");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver,"Scenario_10_PartialCancel_Lessthan_Shippingcharges", "TC_14.3","PG refund amount is not displaying as per excel");
			System.out.println("Fail");
		}


	}
	

}


