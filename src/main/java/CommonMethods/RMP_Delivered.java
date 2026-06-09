package CommonMethods;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;




import Excels.Excels;

import elements.BrownTape_elements;
import jxl.Sheet;
import jxl.read.biff.BiffException;
import utils.CommonUtils;


public class RMP_Delivered extends com.klm.base.BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 1.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Delivered = "FORWARD FLOW COMPLETE - DELIVERED";
	public String OMSURL = rmpBaseurl+"ViewPartnerOrders";
	public String PartnerProcessURL = rmpBaseurl + "ViewPartnerProcess";
	public WebDriverWait wait;


	
	@BeforeClass
	public void setup(WebDriver driver) throws BiffException, InterruptedException, IOException, AWTException, Exception {
		super.driver = driver;
		//driver.manage().window().maximize();
		//driver.get(baseUrl);
		utils.CommonUtils.Thread_Sleep(3);
		try {
		utils.CommonUtils.AdminLoginSite();
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		//CommonUtils.ModuleName="TS_01//Scenario1_Delivered";
		//CommonUtils.Reports("TS_01//Scenario1_Delivered.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 1)
	public void Delivered(WebDriver driver,String ordernumber) throws Exception {
		CommonUtils.Thread_Sleep(4);
/*		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if (!elements.delivered_checkbox.isSelected()) {
			elements.delivered_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "TC001789_Delivered Process", "TC001789_Delivered process activated");
			System.out.println("Delivered process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "TC001789_Delivered Process", "TC001789_Delivered process is already activated");
			System.out.println("Delivered process is already activated");
		}
		CommonUtils.Thread_Sleep(3);
		elements.Save_PP_btn.click();
		CommonUtils.Thread_Sleep(3);
		
		int rowNumber = 1; // Row number (0-based index)
		int columnNumber = 0; // Column number (0-based index)*/


	
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(ordernumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for (int i = 0; i<=20; i++) {
			CommonUtils.Thread_Sleep(3);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String delivered = elements.Status.getText();
			System.out.println(delivered);
			try {
			if(delivered.contains(Delivered)) {
				CommonUtils.Thread_Sleep(3);
				CommonUtils.scroll_down(driver);
				CommonUtils.Thread_Sleep(3);
				CommonUtils.captureScreenshot_pass(driver, "TC001789_Delivered", "TC001789_Order status updated to Delivered");
				System.out.println("Pass-Order status updated to Delivered");
				break;
			}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "TC001789_Delivered", "TC001789_TC001789Order status updated to Delivered");
				System.out.println("Fail-Order status not updated to Delivered");
			}
			
		}
		
	}
	
	@Test(priority = 2)
	public void Background_colour_of_Order() throws Exception{
		String bgColor = elements.Order_Background.getCssValue("background-color");
		System.out.println("Background color is: " + bgColor);
		try {
			if (bgColor.equalsIgnoreCase("rgba(255, 115, 118, 1)")) {
				CommonUtils.captureScreenshot_pass(driver, "Background_colour_of_Order", "Order is displaying in Red colour as manifest not uploaded");
				System.out.println("Pass-Order is displaying in Red colour as manifest not uploaded");
			}}
		catch (Exception e) {
			CommonUtils.captureScreenshot_fail(driver, "", "Order is not displaying in Red colour as manifest not uploaded");
			System.out.println("Fail-Order is not displaying in Red colour as manifest not uploaded");
		}
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
