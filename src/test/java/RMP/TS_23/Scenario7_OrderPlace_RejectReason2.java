package TS_23;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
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


public class Scenario7_OrderPlace_RejectReason2 extends BaseSetup{
	public BrownTape_elements elements;
	public String csvFile = Excels.filepath2+"Scenario 7.csv"; 
	public String OrderNumber;
	public String Channel="Test Flipkart";
	public String OrderPlacingSuccessMsg = "Imported/Updated 1 orders. Last order was ID:";
	public String SystemVerified="SYSTEM VERIFIED";
	public String Rejected_By_STore="REJECTED BY STORE";
	String value="Inventory zero, yet order still came in";
	public WebDriverWait wait;
    
   
   /*
    * 
    * Check placing an order with multiple quantity a and Reject entire order with Reason name as “Inventory not available but order came"
    */
	@BeforeClass
	public void setup() {
		driver = getDriver();
		driver.manage().window().maximize();
		CommonUtils.ModuleName="TS_07//OrderPlace_RejectReason2";
		CommonUtils.Reports("TS_07//OrderPlace_RejectReason2.html", "Scenario7_OrderPlace_RejectReason2");
		CommonUtils.Browntape_Login();
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 1)
	public void PlacingOrders() throws Exception {
		CommonUtils.Thread_Sleep(5);
		elements.Channels.click();
		CommonUtils.Thread_Sleep(4);
		int channels_list = elements.Channels_List.size();
		System.out.println(channels_list);
		for(int i=1;i<=channels_list;i++) {
			String channel = driver.findElement(By.xpath("(//*[@class='channel_title_span'])["+i+"]")).getText();
			System.out.println(channel);
			if(channel.equals(Channel)) {
				driver.findElement(By.xpath("(//*[text()=' Settings'])["+i+"]")).click();
				break;
			}else {
				System.out.println("Mentioned channel is not displaying");
			}

		}
		CommonUtils.Thread_Sleep(3);
		elements.Upload_Data.click();
		CommonUtils.Thread_Sleep(5);
		elements.Choose_file.click();
		CommonUtils.Thread_Sleep(3);
		driver.switchTo().frame(driver.findElement(By.xpath("//*[@name='filepicker_dialog']")));
		CommonUtils.Thread_Sleep(15);
		Actions a=new Actions(driver);
		a.moveToElement(elements.fileupload).click().build().perform();

		CommonUtils.Thread_Sleep(3);
		System.out.println(csvFile);
		StringSelection ss = new StringSelection(csvFile);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		CommonUtils.Thread_Sleep(2);
		Robot robot = new Robot();
		robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
		robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
		robot.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
		robot.keyPress(java.awt.event.KeyEvent.VK_V);
		robot.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);
		CommonUtils.Thread_Sleep(3);
		robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
		robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
		Thread.sleep(4000);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
		robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
		for(int i1=1;i1<=3;i1++) {
			driver.navigate().refresh();
			CommonUtils.Thread_Sleep(30);
			if(elements.OrderPlaced !=null && !elements.OrderPlaced.getText().isEmpty()) {
				System.out.println("Pass- Order updated");
				break;
			}
			else {
				System.out.println("Fail - Order not updated");
			}}
		CommonUtils.Thread_Sleep(5);
		String OrderDetails = elements.OrderPlaced.getText();
		System.out.println(OrderDetails);
		if(OrderDetails.contains(OrderPlacingSuccessMsg)) {
			CommonUtils.captureScreenshot_pass(driver, "Placing Order", "Order placed successfully");
			System.out.println("Pass-Order placed successfully");		
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Placing Order", "Order not placed successfully");
			System.out.println("Fail-Order not placed successfully");
		}
	}
	
	@Test(priority = 2)
	public void Cancel() throws Exception {
		CommonUtils.AdminLoginSite();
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
		
		// System Verified to Rejected by store
		for (int i = 1; i <= 10; i++) {
			CommonUtils.Thread_Sleep(200);
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(5);
			try {
			if (elements.Status.isDisplayed()) {
				break;
			}}
			catch (Exception e) {
				System.out.println("Order is not reflecting");
			} 		
			}
		for(int i = 1; i<=7; i++) {
			CommonUtils.Thread_Sleep(30);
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
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "System Verified"+i, "Order status not updated to System Verified");
				System.out.println("Fail-Order status not updated to System Verified");
			}}
				CommonUtils.Thread_Sleep(2);
				elements.Edit.click();
				CommonUtils.Thread_Sleep(4);
				CommonUtils.scrollTOElement(elements.Status_Accept, driver);
				elements.Status_Reject.click();
				CommonUtils.Thread_Sleep(4);
				CommonUtils.selectdropdown(elements.Reject_Reason,"visibleText", value);
				CommonUtils.Thread_Sleep(4);
				elements.Raiseticketcomment.sendKeys(OrderNumber);
				elements.Raiseticketbtn.click();
				CommonUtils.Thread_Sleep(10);
				wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
				elements.Close_icon.click();
				CommonUtils.Thread_Sleep(4);
				
				// order number
				elements.Search_txt.sendKeys(OrderNumber);
				elements.Search_btn.click();
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scroll_down(driver);
				CommonUtils.Thread_Sleep(3);
				String RejectedByStore = elements.Status.getText();
				System.out.println(RejectedByStore);

				if (RejectedByStore.contains(Rejected_By_STore)) {
					CommonUtils.captureScreenshot_pass(driver, "Rejected By Store", "Order Status Updated to Rejected by Store");
					System.out.println("Pass-Order Status Updated to Rejected by Store");
				} else {
					CommonUtils.captureScreenshot_fail(driver, "Rejected By Store", "Order Status Not Updated to Rejected by Store");
					System.out.println("Fail-Order Status Not Updated to Rejected by Store");
				}	
	
	}	
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
