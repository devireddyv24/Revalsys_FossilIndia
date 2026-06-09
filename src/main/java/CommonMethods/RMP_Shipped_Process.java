package CommonMethods;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import Excels.Excels;
import elements.BrownTape_elements;
import jxl.Sheet;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class RMP_Shipped_Process extends BaseSetup{
	public BrownTape_elements elements;
	public Sheet sheet;
	public String csvFile = Excels.filepath2+"Scenario 1.csv";
	public String OrderNumber;	//Change this while running script
	public String partnerordernumber;
	public String Shipped="FORWARD FLOW COMPLETE - SHIPPED";
	public String OMSURL = rmpBaseurl+"ViewPartnerOrders";
	public String PartnerProcessURL = rmpBaseurl + "ViewPartnerProcess";
	public WebDriverWait wait;
	/*
	 * 
	 Scenario:  Check placing order from browntape with single product till delivered status
	*/
	@BeforeClass
	public void setup(WebDriver driver) throws BiffException, InterruptedException, IOException, AWTException, Exception {
	//	driver = getDriver();
		driver.manage().window().maximize();
		//driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		try {
		CommonUtils.AdminLoginSite();
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("alrady loged");
		}
		//CommonUtils.ModuleName="TS_01//Scenario1_Shipped";
		//CommonUtils.Reports("TS_01//Scenario1_Shipped.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	
	@Test(priority = 1)
	public void Shipped(WebDriver driver,String ordernumber) throws Exception {
	/*	CommonUtils.Thread_Sleep(4);
		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if (!elements.shipped_checkbox.isSelected()) {
			elements.shipped_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "TC001788_Shipped Process", "TC001788_TC001788_Shipped process activated");
			System.out.println("Shipped process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Shipped Process", "TC001788_Shipped process is already activated");
			System.out.println("Shipped process is already activated");
		}
		CommonUtils.Thread_Sleep(3);
		elements.Save_PP_btn.click();
		CommonUtils.Thread_Sleep(3);*/
		
		int rowNumber = 1; // Row number (0-based index)
		int columnNumber = 0; // Column number (0-based index)


		
				
		driver.get(OMSURL);	
		CommonUtils.Thread_Sleep(5);
		elements.Search_txt.sendKeys(ordernumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for (int i = 0; i<=19; i++) {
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
				CommonUtils.captureScreenshot_pass(driver, "Shipped", "TC001788_Order status updated to Shipped");
				System.out.println("Pass-Order status updated to Shipped");
				break;
			}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Shipped", "TC001788_Order status updated to Shipped");
				System.out.println("Fail-Order status not updated to Shipped");
			}
			
		}
	}
	
//	@Test(priority = 2)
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
	

}
