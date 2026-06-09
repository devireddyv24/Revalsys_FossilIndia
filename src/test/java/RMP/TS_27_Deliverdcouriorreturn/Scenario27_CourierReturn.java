package TS_27_Deliverdcouriorreturn;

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

public class Scenario27_CourierReturn extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2+"Scenario 3.csv";
	public String OMSURL = baseUrl +"ViewPartnerOrders";
	public String CourierReturn="COURIER RETURN";
	public WebDriverWait wait;
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";
	public String partnerordernumber = "1642439307585";
	public String CourierName = "Ecom Express";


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
		CommonUtils.ModuleName="TS_27_Deliverd//ScenarioTS_27_CourierReturn";
		CommonUtils.Reports("TS_27Deliverd//Scenario4_CourierReturn.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 7)
	public void Return_BT() throws Exception{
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
		CommonUtils.Thread_Sleep(4);
		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if (elements.shipped_checkbox.isSelected()) {
			elements.shipped_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Shipped Process", "Shipped process deactivated");
			System.out.println("Shipped process deactivated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Shipped Process", "Shipped process is already deactivated");
			System.out.println("Shipped process is already deactivated");
		}
		CommonUtils.Thread_Sleep(3);
		if (elements.delivered_checkbox.isSelected()) {
			elements.delivered_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Delivered Process", "Delivered process deactivated");
			System.out.println("Delivered process deactivated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Delivered Process", "Delivered process is already deactivated");
			System.out.println("Delivered process is already deactivated");
		}
		CommonUtils.Thread_Sleep(3);
		elements.Save_PP_btn.click();
		CommonUtils.Thread_Sleep(3);
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(3);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		CommonUtils.Thread_Sleep(3);
		partnerordernumber = elements.PartnerOrder_number.getText();
		System.out.println(partnerordernumber);
		CommonUtils.Browntape_Login();
		CommonUtils.Thread_Sleep(5);
		driver.get("https://app.browntape.com/orders/view/"+partnerordernumber+"");
		CommonUtils.Thread_Sleep(4);
	//	elements.Mark_As.click();
	//.Shipped.click();
	//	CommonUtils.Thread_Sleep(4);
	//	elements.Ok_btn.click();
	//	CommonUtils.Thread_Sleep(5);
	//	if(elements.Shipped_BT.isDisplayed()) {
	//		CommonUtils.captureScreenshot_pass(driver, "Shipped_BT", "Order status updated to shipped in BT");
		//	System.out.println("Pass-Order status updated to shipped in BT");
		//}
		//else {
		//	CommonUtils.captureScreenshot_fail(driver, "Shipped_BT", "Order status not updated to shipped in BT");
		//	System.out.println("Fail-Order status not updated to shipped in BT");
		//}
		
	//	CommonUtils.Thread_Sleep(5);
	//	elements.Mark_As.click();
		//elements.Delivered.click();
		//CommonUtils.Thread_Sleep(4);
		//elements.Ok_btn.click();
		//CommonUtils.Thread_Sleep(5);
		//if (elements.Delivered_BT.isDisplayed()) {
		//	CommonUtils.captureScreenshot_pass(driver, "Delivered_BT", "Order is Updated to Delivered in BT");
		//	System.out.println("Pass-Order is Updated to Delivered in BT");
		//} else {
		//	CommonUtils.captureScreenshot_fail(driver, "Delivered_BT", "Order is not Updated to Delivered in BT");
		//	System.out.println("Fail-Order is not Updated to Delivered in BT");
		//}
		
		CommonUtils.Thread_Sleep(5);
		elements.Add_A_Returns.click();
		ArrayList<String> tabs2 = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(tabs2.get(1));
		String url = driver.getCurrentUrl();
		System.out.println(url);
		((JavascriptExecutor) driver).executeScript("window.focus();");
		CommonUtils.Thread_Sleep(5);
		// partner order number
		elements.order_no.sendKeys(partnerordernumber);
		CommonUtils.Thread_Sleep(5);
		Actions a=new Actions(driver);
		try {
			a.click(elements.Product_Checkbox).build().perform();
			CommonUtils.Thread_Sleep(2);
			a.click(elements.Product_Checkbox).build().perform();
			CommonUtils.Thread_Sleep(2);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		
		CommonUtils.Thread_Sleep(3);
		Select sc=new Select(elements.resontype);
		sc.selectByVisibleText("Courier Return");
		
		CommonUtils.Thread_Sleep(4);
		String qty = elements.Quantity.getText();
		System.out.println(qty);
		CommonUtils.Thread_Sleep(5);
		a.sendKeys(Keys.TAB).build().perform();
         Thread.sleep(3000);
		elements.Expected_Quantity.sendKeys(qty);    // update here how many products you wants to do partial.
		CommonUtils.Thread_Sleep(3);
		elements.Return_Reason.click();
		CommonUtils.Thread_Sleep(3);
		elements.Courier_Name.sendKeys(CourierName);
		elements.AWB_NumberReturn.sendKeys(CommonUtils.getrandomString());
		CommonUtils.Thread_Sleep(3);
		elements.Create_Return_Btn.click();
		CommonUtils.Thread_Sleep(3);		
		if(elements.Return_Initiated_BT.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "ReturnInitiated_BT", "Order status updated to Return Initiated in BT");
			System.out.println("Pass-Order status updated to Return Initiated in BT");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "ReturnInitiated_BT", "Order status not updated to Return Initiated in BT");
			System.out.println("Fail-Order status not updated to Return Initiated in BT");
		}
	}
	

	@Test(priority = 1)
	public void Courier_Return() throws Exception{
		OrderNumber="695-nyk-901680";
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


}
