package RMP.TS_02;

import java.awt.AWTException;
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

import com.klm.base.BaseSetup;

import Excels.Excels;
import elements.BrownTape_elements;
import jxl.Sheet;
import jxl.read.biff.BiffException;
import utils.CommonUtils;


public class Scenario2_Delivered extends BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 2.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Shipped="FORWARD FLOW COMPLETE - SHIPPED";
	public String Delivered = "FORWARD FLOW COMPLETE - DELIVERED";
	public String OMSURL = baseUrl+"ViewPartnerOrders";
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";
	public WebDriverWait wait;

	/*
	 * 
	 * 	Scenario:  Check placing order from browntape with 2 product and upload manifest and check order status updating to Shipped or not and update to delivered
	*/
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_02//Scenario2_Delivered";
		CommonUtils.Reports("TS_02//Scenario2_Delivered.html", "RMP_Regression_Scenarios");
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
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
