package TS_17;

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

public class Scenario17_QcOk_POS_ReturnComplete extends BaseSetup {
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2 + "Scenario 17.csv";
	public String PackingImageFile = Excels.filepath5 + "FTW40531_7.jpg";
	public String PackingVideoFile = Excels.filepath5 + "sample-1080P.mp4";
	public String Manifest = Excels.filepath2 + "Manifest.pdf";
	public static String ReturnReceived = "Return Received";
	public String Returned = "RETURN INITIATED";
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
	public static String ReturnNotReceived = "Return Not Received";
	public static String ReturnQCOk = "Return QC Ok";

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
		CommonUtils.ModuleName = "TS_13//Scenario13_QcOk_POS_ReturnComplete";
		CommonUtils.Reports("TS_13//Scenario13_QcOk_POS_ReturnComplete.html", "RMP_Regression_Scenarios");
		elements = PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}

	@Test(priority = 1)
	public void Return_NotReceived() throws Exception {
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
				if (returned.contains(Returned)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Return_NotReceived", "Order status updated to Returned");
					System.out.println("Pass-Order status updated to Returned");
					break;
				}
			} catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Return_NotReceived", "Order status updated to Returned");
				System.out.println("Fail-Order status not updated to Returned");
			}

		}

		CommonUtils.Thread_Sleep(5);

		elements.Status.click();

		CommonUtils.Thread_Sleep(5);

		elements.Return_Edit.click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);

		elements.Plus_Icon.click();// click on plus
		Thread.sleep(2000);

		Select Status = new Select(elements.Return_status);// Reason DRPDwn
		Thread.sleep(2000);
		Status.selectByVisibleText(ReturnNotReceived);// Select return not received Status
		Thread.sleep(5000);

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']"))
				.sendKeys(OrderNumber);// enter Coments
		Thread.sleep(3000);

		
		elements.Save_btn.click(); // click on Save
		Thread.sleep(10000);

	

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String Returnstatus = elements.Return_status2.getText();
		Returnstatus = Returnstatus.replace("STATUS: ", "");
		System.out.println(Returnstatus);

		if (Returnstatus.equalsIgnoreCase(ReturnNotReceived)) {
			CommonUtils.captureScreenshot_pass(driver, "Return_NotReceived", "Order status updated to Returned Not Received",
					"Orderstatus Updated to Return Not Received");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Return_NotReceived", "Orderstatus Not Updated to Return Not Received",
					"Orderstatus Not Updated to Return Not Received");
		}
	}
	
	
	@Test(priority = 2)
	public void Return_Received() throws Exception {
		CommonUtils.Thread_Sleep(2);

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
				if (returned.contains(ReturnNotReceived)) {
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

		}

		CommonUtils.Thread_Sleep(5);

		elements.Status.click();

		CommonUtils.Thread_Sleep(5);

		elements.Return_Edit.click(); // click on edit
		Thread.sleep(3000);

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

		Thread.sleep(3000);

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
	}


	@Test(priority = 3)
	public void Return_QCOK() throws Exception {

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
			try {
				if (returned.contains(ReturnREC)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Return_QCOK",
							"Order status updated to Returned Received");
					System.out.println("Pass-Order status updated to Returned Received");
					break;
				}
			} catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Return_QCOK", "Order status updated to Returned Received");
				System.out.println("Fail-Order status not updated to Returned Received");
			}

		}

		CommonUtils.Thread_Sleep(5);

		elements.Status.click();

		CommonUtils.Thread_Sleep(5);

		elements.Return_Edit.click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);

		elements.Return_QCOK_btn.click();// click on QC OK BUTTON
		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtReturnQcComments']")).sendKeys(OrderNumber);// enter
																														// Coments
		Thread.sleep(3000);

		elements.ImageofReceivedproduct.sendKeys(PackingImageFile);
		CommonUtils.Thread_Sleep(2);
		elements.QCOK_Yes_btn.click(); // click on Save
		Thread.sleep(10000);

		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		String Returnstatus = elements.Return_status2.getText();
		Returnstatus = Returnstatus.replace("STATUS: ", "");
		System.out.println(Returnstatus);

		if (Returnstatus.equalsIgnoreCase(ReturnQCOk)) {
			CommonUtils.captureScreenshot_pass(driver, "Return_QCOK", "Order status updated to Return QC OK",
					"Orderstatus Updated to Return QC OK");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Return_QCOK", "Orderstatus Not Updated to Return QC OK",
					"Orderstatus Not Updated to Return QC OK");
		}

	}

	@Test(priority = 4)
	public void RETURN_QC_OK_POS_RETURN_COMPLETE() throws Exception {
		driver.get(OMSURL);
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
