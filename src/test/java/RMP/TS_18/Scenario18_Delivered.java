package TS_18;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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
import jxl.read.biff.BiffException;


public class Scenario18_Delivered extends BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 18.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Delivered = "FORWARD FLOW COMPLETE - DELIVERED";
	public String OMSURL = baseUrl+"ViewPartnerOrders";
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";
	public WebDriverWait wait;
	public String CourierName = "Ecom Express";

	
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_18//Scenario18_Delivered";
		CommonUtils.Reports("TS_18//Scenario18_Delivered.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 1)
	public void Delivered() throws Exception {
		CommonUtils.Thread_Sleep(4);
		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if (!elements.delivered_checkbox.isSelected()) {
			elements.delivered_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Delivered Process", "Delivered process activated");
			System.out.println("Delivered process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Delivered Process", "Delivered process is already activated");
			System.out.println("Delivered process is already activated");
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
	
	@Test(priority = 2)
	public void Return_BT() throws Exception{
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		CommonUtils.Thread_Sleep(3);
		partnerordernumber = elements.PartnerOrder_number.getText();
		System.out.println(partnerordernumber);
		CommonUtils.Browntape_Login();
		CommonUtils.Thread_Sleep(5);
		driver.get("https://app.browntape.com/orders/view/"+partnerordernumber+"");
		CommonUtils.Thread_Sleep(4);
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
		sc.selectByVisibleText("Customer Return");
		
		CommonUtils.Thread_Sleep(4);
		String qty = elements.Quantity.getText();
		System.out.println(qty);
		CommonUtils.Thread_Sleep(5);
		a.sendKeys(Keys.TAB).build().perform();
         Thread.sleep(3000);
		elements.Expected_Quantity.sendKeys(qty);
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
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
