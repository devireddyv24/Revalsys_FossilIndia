package TS_15;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import BaseSetup.BaseSetup;
import Excels.Excels;
import Utils.CommonUtils;
import elements.BrownTape_elements;
import elements.BrownTape_elements1;
import jxl.Sheet;
import jxl.read.biff.BiffException;

public class Scenario15__Shipped extends BaseSetup{
	public BrownTape_elements1 elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 15.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Shipped="FORWARD FLOW COMPLETE - SHIPPED";
	public String OMSURL = baseUrl+"ViewPartnerOrders";
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";
	public WebDriverWait wait;
	/*
	 * 
	 Scenario:  Check placing order from browntape with single product till delivered status
	*/
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_01//Scenario1_Shipped";
		CommonUtils.Reports("TS_01//Scenario1_Shipped.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements1.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	
	@Test(priority = 1)
	public void Shipped() throws Exception {
		CommonUtils.Thread_Sleep(4);
		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if (!elements.shipped_checkbox.isSelected()) {
			elements.shipped_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Shipped Process", "Shipped process activated");
			System.out.println("Shipped process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Shipped Process", "Shipped process is already activated");
			System.out.println("Shipped process is already activated");
		}
		CommonUtils.Thread_Sleep(3);
		elements.Save_PP_btn.click();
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
				
		driver.get(OMSURL);	
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for (int i = 0; i<=10; i++) {
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String shipped = elements.Status.getText();
			System.out.println(shipped);
			try {
			if(shipped.contains(Shipped)) {
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scroll_down(driver);
				CommonUtils.Thread_Sleep(3);
				CommonUtils.captureScreenshot_pass(driver, "Shipped", "Order status updated to Shipped");
				System.out.println("Pass-Order status updated to Shipped");
				break;
			}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Shipped", "Order status updated to Shipped");
				System.out.println("Fail-Order status not updated to Shipped");
			}
			
		}
	}
	
	@Test(priority = 2)
	public void Delivered_BT() throws Exception{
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
	}
	

}
