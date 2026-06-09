package TS_14;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.BaseSetup;
import Excels.Excels;
import Utils.CommonUtils;
import elements.BrownTape_elements;
import jxl.Sheet;

public class Scenario14_OrderPlace extends BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 14.csv";
	public String Manifest = Excels.filepath2+"Manifest.pdf";
	public String Channel="Test Flipkart";
	public String OrderPlacingSuccessMsg = "Imported/Updated 1 orders. Last order was ID:";
	public String SystemVerified="SYSTEM VERIFIED";
	public String Bill_In_Pos="BILL IN POS & PACK";
	public String Ready_To_Dispatch="READY FOR DISPATCH";
/*
	
	Before RUnning this script Change Order id, AWB number, Order date, Time in Scenario1.csv
	in path RMP\Excels
	
	Check placing order from browntape with single product and with shipping charges till delivered status
	
	2) Change order_No before running the script

	
*/	
	@BeforeClass
	public void setup() {
		driver = getDriver();
		driver.manage().window().maximize();
		CommonUtils.ModuleName="TS_14//Scenario14_OrderPlace";
		CommonUtils.Reports("TS_14//Scenario14_OrderPlace.html", "RMP_Regression_Scenarios");
		CommonUtils.Browntape_Login();
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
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
/*	@AfterClass
	public void tearDown() {
		driver.quit();
	}*/
}
