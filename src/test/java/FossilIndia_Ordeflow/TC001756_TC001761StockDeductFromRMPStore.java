package FossilIndia_Ordeflow;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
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
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.wsi.UILogin.WsiUILogin;

import CommonMethods.RMP_OrderProcess_Methods;
import Excels.Excels;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;
//@Listeners(Listner.TestListener.class) 
public class TC001756_TC001761StockDeductFromRMPStore extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public OrderPlacing Scenario_1_OrderPlacing;
	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public static String SYSTEMVERIFIED = " SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String MANIFESTFAILURE = "MANIFEST FAILURE";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	public static HashMap<String, String>Before;
	
	//@AfterClass
	public void ended() {
		System.out.println("  _______ Scenario 1 ended");
		try {
			driver.close();
			
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}

	// open browser
	@BeforeClass
	public void setUp() throws BiffException, AWTException, Exception {
	
		
		Scenario_1_OrderPlacing = new OrderPlacing();
		Scenario_1_OrderPlacing.setUp();
		driver.get(baseUrl);
		CommonUtils.AdminLogin(driver);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		Before=new HashMap<String, String>(Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1)));
		Scenario_1_OrderPlacing.orderpalcingUI();
	driver=	Scenario_1_OrderPlacing.driver;
	//Scenario_1_OrderPlacing.Ordernumber="FIM9937485812";
	
	
	Set<String> driverids=driver.getWindowHandles();
	ArrayList<String>ids=new ArrayList<String>(driverids);
	driver.switchTo().window(ids.get(0));
	//	driver = getDriver();
		// Login to UI
		driver.get(baseUrl);
		// driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath2 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "WSI - Regression Scenarios.xls", 0);
		sheet1 = Scenario_1_OrderPlacing.sheet1;
		sheet2 = CommonUtils.readExcelSheet(Excels.filepath2 + "myexcel.xls", 0);
		System.out.println(" Sheet1 values "+ sheet1);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Login to Admin

		try {
		CommonUtils.AdminLogin(driver);
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		System.out.println("Scenario 1 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("TC0013454_TC001761StockDeductFromRMPStore.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "TC0013454_TC001761StockDeductFromRMPStore";

	}

	@Test(priority = 1)
	public void Ordernumber_SystemVerified() throws Exception {
		// checking status is updated to system verified form verified status
//		CommonUtils.selectdropdown(driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])")), "visibleText", "WSI UAT");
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
		ordernumberfield.sendKeys(Scenario_1_OrderPlacing.Ordernumber);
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
				System.out.println("oms status is: " + OrderStatus);
				// Running loop until file order status changed to system verified
				if (OrderStatus.contains(SYSTEMVERIFIED)) {
					CommonUtils.captureScreenshot_pass(driver, "TC0013454_TC0013460StockDeductFromRMPStore", "TC0013454",
							"order number found as system verified");
					System.out.println("Pass");
					
					driver.findElement(By.xpath("(//*[text()='Edit'])[2]")).click();
					CommonUtils.scroll_down(driver);
					Thread.sleep(3000);
					try {
					driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_hiddenStoreAllocation\"]")).click();
					Thread.sleep(3000);
					String firststore=driver.findElement(By.xpath("//*[contains(@id,'divStoreDetails')]/table/tbody/tr/td[3]")).getText();
					System.out.println(" first store is "+firststore);
					}
					catch (Exception e) {
						// TODO: handle exception
						driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_hiddenStoreAllocation\"]")).click();
						Thread.sleep(3000);
						String firststore=driver.findElement(By.xpath("//*[contains(@id,'divStoreDetails')]/table/tbody/tr/td[3]")).getText();
						System.out.println(" first store is "+firststore);
					}
					
					break;
				} // if close
			} // try close
			catch (Exception e) {
				System.out.println("Fail");
			} // catch close
		} // for close
		((JavascriptExecutor) driver).executeScript("window.open()");
		Set<String> driverids=driver.getWindowHandles();
		ArrayList<String>ids=new ArrayList<String>(driverids);
		driver.switchTo().window(ids.get(ids.size()-1));
		RMP_OrderProcess_Methods rmporder=new RMP_OrderProcess_Methods();
		rmporder.setup(Scenario_1_OrderPlacing.Ordernumber);
		// Before Order Reached to RMP
	//	HashMap<String, String>Before=new HashMap<String, String>(Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1)));
       // rmporder.Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1));
		// Verify Order status Is Updated to System Verify In RMP and Featching Store.
		String rmpcode=rmporder.SystemVerified();
		// Featching inventory After Order is reached to rmp
		HashMap<String, String>After=new HashMap<String, String>(Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1)));
		//Store Stock 
		String after=After.get(rmpcode);
		 System.out.println(after+" after stock");
		 // Storing All the Store In Array list
		 ArrayList<String>storecode=new ArrayList<String>(After.keySet());
          // Passing the stores one by one
		   for(int i=0;i<After.size();i++) {
			   String code=storecode.get(i);
			   System.out.println(rmpcode +" Assined Store");
			   // If assined store Is matched Then Stock Is Deducted or Verifying
			   if(code.equals(rmpcode)) {
				//   System.out.println(rmpcode +" Assined Store");
				   if(Before.get(code).equals(After.get(code))) {
						System.out.println("Fail TC0013452");
						CommonUtils.captureScreenshot_fail(driver,"TC001756_stock is not Diduct from Fossil india", "TC001756_stock is not Diduct from Fossil india");
					}
					else {
						System.out.println("Pass TC0013452");
						CommonUtils.captureScreenshot_pass(driver,"TC001756_stock is  Diduct from fossil inda", "TC001756_stock is  Diduct from fossil india");
					}
			   }
			   else {
				if(Before.get(code).equals(After.get(code))) {
					System.out.println("Pass TC0013452");
					CommonUtils.captureScreenshot_pass(driver,"TC001756_stock is not Diduct from store", "TC001756_stock is not Diduct from store");
				}
				else {
					System.out.println("Fail TC0013452");
					CommonUtils.captureScreenshot_fail(driver,"TC001756_stock is  Diduct from store", "TC001756_stock is  Diduct from store");
				}
			}
		   }
		/* rmporder.SystemVerified();
		 rmporder.Reject();
		 Thread.sleep(5000);
		 rmporder.RejectedByStore();
		 String rmpcodeafter=rmporder.SystemVerified();*/
		 
		 
		
		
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
		CommonUtils.scroll_down(driver);
		return inventory;
	}
	
	
	//@Test
	public void inventorycheck() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		RMP_OrderProcess_Methods rmporder=new RMP_OrderProcess_Methods();
		rmporder.setup(Scenario_1_OrderPlacing.Ordernumber);
        rmporder.Inventorycheck(CommonUtils.getExcelData(3, 2, sheet1));
	}
	


}
