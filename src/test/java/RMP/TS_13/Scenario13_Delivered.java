package TS_13;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.FileReader;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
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


public class Scenario13_Delivered extends BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 13.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Shipped="FORWARD FLOW COMPLETE - SHIPPED";
	public String Delivered = "FORWARD FLOW COMPLETE - DELIVERED";
	public String OMSURL = baseUrl+"ViewPartnerOrders";
	/*
	 * 
	 * 	Scenario:  Check placing order from browntape with multiple qty and with COD charges till delivered status
	    Before running this script change Order.No to latest one at the top of class
	    
	    2) Change order_No before running the script
	*/
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_13//Scenario13";
		CommonUtils.Reports("TS_13//Scenario13_Delivered.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
	}
	@Test(priority = 1)
	public void Delivered() throws Exception {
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
		
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(5);
		elements.Edit.click();
		CommonUtils.Thread_Sleep(4);
		partnerordernumber = elements.PartnerOrder_number.getText();
		System.out.println(partnerordernumber);
		CommonUtils.Browntape_Login();
		CommonUtils.Thread_Sleep(5);
		driver.get("https://app.browntape.com/orders/view/"+partnerordernumber+"");
		CommonUtils.Thread_Sleep(5);
		elements.Mark_As.click();
		elements.Delivered.click();
		CommonUtils.Thread_Sleep(4);
		elements.Ok_btn.click();
		CommonUtils.Thread_Sleep(5);
		if (elements.Delivered_BT.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "Delivered_BT", "Order is Updated to Delivered in BT");
			System.out.println("Pass-Order is Updated to Delivered in BT");
		} else {
			CommonUtils.captureScreenshot_fail(driver, "Delivered_BT", "Order is not Updated to Delivered in BT");
			System.out.println("Fail-Order is not Updated to Delivered in BT");
		}
		
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for (int i = 0; i<=10; i++) {
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String delivered = elements.Status.getText();
			System.out.println(delivered);
			try {
			if(delivered.contains(Delivered)) {
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scroll_down(driver);
				CommonUtils.Thread_Sleep(3);
				CommonUtils.captureScreenshot_pass(driver, "Delivered", "Order status updated to Delivered");
				System.out.println("Pass-Order status updated to Delivered");
				break;
			}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Delivered", "Order status updated to Delivered");
				System.out.println("Fail-Order status not updated to Delivered");
			}
			
		}
		
	}
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
