package CommonMethods;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.mongodb.selector.ServerAddressSelector;

import Excels.Excels;
import elements.BrownTape_elements;
import jxl.Sheet;
import jxl.read.biff.BiffException;
import utils.CommonUtils;


public class RMP_OrderProcess_Methods extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath10+"Scenario 1.csv";
	public String PackingImageFile = Excels.filepath10 + "FTW40531_7.jpg";
	public String PackingVideoFile = Excels.filepath10 + "sample-1080P.mp4";
	public String OMSURL = rmpBaseurl +"ViewPartnerOrders";
	public String SystemVerified="SYSTEM VERIFIED";
	public String OrderAccepted = "ORDER ACCEPTED";
	public String PickConfirmed = "PICK CONFIRMED";
	public String PackandMarkRTD="PACK AND MARK RTD";
	public String PackedandReadytoShip = "PACKED AND READY TO SHIP";
	public String ManiifestPending = "MANIFEST PENDING";
	public String Ready_For_Dispatch="READY FOR DISPATCH";
	public WebDriverWait wait;
	public String partnerordernumber;
	public int cellValue;
	public Integer quantity;
	public Integer item_discount_value;
	public Integer order_total_amount;
	public String Marketplace_Discount;
	public String Total_Order_Amount;
	private String RejectedByStore ="REJECTED BY STORE";

	/*

	Scenario:  Check placing order from browntape with single product till delivered status


	 */
	@BeforeClass
	public void setup(String OrderNumber) throws BiffException, InterruptedException, IOException, AWTException, Exception {
		this.OrderNumber=OrderNumber;
		//driver = getDriver();
		//driver.manage().window().maximize();
		//driver.get(baseUrl);
	//	CommonUtils.Thread_Sleep(3);
		try {
		CommonUtils.AdminLoginSite();
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		//CommonUtils.ModuleName="TS_01//Scenario1_ReadyToDispatch";
	//	CommonUtils.Reports("TS_01//Scenario1_ReadyToDispatch.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 1)
	public String SystemVerified() throws Exception {
	//	elements.site_activity.click();
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
	//	elements.Orders.click();
		CommonUtils.Thread_Sleep(3);

		int rowNumber = 1; // Row number (0-based index)
		int columnNumber = 0; // Column number (0-based index)


/*		try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
			String[] row;
			int currentRow = 0;
			while ((row = reader.readNext()) != null) {
				if (currentRow == rowNumber) {
					if (row.length > columnNumber) {
						OrderNumber = row[columnNumber];
						System.out.println("Order Number: " + OrderNumber);
						break; // Found the cell, no need to continue
					} else {
						System.out.println("Column number " + columnNumber + " is out of bounds for row " + rowNumber);
						break;
					}
				}
				currentRow++;
			}
		} catch (IOException | CsvException e) {
			e.printStackTrace();
		}*/

	//	OrderNumber ="FIM6793875142";
		// System Verified to Order Accepted
		for(int i=1;i<=2;i++) {
		//	CommonUtils.Thread_Sleep(10);
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(5);
			try {
				if (elements.Status.isDisplayed()) {
					break;
				}}
			catch(Exception e) {
				System.out.println("Order is not reflecting");
			}}
		for(int i = 1; i<=10; i++) {
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			CommonUtils.scroll_down(driver);
			CommonUtils.Thread_Sleep(3);
			String systemverified = elements.Status.getText();
			System.out.println(systemverified);
			try {
				if (systemverified.contains(SystemVerified)) {
					CommonUtils.captureScreenshot_pass(driver, "TC001772_System Verified"+i, "TC001772_Order status updated to System Verified");
					System.out.println("Pass-Order status updated to System Verified in RMP");
					break;
				}}
			catch(Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "TC001772_System Verified"+i, "TC001772_Order status not updated to System Verified");
				System.out.println("Fail-Order status not updated to System Verified in RMP");
			}}
		
		String storecode=driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_divOrder\"]/div[1]/div/div[6]/span[6]/b")).getText();
		System.out.println(storecode+" rmp assined store");
		return  storecode;

	}
	
	//@Test(priority = 1)
		public String RejectedByStore() throws Exception {
		//	elements.site_activity.click();
			driver.get(OMSURL);
			CommonUtils.Thread_Sleep(3);
		//	elements.Orders.click();
			//CommonUtils.Thread_Sleep(3);

			int rowNumber = 1; // Row number (0-based index)
			int columnNumber = 0; // Column number (0-based index)


	/*		try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
				String[] row;
				int currentRow = 0;
				while ((row = reader.readNext()) != null) {
					if (currentRow == rowNumber) {
						if (row.length > columnNumber) {
							OrderNumber = row[columnNumber];
							System.out.println("Order Number: " + OrderNumber);
							break; // Found the cell, no need to continue
						} else {
							System.out.println("Column number " + columnNumber + " is out of bounds for row " + rowNumber);
							break;
						}
					}
					currentRow++;
				}
			} catch (IOException | CsvException e) {
				e.printStackTrace();
			}*/

		//	OrderNumber ="FIM6793875142";
			// System Verified to Order Accepted
			for(int i=1;i<=2;i++) {
				//CommonUtils.Thread_Sleep(10);
				elements.Search_txt.clear();
				elements.Search_txt.sendKeys(OrderNumber);
				elements.Start_Date.clear();
				elements.Start_Date.sendKeys(CommonUtils.time);
				elements.Search_btn.click();
				CommonUtils.Thread_Sleep(5);
				try {
					if (elements.Status.isDisplayed()) {
						break;
					}}
				catch(Exception e) {
					System.out.println("Order is not reflecting");
				}}
			for(int i = 1; i<=10; i++) {
				CommonUtils.Thread_Sleep(60);
				elements.Search_btn.click();
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scroll_down(driver);
				CommonUtils.Thread_Sleep(3);
				String systemverified = elements.Status.getText();
				System.out.println(systemverified);
				try {
					if (systemverified.contains(RejectedByStore)) {
						CommonUtils.captureScreenshot_pass(driver, "System Verified"+i, "Order status updated to System Verified");
						System.out.println("Pass-Order status updated to REJECTED BY STORE");
						break;
					}}
				catch(Exception e) {
					CommonUtils.captureScreenshot_fail(driver, "System Verified"+i, "Order status not updated to System Verified");
					System.out.println("Fail-Order status not updated to REJECTED BY STORE");
				}}
			
			String storecode=driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_divOrder\"]/div[1]/div/div[6]/span[6]/b")).getText();
			System.out.println(storecode+" rmp assined store");
			return  storecode;

		}
	
	public void Reject() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//*[text()='Edit'])")).click();
		CommonUtils.scroll_down(driver);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_btnReject\"]")).click();
		Thread.sleep(5000);
		WebElement reson=driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_ddlRejectReason\"]"));
		Select rejectreson=new Select(reson);
		rejectreson.selectByIndex(1);
		Thread.sleep(5000);
	WebElement submit=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnRejectSubmit']"));
		CommonUtils.Click(submit);
		
	}

