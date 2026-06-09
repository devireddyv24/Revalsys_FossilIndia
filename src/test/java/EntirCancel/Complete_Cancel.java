package EntirCancel;

import java.awt.AWTException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import Excels.Excels;
import FossilIndia_Ordeflow.CancelFromUi;
import Scenario1.Scenario_1_OrderPlacing;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Complete_Cancel extends BaseSetup {
	
	String Productcode="";
	
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public static String SYSTEMVERIFIED = "SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String SHIPPED = "SHIPPED";	
	public static String DELIVERED = "DELIVERED";
	public OrderPlacing Scenario_2_OrderPlacing;
	public static String MANIFESTFAILURE = "MANIFEST FAILURE";
	public static String CANCELLED = "CANCELLED";
	HashMap<String, String>Before;
	@AfterClass
	public void ended() {
		System.out.println(" Scenario 2 ended");
		try {
			//driver.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		Scenario_2_OrderPlacing = new OrderPlacing();
		Scenario_2_OrderPlacing.setUp();
		driver.get(baseUrl);
		CommonUtils.AdminLogin(driver);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		Productcode=CommonUtils.getExcelData(3, 3, sheet1);
	//	Before=new HashMap<String, String>(Inventorycheck(Productcode));
		
		//Scenario_2_OrderPlacing.orderpalcingUI();
		Scenario_2_OrderPlacing.Ordernumber="FI4582952223";
		//driver = getDriver();
		driver=Scenario_2_OrderPlacing.driver;
		
	
		
		
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath2 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1=Scenario_2_OrderPlacing.sheet1;
	
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		//sheet2 = CommonUtils.readExcelSheet(Excels.filepath2 + "myexcel.xls", 0);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin
try {
		CommonUtils.AdminLogin(driver);
}
catch (Exception e) {
	// TODO: handle exception
}
		System.out.println("Scenario 2 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_2_TC0017557/Scenario_2_Delivered_TC0017557.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_2_Delivered_TC001755";

	}
	
	public HashMap<String,String> Inventorycheck(String productcode) throws InterruptedException {
		driver.get(baseUrl + "/ViewInventoryDisplayReport");

		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")).sendKeys(productcode,Keys.ENTER);
		//driver.findElement(By.xpath("//input[@value='Search']")).click();

		Thread.sleep(3000);

		HashMap<String, String> inventory = new HashMap<>();
		List<WebElement> rows = driver.findElements(
		        By.xpath("//*[contains(@class,'viewpage-tbl') and contains(@class,'viewcenter')]//tbody/tr")
		);

		
		System.out.println(rows.size());
		for (int i=1;i<rows.size();i++) {
		    String productCode = driver.findElement(By.xpath("//*[contains(@class,'viewpage-tbl') and contains(@class,'viewcenter')]//tbody/tr["+(i+1)+"]/td[2]")).getText().trim();
		    String stock      = driver.findElement(By.xpath("//*[contains(@class,'viewpage-tbl') and contains(@class,'viewcenter')]//tbody/tr["+(i+1)+"]/td[4]")).getText().trim();
		    inventory.put(productCode, stock);
		}

		
		System.out.println(inventory);
		
		return inventory;
		
		
	}

	@Test(priority = 1)
	public void Ordernumber_SystemVerified() throws Exception {
		// checking status is updated to system verified form verified status
		// CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")),
		// "visibleText", "WSI UAT");
		Thread.sleep(4000);
//	HashMap<String, String>Before=new HashMap<String, String>(Inventorycheck(Productcode));
		
		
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
		ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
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
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver, "Scenario_2_Delivered", "TC_4",
							"order number found as system verified");
					System.out.println("Pass");
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		
		 // Featching the Inventory After Second time assined to store.
		 HashMap<String, String>After=new HashMap<String, String>(Inventorycheck(Productcode));
		// Storing the all the Stores in array list
		 ArrayList<String>storecode=new ArrayList<String>(After.keySet());
		 
	}
	
	@Test(priority = 1)
	public void cancelfromui() throws Exception {
CancelFromUi cancelfromui=new CancelFromUi();
		
		cancelfromui.orderCancelled(Scenario_2_OrderPlacing.Ordernumber);
		
		//verify status changed to CANCELLED
		driver.navigate().to(omsurl);
		fi=new File("elementlocators.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("Ordermanagement");
		WebElement searchfield1=driver.findElement(By.id(s.getCell(2,3).getContents()));

		fi=new File("testdata.xls");wb = Workbook.getWorkbook(fi); s = wb.getSheet("OMS");

		searchfield1.clear();
		searchfield1.sendKeys(Scenario_2_OrderPlacing.Ordernumber);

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
		Thread.sleep(3000);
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
	
	

	// Helper method to get the current order status
	private String getCurrentOrderStatus() throws Exception {
	    driver.navigate().to(omsurl); // Navigate to the order management system
	    fi = new File("elementlocators.xls");
	    wb = Workbook.getWorkbook(fi);
	    s = wb.getSheet("Ordermanagement");
	    WebElement ordernumberfield = driver.findElement(By.id(s.getCell(2, 3).getContents()));
	    ordernumberfield.clear();
	    ordernumberfield.sendKeys(Scenario_2_OrderPlacing.Ordernumber);
	    driver.findElement(By.id(s.getCell(2, 4).getContents())).click(); // Click on search button
	    Thread.sleep(5000); // Wait for the search results
	    String OrderStatus = driver.findElement(By.xpath(s.getCell(2, 6).getContents())).getText();
	    return OrderStatus.replace("STATUS :", "").trim(); // Return the current order status
	}



}
