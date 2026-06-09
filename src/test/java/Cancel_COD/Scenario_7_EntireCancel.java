package Cancel_COD;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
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

import CommonMethods.RMP_OrderProcess_Methods;
import CommonMethods.RefundPage;
import Excels.Excels;
import RMP.TS_08.Scenario8_Cancel_By_MP;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Scenario_7_EntireCancel extends  BaseSetup {
	private static final CharSequence Refundaproved = "REFUND APPROVED";
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public static Sheet sheet1;
	public static Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public static String omsurl = "https://fiteam.revalsys.com/ViewOrders"; //Update url as per requirement
	public static String ordernumber = "FI7644043863"; //update order number here
	public static String  SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String  RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	public static String CANCELLED = "CANCELLED";
	RMP_OrderProcess_Methods rmporder;

	 @AfterClass
	 private void ended() {
		// TODO Auto-generated method stub
		 System.out.println("____******_____ Scenario 7 ended  ________************");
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
		//sheet1=
		ordernumber=CommonUtils.getExcelData(2, 22, sheet1);
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath2 + "myexcel.xls", 0);


		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin

		CommonUtils.AdminLogin(driver);
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("COD_Cancel_TC0011101.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "COD_Cancel_TC0011101";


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
				driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(30000);//click on search buttonThread.sleep(10000);
				fi=new File("elementlocators.xls");
				wb = Workbook.getWorkbook(fi);
				s = wb.getSheet("Ordermanagement");
				String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
				OrderStatus=OrderStatus.replace("STATUS :", "");
				System.out.println("oms status is:"+OrderStatus);
				//Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver,"Scenario_7_EntireCancel", "TC_4","order number found as system verified");
					System.out.println("Pass");
					break;
				}//if close
			}//try close
			catch(Exception e) {
				System.out.println("Fail");
			}//catch close
		}//for close
		/*
		 * rmporder=new RMP_OrderProcess_Methods(); rmporder.setup(ordernumber);
		 * rmporder.SystemVerified();
		 */
		
	}



	@Test(priority = 2)
	public static void Order_Cancel() throws Exception{
		Thread.sleep(4000);
		driver.navigate().refresh();
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement ordernumberfield=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		ordernumberfield.clear();
		ordernumberfield.sendKeys(ordernumber);
		//canceling the order
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		String AddProduct=s.getCell(2,56).getContents();Thread.sleep(500); //wait untill close appears


		WebElement Scroll=driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkChangeCourier"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",Scroll);Thread.sleep(1500); 




		driver.findElement(By.xpath(s.getCell(2,81).getContents())).click();Thread.sleep(5000);//click on cancel entire order button
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//popup selection
		Select Reason=new Select(driver.findElement(By.id(s.getCell(2,52).getContents())));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		//Reason.selectByVisibleText(s.getCell(1,10).getContents());Thread.sleep(3000); 
		Reason.selectByIndex(1);


		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		WebElement Remarks = driver.findElement(By.name(s.getCell(2,79).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");
		Remarks.sendKeys(ordernumber);

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(500);
		driver.findElement(By.id(s.getCell(2,83).getContents())).click(); //click on customer in popup
		Thread.sleep(500);
		String pageclose=s.getCell(2,57).getContents();Thread.sleep(500); //wait untill close appears
		//verify status changed to CANCELLED
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement searchfield1=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		searchfield1.clear();
		searchfield1.sendKeys(ordernumber);

		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");

		driver.findElement(By.id(s.getCell(2,4).getContents())).click(); Thread.sleep(5000);//click on search button
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		//check status changed to cancelled
		String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
		OrderStatus=OrderStatus.replace("STATUS: ", "");OrderStatus=OrderStatus.trim();System.out.println(OrderStatus);

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		if(OrderStatus.contains(CANCELLED)){
			CommonUtils.captureScreenshot_pass(driver,"Scenario_7_EntireCancel", "TC_06","order item found as cancelled");
			System.out.println("order item found as cancelled-Pass");
		}
		else
		{
			System.out.println("order item found as cancelled-Fail");
		} 
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(3000); 
		CommonUtils.scroll_down(driver);
		driver.findElement(By.id(s.getCell(2,12).getContents())).click(); //click on edit
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		Thread.sleep(70000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(5000);
		try {
		CommonUtils.scrollTo(driver, driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]")));
		//Refund initiated
		driver.findElement(By.xpath("(//*[text()='Refund Details'])[1]")).click();
		Thread.sleep(4000);
		String RefundAmount = driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvRefundDetailsmultiple'])/tbody/tr[2]/td[4]"))
				.getText();
		RefundAmount = RefundAmount.replace("₹ ", "");
		if (RefundAmount.equals(sheet1.getCell(44, 26).getContents())) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_7_EntireCancel", "TC_07",
					"Refund details displaying correctly after cancel");
		} else {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_7_EntireCancel", "TC_07",
					"Refund details not displaying correctly after cancel");

		}
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		
		
	}

	@Test(priority = 3)
	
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
		ordernumberfield.sendKeys(ordernumber);
		fi = new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		driver.findElement(By.id(s.getCell(2, 4).getContents())).click();
		Thread.sleep(10000);// click on search buttonThread.sleep(10000);
		int j=0;
		for (int i = 0; i <= 3; i++) {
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
					j++;
					CommonUtils.captureScreenshot_fail(driver, "order_number_Not_found_Refundaproved", "COD_TC0011105",
							"order_number_Not_found_Refundaproved");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
			
			
		} // for close
		if(j==0) {
			CommonUtils.scroll_down(driver);
			CommonUtils.captureScreenshot_pass(driver, "Scenario_07_Delivered", "COD Cancelled Order_TC0011101",
					"order number not found as Refundaproved_TC0011101");
		}
		
		/*
		 * RefundPage.validateRefundAmounts(driver,ordernumber);
		 * CommonUtils.captureScreenshot_pass(driver, "Scenario_33_Delivered",
		 * "COD Cancelled Order", "order number found as Refundaproved");
		 */
	}
	//@Test(priority =5)
	
	public void Refund() throws BiffException, InterruptedException, IOException {
		try {
		RefundPage.validateRefundAmounts(driver,ordernumber);
		CommonUtils.captureScreenshot_fail(driver, "Scenario_33_Delivered", "COD Cancelled Order_TC0011100",
				"order number found as Refundaproved_TC0011100");
		}
		catch (Exception e) {
			// TODO: handle exception
			CommonUtils.captureScreenshot_pass(driver, "Scenario_07_Delivered", "COD Cancelled Order_TC0011101",
					"order number not found as Refundaproved_TC0011101");
		}
	}
	
	

}