//	@Test(priority = 2)
	public void OrderAccepted_PickConfirmed() throws Exception{
		driver.get(OMSURL);
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(5);
		CommonUtils.Thread_Sleep(2);
		elements.Edit.click();
		CommonUtils.Thread_Sleep(4);
		CommonUtils.scrollTOElement(elements.Status_Accept, driver);
		elements.Status_Accept.click();
		CommonUtils.captureScreenshot_pass(driver, "OrderAccepted_TC001773", "Order status updated to Order Accepted_TC001773");
		
		try {
		CommonUtils.Thread_Sleep(6);
		wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
		elements.Close_icon.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);
		String orderaccepted = elements.Status.getText();
		System.out.println(orderaccepted);
		if(orderaccepted.contains(OrderAccepted)) {
			CommonUtils.captureScreenshot_pass(driver, "OrderAccepted_TC001773", "Order status updated to Order Accepted_TC001773");
			System.out.println("Pass-Order status updated to Order Accepted");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "OrderAccepted_TC001773", "Order status not updated to Order Accepted_TC001773");
			System.out.println("Fail-Order status not updated to Order Accepted");
		}
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println(" status is updated");
		}

	driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String pickconfirmed = elements.Status.getText();
			System.out.println(pickconfirmed);
			try {
				if(pickconfirmed.contains(PickConfirmed)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "PickConfirmed_TC001773 "+i, "TC001773_Order status updated to Pick Confirmed");
					System.out.println("Pass-Order status updated to Pick Confirmed");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "TC001773_PickConfirmed"+i, "TC001773_Order status not updated to Pick Confirmed");
				System.out.println("Pass-Order status not updated to Pick Confirmed");
			}
		}
	}	


