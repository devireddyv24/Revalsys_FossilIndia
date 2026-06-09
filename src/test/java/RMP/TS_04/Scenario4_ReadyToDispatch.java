package TS_04;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.junit.experimental.theories.suppliers.TestedOn;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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
import jxl.read.biff.BiffException;


public class Scenario4_ReadyToDispatch extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2+"Scenario 4.csv";
	public String PackingImageFile = Excels.filepath5 + "FTW40531_7.jpg";
	public String PackingVideoFile = Excels.filepath5 + "sample-1080P.mp4";
	public String OMSURL = baseUrl +"ViewPartnerOrders";
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";
	public String SystemVerified="SYSTEM VERIFIED";
	public String OrderAccepted = "ORDER ACCEPTED";
	public String PickConfirmed = "PICK CONFIRMED";
	public String PackandMarkRTD="PACK AND MARK RTD";
	public String PackedandReadytoShip = "PACKED AND READY TO SHIP";
	public String ManiifestPending = "MANIFEST PENDING";
	public String Ready_For_Dispatch="READY FOR DISPATCH";
	public WebDriverWait wait;
	public int cellValue;
	public Integer quantity;
	public Integer item_discount_value;
	public Integer order_total_amount;
	public String Marketplace_Discount;
	public String Total_Order_Amount;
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
		CommonUtils.ModuleName="TS_04//Scenario4_ReadyToDispatch";
		CommonUtils.Reports("TS_04//Scenario4_ReadyToDispatch.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 1)
	public void SystemVerified() throws Exception {
		elements.site_activity.click();
		CommonUtils.Thread_Sleep(3);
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


		// System Verified to Order Accepted
		for(int i=1;i<=2;i++) {
			//CommonUtils.Thread_Sleep(200);
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(5);
			try {
				if (elements.Status.isDisplayed()) {
					break;
				}}
			catch(Exception e) {
				System.out.println("Order is not reflecting");
			}}
		for(int i = 1; i<=10; i++) {
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			CommonUtils.scroll_down(driver);
			CommonUtils.Thread_Sleep(3);
			String systemverified = elements.Status.getText();
			System.out.println(systemverified);
			try {
				if (systemverified.contains(SystemVerified)) {
					CommonUtils.captureScreenshot_pass(driver, "System Verified"+i, "Order status updated to System Verified");
					System.out.println("Pass-Order status updated to System Verified");
					break;
				}}
			catch(Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "System Verified"+i, "Order status not updated to System Verified");
				System.out.println("Fail-Order status not updated to System Verified");
			}}

	}

	@Test(priority = 2)
	public void OrderAccepted_PickConfirmed() throws Exception{
		CommonUtils.Thread_Sleep(2);
		elements.Edit.click();
		CommonUtils.Thread_Sleep(4);
		CommonUtils.scrollTOElement(elements.Status_Accept, driver);
		elements.Status_Accept.click();
		CommonUtils.Thread_Sleep(4);
		wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
		elements.Close_icon.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);
		String orderaccepted = elements.Status.getText();
		System.out.println(orderaccepted);
		if(orderaccepted.contains(OrderAccepted)) {
			CommonUtils.captureScreenshot_pass(driver, "OrderAccepted", "Order status updated to Order Accepted");
			System.out.println("Pass-Order status updated to Order Accepted");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "OrderAccepted", "Order status not updated to Order Accepted");
			System.out.println("Fail-Order status not updated to Order Accepted");
		}

		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String pickconfirmed = elements.Status.getText();
			System.out.println(pickconfirmed);
			try {
				if(pickconfirmed.contains(PickConfirmed)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "PickConfirmed"+i, "Order status updated to Pick Confirmed");
					System.out.println("Pass-Order status updated to Pick Confirmed");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "PickConfirmed"+i, "Order status not updated to Pick Confirmed");
				System.out.println("Pass-Order status not updated to Pick Confirmed");
			}
		}
	}	


	@Test(priority = 3)
	public void PackandMarkRTD() throws Exception {	
		driver.get(OMSURL);
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String packandmarkRTD = elements.Status.getText();
			System.out.println(packandmarkRTD);
			try {
				if(packandmarkRTD.contains(PackandMarkRTD)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "PackandMarkRTD"+i, "Order status updated to Pack and Mark RTD");
					System.out.println("Pass-Order status updated to  Pack and Mark RTD");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "PackandMarkRTD"+i, "Order status not updated to Pack and Mark RTD");
				System.out.println("Pass-Order status not updated to Pack and Mark RTD");
			}
		}
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
		CommonUtils.Thread_Sleep(4);
		CommonUtils.scrolldown(1000);
		CommonUtils.Thread_Sleep(4);

		List<WebElement> PackingImageFields = driver.findElements(By.xpath("//*[@class='viewpage-tbl']/tbody/tr"));
		int NumberofPackingImagefields = PackingImageFields.size();
		System.out.println(NumberofPackingImagefields);

		for(int i=1; i<=NumberofPackingImagefields; i++) {
			WebElement PackingImageField = driver.findElement(By.xpath("//*[@class='viewpage-tbl']/tbody/tr["+i+"]/td/div[1]/div[2]/div[2]/div/div[1]/div/input"));
			PackingImageField.sendKeys(PackingImageFile);
			WebElement Submitbtn = driver.findElement(By.xpath("//*[@class='viewpage-tbl']/tbody/tr["+i+"]/td/div[1]/div[2]/div[2]/div/div[2]/a"));
			Submitbtn.click();
		}
		CommonUtils.Thread_Sleep(3);
		elements.Packingvideofile.sendKeys(PackingVideoFile);
		elements.Submit.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
		elements.Close_icon.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(3);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		String packedandreadytoship = elements.Status.getText();
		System.out.println(packedandreadytoship);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);
		if(packedandreadytoship.contains(PackedandReadytoShip)) {
			CommonUtils.captureScreenshot_pass(driver, "Packed and Ready to Ship", "Order status updated to Packed and Ready to Ship");
			System.out.println("Pass-Order status updated to Packed and Ready to Ship");
		}	else {
			CommonUtils.captureScreenshot_fail(driver, "Packed and Ready to Ship", "Order status not updated to Packed and Ready to Ship");
			System.out.println("Fail-Order status not updated to Packed and Ready to Ship");
		}
	}

	@Test(priority = 4)
	public void ManifestPending() throws Exception {
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(30);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String manifestpending = elements.Status.getText();
			System.out.println(manifestpending);
			try {
				if(manifestpending.contains(ManiifestPending)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Manifest Pending"+i, "Order status updated to Manifest Pending");
					System.out.println("Pass-Order status updated to Manifest Pending");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Manifest Pending"+i, "Order status not updated to Manifest Pending");
				System.out.println("Pass-Order status not updated to Manifest Pending");
			}
		}
	}

	@Test(priority = 5)
	public void ReadyForDispatch() throws Exception{
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		//Ready To Dispatch
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(30);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String readyfordispatch = elements.Status.getText();
			System.out.println(readyfordispatch);
			try {
				if(readyfordispatch.contains(Ready_For_Dispatch)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Ready for Dispatch"+i, "Order status updated to Ready for Dispatch");
					System.out.println("Pass-Order status updated to Ready for Dispatch");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Ready for Dispatch"+i, "Order status not updated to Ready for Dispatch");
				System.out.println("Pass-Order status not updated to Ready for Dispatch");
			}
		}
	}
	
	@Test(priority = 6)
	public void ValidateAmount() throws Exception{
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		
		int rowNumber = 1; // Row number (0-based index)
        int col1 = 27; // Column number (0-based index)
        int col2 = 29; // Column number (0-based index)
        int col3 = 32; // Column number (0-based index)

        quantity = null;
        item_discount_value = null;
        order_total_amount = null;

        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
            String[] row;
            int currentRow = 0;
            while ((row = reader.readNext()) != null) {
                if (currentRow == rowNumber) {
                    if (row.length > col1) {
                        try {
                        	quantity = Integer.parseInt(row[col1]);
                        } catch (NumberFormatException e) {
                            System.out.println("Value at (1, 27) is not a valid integer.");
                        }
                    } else {
                        System.out.println("Column number 27 is out of bounds for row 1.");
                    }

                    if (row.length > col2) {
                        try {
                        	item_discount_value = Integer.parseInt(row[col2]);
                        } catch (NumberFormatException e) {
                            System.out.println("Value at (1, 29) is not a valid integer.");
                        }
                    } else {
                        System.out.println("Column number 29 is out of bounds for row 1.");
                    }

                    if (row.length > col3) {
                        try {
                        	order_total_amount = Integer.parseInt(row[col3]);
                        } catch (NumberFormatException e) {
                            System.out.println("Value at (1, 32) is not a valid integer.");
                        }
                    } else {
                        System.out.println("Column number 32 is out of bounds for row 1.");
                    }

                    break; // Found the row, no need to continue
                }
                currentRow++;
            }
        } catch (IOException | CsvException e) {
            e.printStackTrace();
        }

        // Print the values
        if (quantity != null) {
            System.out.println("QTY: " + quantity);
        }
        if (item_discount_value != null) {
            System.out.println("Item discount value: " + item_discount_value);
        }
        if (order_total_amount != null) {
            System.out.println("Total Order Amount: " + order_total_amount);
        }
        
        Integer Marketplace_discount = quantity*item_discount_value;
        Marketplace_Discount = Integer.toString(Marketplace_discount);
        System.out.println(Marketplace_Discount);
		
        Integer Total_order_amount = order_total_amount - Marketplace_discount;
        Total_Order_Amount = Integer.toString(Total_order_amount);
		System.out.println(Total_Order_Amount);
		
		String TotalOrderAmount = CommonUtils.ReplacingChars(elements.Total_Order_Amt);
		System.out.println(TotalOrderAmount);
		
		String Marketplacediscount = CommonUtils.ReplacingChars(elements.Marketplace_discount);
		System.out.println(Marketplacediscount);
		
			if(Total_Order_Amount.equals(TotalOrderAmount)) {
				CommonUtils.captureScreenshot_pass(driver, "TotalOrderAmount", "Total order amount is displaying correctly in OMS");
				System.out.println("Pass-Total order amount is displaying correctly in OMS");
			}
			else {
			CommonUtils.captureScreenshot_fail(driver, "TotalOrderAmount", "Total order amount is not displaying correctly in OMS");
			System.out.println("Fail-Total order amount is not displaying correctly in OMS");
		}
		
			if(Marketplace_Discount.equals(Marketplacediscount)) {
				CommonUtils.captureScreenshot_pass(driver, "Marketplacediscount", "Marketplace discount is displaying correctly in OMS");
				System.out.println("Pass-Marketplace discount is displaying correctly in OMS");
			}
			else {
			CommonUtils.captureScreenshot_fail(driver, "Marketplacediscount", "Marketplace discount is not displaying correctly in OMS");
			System.out.println("Fail-Marketplace discount is not displaying correctly in OMS");
		}
		
	}
	
	@Test(priority = 7)
	public void Cancelled_BT() throws Exception{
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
		if (elements.Courier_return_checkbox.isSelected()) {
			elements.Courier_return_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Courier_Return Process", "Courier Return process deactivated");
			System.out.println("Courier Return process deactivated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Courier_Return Process", "Courier Return process is already deactivated");
			System.out.println("Courier Return process is already deactivated");
		}
		CommonUtils.Thread_Sleep(3);
		elements.Save_PP_btn.click();
		CommonUtils.Thread_Sleep(3);
		
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(5);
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
		CommonUtils.Thread_Sleep(4);
		elements.Mark_As.click();
		elements.Cancelled.click();
		CommonUtils.Thread_Sleep(4);
		elements.Ok_btn.click();
		CommonUtils.Thread_Sleep(5);
		if(elements.Cancelled_BT.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "Cancelled_BT", "Order status updated to Cancelled in BT");
			System.out.println("Pass-Order status updated to Cancelled in BT");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Cancelled_BT", "Order status not updated to Cancelled in BT");
			System.out.println("Fail-Order status not updated to Cancelled in BT");
		}
	}
	
	@AfterClass
	public void tearDown() {
			driver.quit();
	}
}
