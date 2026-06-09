package TS_15;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.junit.experimental.theories.suppliers.TestedOn;
import org.openqa.selenium.By;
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

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import BaseSetup.BaseSetup;
import Excels.Excels;
import Utils.CommonUtils;
import elements.BrownTape_elements;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class Scenario15_QcNotOk_POS_ReturnComplete extends BaseSetup {
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2 + "Scenario 15.csv";
	public String PackingImageFile = Excels.filepath5 + "FTW40531_7.jpg";
	public String PackingImageFile2 = Excels.filepath5 + "FTW40531_3.jpg";
	public String PackingImageFile3 = Excels.filepath5 + "FTW40531_3.png";
	public String PackingImageFile4 = Excels.filepath5 + "FTW40531_7.jpg";
	public String PackingImageFile5 = Excels.filepath5 + "FTW40531_7.png";
	public String PackingImageFile6 = Excels.filepath5 + "FTW40531_7 - Copy.png";
	public String PackingVideoFile = Excels.filepath5 + "sample-1080P.mp4";
	public String Manifest = Excels.filepath2 + "Manifest.pdf";
    public String poddate = "11 Jul 2024";
	public String Returned = "RETURN INITIATED";
	public String ReturnedPending = "RETURN QC NOT OK-POS RETURN PENDING";
	public String ReturnREC = "RETURN RECEIVED";
	public String ReturnqcokPOS = "RETURN QC OK-POS RETURN COMPLETE";
	public WebDriverWait wait;
	public int cellValue;
	public Integer quantity;
	public Integer item_discount_value;
	public Integer order_total_amount;
	public String Marketplace_Discount;
	public String Total_Order_Amount;
	public String RETURNURL = baseUrl + "ViewReturnOrders";
	public String OMSURL = baseUrl + "ViewPartnerOrders";
	public static String ReturnReceived = "Return Received";
	public static String ReturnQCOk = "Return QC Ok";
	public static String ReturnQCNotOk = "Return QC Not Ok";

	/*
	 * 
	 * Scenario: Check placing order from browntape with single product and with
	 * shipping charges till delivered status
	 * 
	 * 2) Change order_No before running the script
	 * 
	 */
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName = "TS_15//Scenario15_QcNotOk_POS_ReturnComplete";
		CommonUtils.Reports("TS_15//Scenario15_QcNotOk_POS_ReturnComplete.html", "RMP_Regression_Scenarios");
		elements = PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}

	@Test(priority = 0)
	public void Return_Received() throws Exception {
		elements.site_activity.click();
		elements.Orders.click();
		CommonUtils.Thread_Sleep(3);

		int rowNumber = 1; // Row number (0-based index)
		int columnNumber = 0; // Column number (0-based index)

		try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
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
		}

		driver.get(RETURNURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for (int i = 0; i <= 10; i++) {
			CommonUtils.Thread_Sleep(4);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String returned = elements.Status.getText();
			System.out.println(returned);
			try {
				System.out.println("try started");
				if (returned.equals(Returned)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Return_Received", "Order status updated to Returned");
					System.out.println("Pass-Order status updated to Returned");
					break;
				}
			} catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Return_Received", "Order status updated to Returned");
				System.out.println("Fail-Order status not updated to Returned");
			}
			System.out.println("try block ended");

		}

		CommonUtils.Thread_Sleep(5);

		elements.Status.click();

		CommonUtils.Thread_Sleep(3);
		elements.Return_Edit.click();
		CommonUtils.Thread_Sleep(3);


		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);

		elements.Plus_Icon.click();// click on plus
		Thread.sleep(2000);

		Select Status = new Select(elements.Return_status);// Reason DRPDwn
		Thread.sleep(2000);
		Status.selectByVisibleText(ReturnReceived);// Select return received Status
		Thread.sleep(5000);

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']"))
				.sendKeys(OrderNumber);// enter Coments
		Thread.sleep(3000);

		elements.Unpacking_video_btn2.sendKeys(PackingVideoFile);
		CommonUtils.Thread_Sleep(2);
		elements.Save_btn.click(); // click on Save
		Thread.sleep(10000);
		elements.Yesbtn.click();
		Thread.sleep(10000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String Returnstatus = elements.Return_status2.getText();
		Returnstatus = Returnstatus.replace("STATUS: ", "");
		System.out.println(Returnstatus);

		if (Returnstatus.equalsIgnoreCase(ReturnReceived)) {
			CommonUtils.captureScreenshot_pass(driver, "Return_Received", "Order status updated to Returned Received",
					"Orderstatus Updated to Return Received");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Return_Received", "Orderstatus Not Updated to Return Received",
					"Orderstatus Not Updated to Return Received");
		}
		Return_QCNOOK();
	}

	//@Test()
	public void Return_QCNOOK() throws Exception {

		CommonUtils.Thread_Sleep(3);

		driver.get(RETURNURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for (int i = 0; i <= 10; i++) {
			CommonUtils.Thread_Sleep(4);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String returned = elements.Status.getText();
			System.out.println(returned);
			System.out.println("return qc ok start");
			try {
				if (returned.contains(ReturnREC)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Return_QCNOOK",
							"Order status updated to Returned Received");
					System.out.println("Pass-Order status updated to Returned Received");
					break;
				}
			} catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Return_QCNOOK", "Order status updated to Returned Received");
				System.out.println("Fail-Order status not updated to Returned Received");
			}

		}

		CommonUtils.Thread_Sleep(5);

		elements.Status.click();

		CommonUtils.Thread_Sleep(3);
		elements.Return_Edit.click();
		CommonUtils.Thread_Sleep(3);

	
		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		
		
		List<WebElement> Items = driver.findElements(By.xpath("(//*[@class='viewpage-tbl'])/tbody/tr"));
		int NumberofItems = Items.size();
		System.out.println(NumberofItems);
		
		
		for(int i=1; i<=NumberofItems; i++) {

			
		WebElement ReturnQCNotOkbtn = driver.findElement(By.xpath("(//*[@class='viewpage-tbl'])/tbody/tr["+i+"]/td/div[1]/div[3]/div/a[2]"));
		ReturnQCNotOkbtn.click();
		//elements.Return_QCNOTOK_btn.click();// click on QC NOT OK BUTTON
		Thread.sleep(2000);

		
		elements.calenderfield.sendKeys(CommonUtils.time);
		
		CommonUtils.Thread_Sleep(1);
		CommonUtils.selectdropdown(elements.recivedbrand, "visibleText", "Fossil");
		CommonUtils.Thread_Sleep(1);
		CommonUtils.selectdropdown(elements.typeofdispute, "index", "1");
		CommonUtils.Thread_Sleep(1);
		elements.disputecomenttextbox.sendKeys(OrderNumber);// enter
		CommonUtils.Thread_Sleep(1);
		elements.Recivedshipmentchosefile.sendKeys(PackingImageFile2 + "\n" + PackingImageFile3 + "\n" + PackingImageFile4 + "\n" + PackingImageFile5 + "\n" + PackingImageFile6); //add file path .jpg
		CommonUtils.Thread_Sleep(1);
		elements.Min4sideimagesofdisputeproduct.sendKeys(PackingImageFile2 + "\n" + PackingImageFile3 + "\n" + PackingImageFile4 + "\n" + PackingImageFile5);
		CommonUtils.Thread_Sleep(1);
		elements.imagerecivedchosefile.sendKeys(PackingImageFile2);//
		Thread.sleep(3000);

		elements.skucode.sendKeys("AR124");
		elements.MRP.sendKeys("5000");
		
		CommonUtils.Thread_Sleep(2);
		elements.clickonsubmitbuttoninreturnqcno.click(); // click on Save
		Thread.sleep(10000);
		
		}
		elements.Return_QCNOTOK_btn2.click();// click on QC NOT OK BUTTON 2ND ITEM
		Thread.sleep(2000);

		
		elements.calenderfield.sendKeys(CommonUtils.time);
		
		CommonUtils.Thread_Sleep(1);
		CommonUtils.selectdropdown(elements.recivedbrand, "visibleText", "Fossil");
		CommonUtils.Thread_Sleep(1);
		CommonUtils.selectdropdown(elements.typeofdispute, "index", "1");
		CommonUtils.Thread_Sleep(1);
		elements.disputecomenttextbox.sendKeys(OrderNumber);// enter comments
		CommonUtils.Thread_Sleep(1);
		elements.Recivedshipmentchosefile.sendKeys(PackingImageFile2,PackingImageFile3,PackingImageFile4,PackingImageFile5,PackingImageFile6);
		CommonUtils.Thread_Sleep(1);
		elements.Min4sideimagesofdisputeproduct.sendKeys(PackingImageFile2,PackingImageFile3,PackingImageFile4,PackingImageFile5);// Coments
		CommonUtils.Thread_Sleep(1);
		elements.imagerecivedchosefile.sendKeys(PackingImageFile2);//
		Thread.sleep(3000);

	
		elements.skucode.sendKeys("AR124");
		elements.MRP.sendKeys("5000");
		
		CommonUtils.Thread_Sleep(2);
		elements.clickonsubmitbuttoninreturnqcno.click(); // click on Save
		Thread.sleep(10000);

		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String Returnstatus = elements.Return_status2.getText();
		Returnstatus = Returnstatus.replace("STATUS: ", "");
		System.out.println(Returnstatus);

		if (Returnstatus.equalsIgnoreCase(ReturnQCNotOk)) {
			CommonUtils.captureScreenshot_pass(driver, "Return_QCOK", "Order status updated to Return QC Not OK",
					"Orderstatus Updated to Return QC Not OK");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Return_QCOK", "Orderstatus Not Updated to Return QC Not OK",
					"Orderstatus Not Updated to Return QC Not OK");
		}

	}
	
	

	@Test(priority = 3)
	public void RETURN_QC_OK_POS_RETURN_COMPLETE() throws Exception {
		driver.get(RETURNURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for (int i = 0; i <= 10; i++) {
			CommonUtils.Thread_Sleep(4);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String returned = elements.Status.getText();
			System.out.println(returned);
			try {
				if (returned.contains(ReturnedPending)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "RETURN_QC_OK_POS_RETURN_COMPLETE", "Order status updated to RETURN QC NOT OK-POS RETURN PENDING");
					System.out.println("Pass-Order status updated to RETURN QC NOT OK-POS RETURN PENDING");
					break;
				}
			} catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "RETURN_QC_OK_POS_RETURN_COMPLETE", "Order status updated to RETURN QC NOT OK-POS RETURN PENDING");
				System.out.println("Fail-Order status not updated to RETURN QC NOT OK-POS RETURN PENDING");
			}

		}

		CommonUtils.Thread_Sleep(5);

		elements.Status.click();

		CommonUtils.Thread_Sleep(3);
		elements.Return_Edit.click();
		CommonUtils.Thread_Sleep(3);

	

		// Scroll down
		
		

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		elements.Generateposinvoice.click();
		CommonUtils.Thread_Sleep(5);
		elements.Yesgenerateinvoice.click();
		CommonUtils.Thread_Sleep(5);
		elements.Generateposinvoice2.click();
		CommonUtils.Thread_Sleep(5);
		elements.Yesgenerateinvoice.click();
		CommonUtils.Thread_Sleep(5);
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for (int i = 0; i <= 10; i++) {
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String returned = elements.Status.getText();
			System.out.println(returned);
			String bgColor = elements.Status.getCssValue("background-color");
			System.out.println("Background color is: " + bgColor);
			try {
				if (returned.contains(ReturnqcokPOS) && bgColor.equalsIgnoreCase("rgba(0, 0, 0, 0)")) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "ReturnqcokPOS",
							"Order status updated to  RETURN QC OK-POS RETURN COMPLETE and displayed in red color");
					System.out.println("Pass-Order status updated to  RETURN QC OK-POS RETURN COMPLETE and displayed in red color");
					break;
				}
			} catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "ReturnqcokPOS",
						"Order status updated to  RETURN QC OK-POS RETURN COMPLETE and displayed in red color");
				System.out.println("Fail-Order status not updated to  RETURN QC OK-POS RETURN COMPLETE and displayed in red color");
			}

		}

	}

}