//	@Test(priority = 3)
	public void PackandMarkRTD() throws Exception {	
		driver.get(OMSURL);
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String packandmarkRTD = elements.Status.getText();
			System.out.println(packandmarkRTD);
			try {
				if(packandmarkRTD.contains(PackandMarkRTD)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "TC001772_PackandMarkRTD"+i, "TC001772_Order status updated to Pack and Mark RTD TC001782");
					System.out.println("Pass-Order status updated to  Pack and Mark RTD");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "TC001772_PackandMarkRTD"+i, "Order status not updated to Pack and Mark RTD  TC001782");
				System.out.println("Pass-Order status not updated to Pack and Mark RTD");
			}
		}
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
		CommonUtils.Thread_Sleep(4);
		CommonUtils.scrolldown(1000);
		CommonUtils.Thread_Sleep(4);

		List<WebElement> PackingImageFields = driver.findElements(By.xpath("//*[@class='viewpage-tbl']/tbody/tr"));
		int NumberofPackingImagefields = PackingImageFields.size();
		System.out.println(NumberofPackingImagefields);

		for(int i=1; i<=NumberofPackingImagefields; i++) {
			WebElement PackingImageField = driver.findElement(By.xpath("//*[@class='viewpage-tbl']/tbody/tr["+i+"]/td/div[1]/div[2]/div[2]/div/div[1]/div/input"));
			PackingImageField.sendKeys(PackingImageFile);
			WebElement Submitbtn = driver.findElement(By.xpath("//*[@class='viewpage-tbl']/tbody/tr["+i+"]/td/div[1]/div[2]/div[2]/div/div[2]/a"));
			Submitbtn.click();
		}
		CommonUtils.Thread_Sleep(3);
		elements.Packingvideofile.sendKeys(PackingVideoFile);
		elements.Submit.click();
		CommonUtils.Thread_Sleep(3);
		CommonUtils.captureScreenshot_pass(driver, "Packed and Ready to Ship", "Order status updated to Packed and Ready to Ship");
		try {
		CommonUtils.Thread_Sleep(3);
		wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
		elements.Close_icon.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(3);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		String packedandreadytoship = elements.Status.getText();
		System.out.println(packedandreadytoship);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);
		if(packedandreadytoship.contains(PackedandReadytoShip)) {
			CommonUtils.captureScreenshot_pass(driver, "Packed and Ready to Ship", "Order status updated to Packed and Ready to Ship");
			System.out.println("Pass-Order status updated to Packed and Ready to Ship");
		}	else {
			CommonUtils.captureScreenshot_fail(driver, "Packed and Ready to Ship", "Order status not updated to Packed and Ready to Ship");
			System.out.println("Fail-Order status not updated to Packed and Ready to Ship");
		}
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("faill at pack and marrtd");
		}
		ManifestPending();
	//	ReadyForDispatch();
	}

	//@Test(priority = 4)
	public void ManifestPending() throws Exception {
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(3);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String manifestpending = elements.Status.getText();
			System.out.println(manifestpending);
			try {
				if(manifestpending.contains(ManiifestPending)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Manifest Pending"+i, "Order status updated to Manifest Pending");
					System.out.println("Pass-Order status updated to Manifest Pending");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Manifest Pending"+i, "Order status not updated to Manifest Pending");
				System.out.println("Pass-Order status not updated to Manifest Pending");
			}
		}
	}

	//@Test(priority = 5)
	public void ReadyForDispatch() throws Exception{
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		//Ready To Dispatch
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(30);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String readyfordispatch = elements.Status.getText();
			System.out.println(readyfordispatch);
			try {
				if(readyfordispatch.contains(Ready_For_Dispatch)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "TC001786_Ready for Dispatch"+i, "TC001786_Order status updated to Ready for Dispatch");
					System.out.println("Pass-Order status updated to Ready for Dispatch");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "TC001786_Ready for Dispatch"+i, "TC001786_Order status not updated to Ready for Dispatch");
				System.out.println("fail-Order status not updated to Ready for Dispatch");
			}
		}
	}
	
