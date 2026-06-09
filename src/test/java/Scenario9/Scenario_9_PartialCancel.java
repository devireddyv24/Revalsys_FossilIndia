package Scenario9;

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
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import Excels.Excels;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Scenario_9_PartialCancel extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public static Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public static String omsurl = "https://admin.watchstationindia.com/ViewOrders"; //Update url as per requirement
	public static String ordernumber = "MWS1857685594"; //update order number here
	public static String  SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String  RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	public static String CANCELLED = "CANCELLED";
	public static String MULTIPLESTATUSES = "MULTIPLE STATUSES";
	
	@AfterClass
	public void ended() {
		System.out.println(" Scenario 9 ended______________");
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
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "Fossil- Regression Scenarios.xls", 0);
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath2 + "myexcel.xls", 0);


		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin

		CommonUtils.AdminLogin(driver);
		
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_9_PartialCancel.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_9_PartialCancel";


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
		ordernumberfield.sendKeys(ordernumber);
		for(int i=0;i<=10;i++) {
			try {
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(20000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:"+OrderStatus);
				//Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_4","order number found as system verified");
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
	public static void Order_PartialCancel_SV() throws Exception{
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		//canceling the order
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears


		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); 
		Actions a=new Actions(driver);
		Thread.sleep(2000);
		WebElement checkbox=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl02_chkCancelOrder"));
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
		String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl02_lblStoreProductName'])")).getText();
		System.out.println(OrderStatus);
		if(OrderStatus.contains(CANCELLED)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_06","order item found as cancelled");
			System.out.println("order item found as cancelled-Pass");
		}
		else
		{
			System.out.println("order item found as cancelled-Fail");
		} 
			 
	}
	


	@Test(priority = 3)	
	public void PendingOrders() throws Exception {
		//checking status is updated to rts pick form system verified status
		//pending orders
		//Elements.Mainmenu.click();
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "//ViewPendingOrders");
		//click on site activity
		//driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();Thread.sleep(2000);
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
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000); 
				CommonUtils.scroll_down(driver);
				driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
				fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
				Thread.sleep(3000);
				CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
				Thread.sleep(3000);
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])")).getText();
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to rts pick
				if (OrderStatus.contains(RTSPICK)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_06","order number found as rts pick");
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
	public void OrderScanforRTS() throws Exception {
		//checking status is updated to rts invoice form rts pick status
		//order scan rts invoice
	//	driver.findElement(By.xpath("//*[text()='Go To Main Menu']")).click();Thread.sleep(2000);
		Thread.sleep(5000);
		driver.navigate().to(baseUrl + "/OrderScanForRTS");
		//click on site activity
	//	driver.findElement(By.xpath("(//*[text()='Site Activity'])[1]")).click();Thread.sleep(2000);
		//click on order scan  rts invoice module
		driver.findElement(By.xpath("(//*[text()='Order Scan for RTS-Invoice'])[1]")).click();Thread.sleep(5000);
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		//enter order number
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']")).sendKeys(ordernumber+Keys.ENTER);
		scrolldown(600);
		Thread.sleep(9000);
		driver.findElement(By.xpath("(//*[@class='static-table tableMobile'])/table/tbody/tr[2]/td[7]/span/span/input")).click();Thread.sleep(2000);
		//click on submit
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")), driver);
		Thread.sleep(9000);
		int count = Elements.Cols_Count.size();
		for (int i = 3; i < count+2; i++) {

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
				String OrderStatus=driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName'])")).getText();
				System.out.println("oms status is: "+OrderStatus);
				//Running loop until file order status changed to rts invoice
				if (OrderStatus.contains(RTSINVOICE)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_07.2","order number found as rts invoice");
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
	public static void Order_PartialCancel() throws Exception{
		//canceling the order
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears


		WebElement Scroll=driver.findElement(By.id(s.getCell(2,30).getContents()));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); 
		Actions a=new Actions(driver);
		Thread.sleep(2000);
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
		if(OrderStatus.contains(CANCELLED)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_06","order item found as cancelled");
			System.out.println("order item found as cancelled-Pass");
		}
		else
		{
			System.out.println("order item found as cancelled-Fail");
		} 
			 
	}
	
	@Test(priority = 6)
	public static void Order_checkpartialCancelled() throws Exception{
		Thread.sleep(5000);
		driver.navigate().to(omsurl);
		Thread.sleep(5000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

	
		WebElement searchfield1=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		searchfield1.clear();
		searchfield1.sendKeys(CommonUtils.getExcelData(0, 9, sheet2));

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search button

		//check status changed to multiple status
		String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
		OrderStatus=OrderStatus.replace("STATUS: ", "");OrderStatus=OrderStatus.trim();System.out.println(OrderStatus);

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		if(OrderStatus.contains(MULTIPLESTATUSES)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_07","order number found as multiple status");
			System.out.println("Partial cancel from system verified state-Pass");
		}
		else
		{
			System.out.println("Partial cancel from system verified state-Fail");
		} 
			 
	}
	

	@Test(priority = 7)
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
					CommonUtils.captureScreenshot_pass(driver,"Scenario1", "TC_09","order item found as ready to scan");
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
					CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_10","order item found as scan before manifest");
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
		driver.navigate().to(omsurl);//View Orders page
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));
		ordernumberfield.clear();
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(ordernumber);
		for(int i=0;i<=7;i++) {
			try {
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
					CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_11","order item found as trigger manifest");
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
	public  void Order_Shipped() throws Exception{
		//checking status is updated to shipped form manifest generated status
		Thread.sleep(4000);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears		 
		WebElement Scroll=driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); //scroll
		CommonUtils.scroll_up(driver);

		Actions a=new Actions(driver);
		Thread.sleep(10000);
		Select statuschange=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));//change to shipped
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")).click();
		
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		Thread.sleep(4000);
		statuschange.selectByValue("26");Thread.sleep(4000);//select status

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement comment=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments"));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3,4).getContents());
		//click on save
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus")).click();//click on ok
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
					CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_12","orderitem found as shipped");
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
	public  void Order_Delivered() throws Exception{
		//checking status is updated to delivered form shipped status
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears		 
		WebElement Scroll=driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); //scroll
		CommonUtils.scroll_up(driver);
		Actions a=new Actions(driver);
		WebElement checkbox=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails"));
		a.click(checkbox).build().perform();Thread.sleep(500);//click on plus icon	
		Select statuschange=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")));//change to delivered
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")).click();

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		Thread.sleep(4000);

		statuschange.selectByVisibleText(s.getCell(3,5).getContents()); Thread.sleep(4000);//select status
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement deliverydate = driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtDeliveryDate"));
		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		deliverydate.sendKeys(CommonUtils.PresentDate());
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement comment=driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments"));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		comment.sendKeys(s.getCell(3,5).getContents());
		//click on save
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus")).click();//click on ok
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
				if (OrderStatus.contains(DELIVERED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_9_PartialCancel", "TC_13","orderitem found as delivered");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close
	
		Thread.sleep(3000); 
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(70000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		//Refund initiated
		driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]")).click();
		Thread.sleep(4000);
		String RefundAmount = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple'])/tbody/tr[2]/td[4]"))
				.getText();
		RefundAmount = RefundAmount.replace("₹ ", "");
		if (RefundAmount.equals(sheet1.getCell(44, 33).getContents())) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_9_PartialCancel", "TC_14",
					"Refund details displaying correctly after cancel");
		} else {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_9_PartialCancel", "TC_14",
					"Refund details not displaying correctly after cancel");

		}
	}
	
	
	
	
	


}




