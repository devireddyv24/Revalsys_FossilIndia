package TS_19;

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
import jxl.Sheet;
import jxl.read.biff.BiffException;

public class Scenario19_Shipped extends BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 19.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Shipped="FORWARD FLOW COMPLETE - SHIPPED";
	public String OMSURL = baseUrl+"ViewPartnerOrders";
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";
	public WebDriverWait wait;
	public String CourierName = "Ecom Express";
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
		CommonUtils.ModuleName="TS_19//Scenario19_Shipped";
		CommonUtils.Reports("TS_19//Scenario19_Shipped.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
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
	public void Courier_Return_BT() throws Exception{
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
		sc.selectByVisibleText("Courier Return");
		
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
		if(elements.Courier_Return_BT.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "CourierReturn_BT", "Order status updated to Courier Return in BT");
			System.out.println("Pass-Order status updated to Courier Return in BT");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "CourierReturn_BT", "Order status not updated to Courier Return in BT");
			System.out.println("Fail-Order status not updated to Courier Return in BT");
		}
	}
	

}
