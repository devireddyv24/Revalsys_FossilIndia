package RMP.TS_03;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import Excels.Excels;
import elements.BrownTape_elements;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Scenario3_CourierReturn extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2+"Scenario 3.csv";
	public String OMSURL = baseUrl +"ViewPartnerOrders";
	public String CourierReturn="COURIER RETURN";
	public WebDriverWait wait;
	public String partnerordernumber = "1642439307585";
	public String CourierName = "Ecom Express";
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";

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
		CommonUtils.ModuleName="TS_03//Scenario3_CourierReturn";
		CommonUtils.Reports("TS_03//Scenario3_CourierReturn.html", "RMP_Regression_Scenarios");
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
			CommonUtils.captureScreenshot_pass(driver, "Courier_Return Process", "Courier Return process activated");
			System.out.println("Courier Return process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Courier_Return Process", "Courier Return process is already activated");
			System.out.println("Courier Return process is already activated");
		}
		CommonUtils.Thread_Sleep(3);
		elements.Save_PP_btn.click();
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
					CommonUtils.captureScreenshot_pass(driver, "Courier_Return"+i, "Order status updated to Courier Return");
					System.out.println("Pass-Order status updated to Courier Return");
					break;
				}}
			catch(Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Courier_Return"+i, "Order status not updated to Courier Return");
				System.out.println("Fail-Order status not updated to Courier Return");
			}}
	}
	
	@Test(priority = 2)
	public void Background_colour_of_Order() throws Exception{
		String bgColor = elements.Order_Background.getCssValue("background-color");
		System.out.println("Background color is: " + bgColor);
			if (bgColor.equalsIgnoreCase("rgba(255, 115, 118, 1)")) {
				CommonUtils.captureScreenshot_pass(driver, "Background_colour_of_Order", "Order is displaying in Red colour as manifest not uploaded");
				System.out.println("Pass-Order is displaying in Red colour as manifest not uploaded");
			}
	else {
			CommonUtils.captureScreenshot_fail(driver, "", "Order is not displaying in Red colour as manifest not uploaded");
			System.out.println("Fail-Order is not displaying in Red colour as manifest not uploaded");
		}
		
	}


}
