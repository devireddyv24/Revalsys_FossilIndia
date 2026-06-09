package TS_24;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import BaseSetup.BaseSetup;
import Excels.Excels;
import Utils.CommonUtils;
import elements.BrownTape_elements;
import jxl.Sheet;
import jxl.read.biff.BiffException;


public class Scenario8_SystemVerified_Cancel_BT extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2+"Scenario 8.csv";
	public String PackingImageFile = Excels.filepath5 + "FTW40531_7.jpg";
	public String PackingVideoFile = Excels.filepath5 + "sample-1080P.mp4";
	public String Manifest=Excels.filepath2+"Manifest.pdf";
	public String OMSURL = baseUrl +"ViewPartnerOrders";
	public String SystemVerified="SYSTEM VERIFIED";
	public String OrderAccepted = "ORDER ACCEPTED";
	public String PickConfirmed = "PICK CONFIRMED";
	public String PackandMarkRTD="PACK AND MARK RTD";
	public String PackedandReadytoShip = "PACKED AND READY TO SHIP";
	public String ManiifestPending = "MANIFEST PENDING";
	public String Ready_For_Dispatch="READY FOR DISPATCH";
	public WebDriverWait wait;
	public int cellValue;
	public Integer quantity;
	public Integer item_discount_value;
	public Integer order_total_amount;
	public String Marketplace_Discount;
	public String Total_Order_Amount;
	public String partnerordernumber;

	/*

	Scenario:  Check placing order from browntape with single product and with shipping charges till delivered status

	2) Change order_No before running the script

	 */
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_08//Scenario8_SystemVerified_Cancel_BT";
		CommonUtils.Reports("TS_08//Scenario8_SystemVerified_Cancel_BT.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 1)
	public void SystemVerified() throws Exception {
		elements.site_activity.click();
		CommonUtils.Thread_Sleep(3);
		elements.Orders.click();
		CommonUtils.Thread_Sleep(3);

		int rowNumber = 1; // Row number (0-based index)
		int columnNumber = 0; // Column number (0-based index)


	/*	try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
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
		}  */
		
		OrderNumber="696-Tnyk-901675";

		// System Verified to Order Accepted
		for(int i=1;i<=2;i++) {
			//CommonUtils.Thread_Sleep(200);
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
					CommonUtils.captureScreenshot_pass(driver, "System Verified"+i, "Order status updated to System Verified");
					System.out.println("Pass-Order status updated to System Verified");
					break;
				}
			 }
			catch(Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "System Verified"+i, "Order status not updated to System Verified");
				System.out.println("Fail-Order status not updated to System Verified");
			}
		}
	}
	@Test(priority = 2)
	public void Order_Cancelled() throws IOException {
		elements.Edit.click();
		CommonUtils.Thread_Sleep(4);
		partnerordernumber = elements.PartnerOrder_number.getText();
		System.out.println(partnerordernumber);
		CommonUtils.Browntape_Login();
		CommonUtils.Thread_Sleep(5);
		driver.get("https://app.browntape.com/orders/view/"+partnerordernumber+"");
		
		List<WebElement> Numberofproducts=driver.findElements(By.xpath("(//*[@type='checkbox'][@class='orderItemChecker'])"));
		int size=Numberofproducts.size()/2;
		for(int i=0;i<size;i++) {
			Numberofproducts.get(i).click();
			System.out.println(" i value is "+i);
		}
		
		CommonUtils.Thread_Sleep(4);
		elements.Mark_As.click();
		elements.Cancelled.click();
		CommonUtils.Thread_Sleep(4);
		elements.Ok_btn.click();
		CommonUtils.Thread_Sleep(5);
		if(elements.Cancelled_BT.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "Cancelled_BT", "Order status updated to Cancelled in BT");
			System.out.println("Pass-Order status updated to Cancelled in BT");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Cancelled_BT", "Order status not updated to Cancelled in BT");
			System.out.println("Fail-Order status not updated to Cancelled in BT");
		}
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
