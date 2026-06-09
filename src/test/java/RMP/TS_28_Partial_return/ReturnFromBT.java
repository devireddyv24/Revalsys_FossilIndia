package TS_28_Partial_return;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Sleeper;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import BaseSetup.BaseSetup;
import Excels.Excels;
import Utils.CommonUtils;
import elements.BrownTape_elements;
import jxl.read.biff.BiffException;

public class ReturnFromBT extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber="183-RMS-151";
	public String csvFile = Excels.filepath2+"Scenario 5.csv";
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
	public String partnerordernumber;
	public String CourierName = "Ecom Express";

	/*

	Scenario:  Check placing order from browntape with single product till delivered status


	 */
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_28//Scenario28_ReadyToDispatch";
		CommonUtils.Reports("TS_28//Scenario28_ReadyToDispatch.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 7)
//	public void Return_BT(int i) throws Exception{
		public void Return_BT() throws Exception{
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
		elements.Mark_As.click();
		elements.Shipped.click();
		CommonUtils.Thread_Sleep(4);
		elements.Ok_btn.click();
		CommonUtils.Thread_Sleep(5);
	/*	if(elements.Shipped_BT.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "Shipped_BT", "Order status updated to shipped in BT");
			System.out.println("Pass-Order status updated to shipped in BT");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Shipped_BT", "Order status not updated to shipped in BT");
			System.out.println("Fail-Order status not updated to shipped in BT");
		}
		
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
		}*/
		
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
	//	try {
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 Thread.sleep(5000);
			WebElement productcheckbox=driver.findElement(By.xpath("//table[@class='table']//tbody//tr[2]//td//p"));
			CommonUtils.Thread_Sleep(2);
			 WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(productcheckbox));
			a.click(productcheckbox).build().perform();
			CommonUtils.Thread_Sleep(2);
			a.click(productcheckbox).build().perform();
	       CommonUtils.Thread_Sleep(2);
		//}
	//	catch(Exception e) {
		//	System.out.println(e);
		//}
		
		
		CommonUtils.Thread_Sleep(3);
		Select sc=new Select(elements.resontype);
		sc.selectByVisibleText("Customer Return");
		
		CommonUtils.Thread_Sleep(4);
		String qty = elements.Quantity.getText();
		System.out.println(qty);
		CommonUtils.Thread_Sleep(5);
		a.sendKeys(Keys.TAB).build().perform();
         Thread.sleep(3000);
		elements.Expected_Quantity.sendKeys("1");    // update here how many products you wants to do partial.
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

}
