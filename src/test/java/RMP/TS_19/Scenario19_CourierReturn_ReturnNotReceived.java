package TS_19;

import static org.testng.Assert.assertTrue;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import BaseSetup.BaseSetup;
import Excels.Excels;
import Utils.CommonUtils;
import elements.BrownTape_elements;
import jxl.read.biff.BiffException;

public class Scenario19_CourierReturn_ReturnNotReceived extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2+"Scenario 19.csv";
	public String PackingImageFile = Excels.filepath5 + "FTW40531_7.jpg";
	public String PackingVideoFile = Excels.filepath5 + "sample-1080P.mp4";
	public String OMSURL = baseUrl +"ViewPartnerOrders";
	public String ReturnOrdersURL = baseUrl +"ViewReturnOrders";
	public String CourierReturn="COURIER RETURN";
	public String CourierReturnGenerated="COURIER RETURN GENERATED";
	public String ReturnNotReceived = "RETURN NOT RECEIVED";
	public static String ReturnReceived = "RETURN RECEIVED";
	public static String ReturnQCOk = "RETURN QC OK";
	public static String ReturnQCOk_PosComplete = "RETURN QC OK-POS RETURN COMPLETE";
	public WebDriverWait wait;
	public String partnerordernumber;
	public String CourierName = "Ecom Express";
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";
	public String Dispute_image1 = "D:/Automation Scripts/RMP_Regression_Scenarios/TestData/Image and Videos Files/FTW40531_3.jpg";
	public String Dispute_image2 = "D:/Automation Scripts/RMP_Regression_Scenarios/TestData/Image and Videos Files/FTW40531_3.png";
	public String Dispute_image3 = "D:/Automation Scripts/RMP_Regression_Scenarios/TestData/Image and Videos Files/FTW40531_7.png";
	public String Dispute_image4 = "D:/Automation Scripts/RMP_Regression_Scenarios/TestData/Image and Videos Files/FTW40531_7.jpg";


	/*
	 * Before running this script execute Scenario2_OrderPlace script
	Check placing order from browntape with 2 product and upload manifest and check order status updating to Shipped or not and update to delivered

	 */
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_19//Scenario19_CourierReturn_ReturnNotReceived";
		CommonUtils.Reports("TS_19//Scenario19_CourierReturn_ReturnNotReceived.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}

	@Test(priority = 1)
	public void Courier_Return() throws Exception{
		CommonUtils.Thread_Sleep(4);
		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if (!elements.Courier_return_checkbox.isSelected()) {
			elements.Courier_return_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Courier Return Process", "Courier Return process activated");
			System.out.println("Courier Return process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Courier Return Process", "Courier Return process is already activated");
			System.out.println("Courier Return process is already activated");
		}
		CommonUtils.Thread_Sleep(3);
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(5);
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

		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for(int i = 1; i<=10; i++) {
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(5);
			String Courier_Return = elements.Status.getText();
			System.out.println(Courier_Return);
			try {
				if (Courier_Return.contains(CourierReturn)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Courier_Return"+i, "Order status updated to Courier_Return");
					System.out.println("Pass-Order status updated to Courier_Return");
					break;
				}}
			catch(Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Courier_Return"+i, "Order status not updated to Courier_Return");
				System.out.println("Fail-Order status not updated to Courier_Return");
			}}
	}

	@Test(priority = 2)
	public void Return_Not_Received() throws Exception{
		driver.get(ReturnOrdersURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(60);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(5);
		String Courier_Return = elements.Status.getText();
		System.out.println(Courier_Return);
		try {
			if (Courier_Return.contains(CourierReturnGenerated)) {
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scroll_down(driver);
				CommonUtils.Thread_Sleep(3);
				CommonUtils.captureScreenshot_pass(driver, "Courier_Return_Returns", "Return Order status updated to Courier_Return");
				System.out.println("Pass-Return Order status updated to Courier_Return");
			}}
		catch(Exception e) {
			CommonUtils.captureScreenshot_fail(driver, "Courier_Return_Returns", "Return Order status not updated to Courier_Return");
			System.out.println("Fail-Return Order status not updated to Courier_Return");
		}

		CommonUtils.Thread_Sleep(3);
		elements.Edit_Return_Order.click();
		CommonUtils.Thread_Sleep(5);
		try {
			if(elements.Return_Not_Received_btn.isDisplayed()) {
				elements.Return_Not_Received_btn.click();
				CommonUtils.Thread_Sleep(3);
				elements.Comments_ReturnNotReceived.sendKeys(OrderNumber);
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scrollTOElement(elements.Comments_ReturnNotReceived, driver);
				CommonUtils.Thread_Sleep(3);
				elements.Return_Yes.click();
				CommonUtils.Thread_Sleep(3);
			}}
		catch (Exception e) {
			System.out.println("Return Not Received button is not displaying");
		}

		driver.get(ReturnOrdersURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(60);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(5);
		String Return_Not_Received = elements.Status.getText();
		System.out.println(Return_Not_Received);
		if(Return_Not_Received.contains(ReturnNotReceived)) {
			CommonUtils.captureScreenshot_pass(driver, "Return Not Received", "Return order status is updated to Return Not Received");
			System.out.println("Pass-Return order status is updated to Return Not Received");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Return Not Received", "Return order status is not updated to Return Not Received");
			System.out.println("Fail-Return order status is not updated to Return Not Received");
		}

	}

	@Test(priority = 3)
	public void Return_Received() throws Exception {
		driver.get(ReturnOrdersURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(4);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		elements.Edit_Return_Order.click(); // click on edit
		Thread.sleep(3000);

		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);

		elements.Return_Received_btn.click();
		Thread.sleep(3000);

		elements.Unpacking_video_btn.sendKeys(PackingVideoFile);
		CommonUtils.Thread_Sleep(2);
		elements.Comments_ReturnNotReceived.sendKeys(OrderNumber);
		elements.Return_Yes.click(); // click on Save
		Thread.sleep(10000);

		driver.get(ReturnOrdersURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(5);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(5);
		String Return_Received = elements.Status.getText();
		System.out.println(Return_Received);
		if(Return_Received.contains(ReturnReceived)) {
			CommonUtils.captureScreenshot_pass(driver, "Return Received", "Return order status is updated to Return Received");
			System.out.println("Pass-Return order status is updated to Return Received");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Return Received", "Return order status is not updated to Return Received");
			System.out.println("Fail-Return order status is not updated to Return Not Received");
		}
	}

	@Test(priority = 4)
	public void Return_QC_Ok() throws Exception{
		driver.get(ReturnOrdersURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(4);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		elements.Edit_Return_Order.click(); // click on editd
		Thread.sleep(3000);
		// Scroll down

		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);

		List<WebElement> Items = driver.findElements(By.xpath("(//*[@class='viewpage-tbl'])/tbody/tr"));
		int NumberofItems = Items.size();
		System.out.println(NumberofItems);

		for(int i=1; i<=NumberofItems; i++) {
			WebElement ReturnQCOkbtn = driver.findElement(By.xpath("(//*[@class='viewpage-tbl'])/tbody/tr["+i+"]/td/div[1]/div[3]/div/a[1]"));
			ReturnQCOkbtn.click();
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtReturnQcComments']")).sendKeys(OrderNumber);// enter
			// Coments
			Thread.sleep(3000);

			elements.ImageofReceivedproduct.sendKeys(PackingImageFile);
			CommonUtils.Thread_Sleep(2);
			elements.QCOK_Yes_btn.click(); // click on Save
			Thread.sleep(5000);
		}

		driver.get(ReturnOrdersURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(4);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		String Return_QC_Ok = elements.Status.getText();
		System.out.println(Return_QC_Ok);
		try {
			if (Return_QC_Ok.contains(ReturnQCOk)) {
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scroll_down(driver);
				CommonUtils.Thread_Sleep(3);
				CommonUtils.captureScreenshot_pass(driver, "ReturnQCOk", "Return Order status updated to ReturnQCOk");
				System.out.println("Pass-Return Order status updated to ReturnQCOk");
			}}
		catch(Exception e) {
			CommonUtils.captureScreenshot_fail(driver, "ReturnQCOk", "Return Order status not updated to ReturnQCOk");
			System.out.println("Fail-Return Order status not updated to ReturnQCOk");
		}

	}

	@Test(priority = 5)
	public void Return_QC_Ok_POS_Return_Complete() throws Exception{
		driver.get(ReturnOrdersURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(4);
		for(int i = 0; i<=5; i++) {
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String Return_QC_Ok_complete = elements.Status.getText();
			System.out.println(Return_QC_Ok_complete);
			try {
				if (Return_QC_Ok_complete.contains(ReturnQCOk_PosComplete)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "ReturnQCOk_PosComplete", "Return Order status updated to Return qc ok-pos return complete");
					System.out.println("Pass-Return Order status updated to Return qc ok-pos return complete");
				}}
			catch(Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "ReturnQCOk_PosComplete", "Return Order status not updated to Return qc ok-pos return complete");
				System.out.println("Fail-Return Order status not updated to Return qc ok-pos return complete");
			}
		}
	}
}
