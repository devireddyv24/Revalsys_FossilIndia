package TS_28_Partial_return;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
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

public class Scenario28_ReturnInitiated extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2+"Scenario 5.csv";
	public String OMSURL = baseUrl +"ViewPartnerOrders";
	public String ReturnInitiated="RETURN INITIATED";
	public WebDriverWait wait;
	public String partnerordernumber;
	public String CourierName = "Ecom Express";
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";


	/*
	 * Before running this script execute Scenario2_OrderPlace script
	Check placing order from browntape with 2 product and upload manifest and check order status updating to Shipped or not and update to delivered

	 */
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		ReturnFromBT rbt=new ReturnFromBT();
		rbt.setup();
		rbt.Return_BT(2);
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_05//Scenario5_ReturnInitiated";
		CommonUtils.Reports("TS_05//Scenario5_ReturnInitiated.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}

	@Test(priority = 1)
	public void Return_Initiated() throws Exception{
		
		
		CommonUtils.Thread_Sleep(4);
		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if (!elements.RTO_Initiated_checkbox.isSelected()) {
			elements.RTO_Initiated_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Return_Initiated Process", "Return Initiated process activated");
			System.out.println("Return Initiated process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Return_Initiated Process", "Return Initiated process is already activated");
			System.out.println("Return Initiated process is already activated");
		}
		CommonUtils.Thread_Sleep(3);
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(5);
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

		OrderNumber="183-RMS-151";
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for(int i = 1; i<=10; i++) {
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(5);
			String Return_Initiated = elements.Status.getText();
			System.out.println(Return_Initiated);
			try {
				if (Return_Initiated.contains(ReturnInitiated)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Return_Initiated"+i, "Order status updated to Return Initiated");
					System.out.println("Pass-Order status updated to Return Initiated");
					break;
				}}
			catch(Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Return_Initiated"+i, "Order status not updated to Return Initiated");
				System.out.println("Fail-Order status not updated to Return Initiated");
			}}
	}


	@Test(priority = 2)
	public void Background_colour_of_Order() throws Exception{
		String bgColor = elements.Order_Background.getCssValue("background-color");
		System.out.println("Background color is: " + bgColor);
		try {
			if (bgColor.equalsIgnoreCase("rgba(255, 115, 118, 1)")) {
				CommonUtils.captureScreenshot_pass(driver, "Background_colour_of_Order", "Order is displaying in Red colour as manifest not uploaded");
				System.out.println("Pass-Order is displaying in Red colour as manifest not uploaded");
			}}
		catch (Exception e) {
			CommonUtils.captureScreenshot_fail(driver, "", "Order is not displaying in Red colour as manifest not uploaded");
			System.out.println("Fail-Order is not displaying in Red colour as manifest not uploaded");
		}
		
	}
}