/*	@Test(priority = 6)
	public void ValidateAmount() throws Exception{
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		
		int rowNumber = 1; // Row number (0-based index)
        int col1 = 27; // Column number (0-based index)
        int col2 = 29; // Column number (0-based index)
        int col3 = 32; // Column number (0-based index)

        quantity = null;
        item_discount_value = null;
        order_total_amount = null;

       

        // Print the values
        if (quantity != null) {
            System.out.println("QTY: " + quantity);
        }
        if (item_discount_value != null) {
            System.out.println("Item discount value: " + item_discount_value);
        }
        if (order_total_amount != null) {
            System.out.println("Total Order Amount: " + order_total_amount);
        }
        
        Integer Marketplace_discount = quantity*item_discount_value;
        Marketplace_Discount = Integer.toString(Marketplace_discount);
        System.out.println(Marketplace_Discount);
		
        Integer Total_order_amount = order_total_amount - Marketplace_discount;
        Total_Order_Amount = Integer.toString(Total_order_amount);
		System.out.println(Total_Order_Amount);
		
		String TotalOrderAmount = CommonUtils.ReplacingChar(elements.Total_Order_Amt);
		System.out.println(TotalOrderAmount);
		
		String Marketplacediscount = CommonUtils.ReplacingChars(elements.Marketplace_discount);
		System.out.println(Marketplacediscount);
		
			if(Total_Order_Amount.equals(TotalOrderAmount)) {
				CommonUtils.captureScreenshot_pass(driver, "TotalOrderAmount", "Total order amount is displaying correctly in OMS");
				System.out.println("Pass-Total order amount is displaying correctly in OMS");
			}
			else {
			CommonUtils.captureScreenshot_fail(driver, "TotalOrderAmount", "Total order amount is not displaying correctly in OMS");
			System.out.println("Fail-Total order amount is not displaying correctly in OMS");
		}
		
			if(Marketplace_Discount.equals(Marketplacediscount)) {
				CommonUtils.captureScreenshot_pass(driver, "Marketplacediscount", "Marketplace discount is displaying correctly in OMS");
				System.out.println("Pass-Marketplace discount is displaying correctly in OMS");
			}
			else {
			CommonUtils.captureScreenshot_fail(driver, "Marketplacediscount", "Marketplace discount is not displaying correctly in OMS");
			System.out.println("Fail-Marketplace discount is not displaying correctly in OMS");
		}
		
	}
	
	@Test(priority = 7)
	public void Shipped_BT() throws Exception{
		CommonUtils.Thread_Sleep(4);
		partnerordernumber = elements.PartnerOrder_number.getText();
		System.out.println(partnerordernumber);
		CommonUtils.Browntape_Login();
		CommonUtils.Thread_Sleep(5);
		driver.get("https://app.browntape.com/orders/view/"+partnerordernumber+"");
		CommonUtils.Thread_Sleep(4);
		elements.Mark_As.click();
		elements.Shipped.click();
		CommonUtils.Thread_Sleep(4);
		elements.Ok_btn.click();
		CommonUtils.Thread_Sleep(5);
		if(elements.Shipped_BT.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "Shipped_BT", "Order status updated to shipped in BT");
			System.out.println("Pass-Order status updated to shipped in BT");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Shipped_BT", "Order status not updated to shipped in BT");
			System.out.println("Fail-Order status not updated to shipped in BT");
		}
	}*/
	
	@Test
	
	public void stock() throws InterruptedException {
		Inventorycheck("LE1157");
	}
	
	public HashMap<String,String> Inventorycheck(String productcode) throws InterruptedException {
		driver.get(rmpBaseurl + "/ViewInventoryDisplayReport");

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
	@AfterClass
	public void tearDown() {
			driver.quit();
	}
}
