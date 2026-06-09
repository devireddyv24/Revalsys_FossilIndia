package CommonMethods;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import Excels.Excels;
import elements.BrownTape_elements;
import jxl.Sheet;
import jxl.read.biff.BiffException;
import utils.CommonUtils;


public class Upload_manifest_Shipped extends BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 2.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Shipped="FORWARD FLOW COMPLETE - SHIPPED";
	public String Delivered = "FORWARD FLOW COMPLETE - DELIVERED";
	public String OMSURL = rmpBaseurl+"ViewPartnerOrders";
	public String FilePath;
	
    
	
	/*
	 * 
	 * 	Scenario:  Check placing order from browntape with 2 product and upload manifest and check order status updating to Shipped or not and update to delivered
	 */
	
	@Test
	public void test() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		setup(driver);
		Upload_manifest_Shipped("FI1561284464");
		
	}
	//@BeforeClass
	public void setup(WebDriver driver) throws BiffException, InterruptedException, IOException, AWTException, Exception {
		//driver = getDriver();
		//driver.manage().window().maximize();
		//driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		try {
		CommonUtils.AdminLoginSite();
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		//CommonUtils.ModuleName="TS_02//Scenario2_Upload_manifest_Shipped";
		//CommonUtils.Reports("TS_02//Scenario2_Upload_manifest_Shipped.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		
	}

	//@Test(priority = 1)
	public void Upload_manifest_Shipped(String ordernumber) throws Exception{
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);

		int rowNumber = 1; // Row number (0-based index)
		int columnNumber = 0; // Column number (0-based index)


		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(ordernumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(5);
		elements.Edit.click();
		CommonUtils.Thread_Sleep(4);
		partnerordernumber = elements.PartnerOrder_number.getText();
		System.out.println(partnerordernumber);
		CommonUtils.Thread_Sleep(4);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);
		
		elements.ManifestDownload.click();
		CommonUtils.Thread_Sleep(3);
		((JavascriptExecutor) driver).executeScript("window.open()");
		// Switch to the new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
       driver.switchTo().window(tabs.get(tabs.size()-1));
        
        CommonUtils.Thread_Sleep(10);
        Robot robot = new Robot();
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
		robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
		CommonUtils.Thread_Sleep(5);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_TAB);
		robot.keyRelease(java.awt.event.KeyEvent.VK_TAB);
		robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
		robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
        
		
		CommonUtils.Thread_Sleep(5);
		File downloadDir = new File("C:\\Users\\vamshidhar\\Downloads");
		File[] files = downloadDir.listFiles();
 
		for (File file : files) {
			if (file.isFile() && file.getName().startsWith(ordernumber.replace("FI","fi"))) {
				System.out.println("Downloaded file location: " + file.getAbsolutePath());
				FilePath=file.getAbsolutePath();
				System.out.println(FilePath);
				break;
			}
		}								
					
		
		
		driver.switchTo().window(tabs.get(tabs.size()-2));
		
		elements.ManifestUpload.sendKeys(FilePath);
		CommonUtils.Thread_Sleep(3);
		elements.Manifest_upload_Btn.click();
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);	
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, elements.manifest_success_msg, "Manifest Uploaded", "Manifest uploaded successfully", "Manifest not uploaded successfully");
		
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		elements.Search_txt.sendKeys(ordernumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		String shipped = elements.Status.getText();
		System.out.println(shipped);
		try {
			if(shipped.contains(Shipped)) {
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scroll_down(driver);
				CommonUtils.Thread_Sleep(3);
				CommonUtils.captureScreenshot_pass(driver, "Shipped", "TC001787_Order status updated to Shipped");
				System.out.println("Pass-Order status updated to Shipped");
			}}
		catch (Exception e) {
			CommonUtils.captureScreenshot_fail(driver, "Shipped", "TC001787_Order status updated to Shipped");
			System.out.println("Fail-Order status not updated to Shipped");
		}
		
	}
	
	//@Test(priority = 2)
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
	
//	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
