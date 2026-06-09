package TS_04;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;

import org.openqa.selenium.support.PageFactory;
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

public class Scenario4_Shipped extends BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 4.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Shipped="FORWARD FLOW COMPLETE - SHIPPED";
	public String Delivered = "FORWARD FLOW COMPLETE - DELIVERED";
	public String OMSURL = baseUrl+"ViewPartnerOrders";
	
	
	
	
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_04//Scenario4_Shipped";
		CommonUtils.Reports("TS_04//Scenario4_Shipped.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		
	}
	
	
	@Test(priority = 1)
	public void Shipped() throws Exception{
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
}
