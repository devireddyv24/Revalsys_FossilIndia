package RMP.TS_12;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import Excels.Excels;
import elements.BrownTape_elements;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Scenario12_Cancel_By_MP extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2+"Scenario 12.csv";
	public String PackingImageFile = Excels.filepath5 + "FTW40531_7.jpg";
	public String PackingVideoFile = Excels.filepath5 + "sample-1080P.mp4";
	public String Manifest=Excels.filepath2+"Manifest.pdf";
	public String OMSURL = baseUrl +"ViewPartnerOrders";
	public String cancelled_By_MP="CANCELLED BY MP";
	public String SystemVerified="SYSTEM VERIFIED";
	public String OrderAccepted = "ORDER ACCEPTED";
	public String PickConfirmed = "PICK CONFIRMED";
	public String PackandMarkRTD="PACK AND MARK RTD";
	public String PackedandReadytoShip = "PACKED AND READY TO SHIP";
	public String ManiifestPending = "MANIFEST PENDING";
	public String Ready_For_Dispatch="READY FOR DISPATCH";
	public WebDriverWait wait;
	public String PartnerProcessURL =baseUrl+"ViewPartnerProcess";
	public String Partnerprocess ="RETAIL MARKET PLACE UAT";
	public String manifest="Manifest";
	public String downloadmanifeString="DonwloadManifestFile";
	public int cellValue;
	public Integer quantity;
	public Integer item_discount_value;
	public Integer order_total_amount;
	public String Marketplace_Discount;
	public String Total_Order_Amount;
	public String partnerordernumber;
	
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_12//Scenario12_Cancel_By_MP";
		CommonUtils.Reports("TS_12//Scenario12_Cancel_By_MP.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	@Test(priority = 1)
	public void cancelled_By_MP() throws Exception {
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);

		int rowNumber = 1; // Row number (0-based index)
		int columnNumber = 0; // Column number (0-based index)


		


		// System Verified to Order Accepted
		for(int i=1;i<=2;i++) {
			CommonUtils.Thread_Sleep(200);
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
			String CancelledByMP = elements.Status.getText();
			System.out.println(CancelledByMP);
			try {
				if (CancelledByMP.contains(cancelled_By_MP)) {
					CommonUtils.captureScreenshot_pass(driver, "CancelledByMP"+i, "Order status updated to CancelledByMP");
					System.out.println("Pass-Order status updated to CancelledByMP");
					break;
				}
			 }
			catch(Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "CancelledByMP"+i, "Order status not updated to CancelledByMP");
				System.out.println("Fail-Order status not updated to CancelledByMP");
			}
		}
	}
	@Test(priority = 2)
	public void Stop_Manifest_Process() {
		driver.get(PartnerProcessURL);
		elements.Search_txt.sendKeys(Partnerprocess);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		CommonUtils.Thread_Sleep(4);
		driver.get(PartnerProcessURL);
		elements.Search_txt.sendKeys(Partnerprocess);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		CommonUtils.Thread_Sleep(4);
		
			try {
				CommonUtils.scrolldown(150);
				CommonUtils.Thread_Sleep(5);
				if(!elements.Manifest.isSelected()) {
					elements.Manifest.click();
				}else {
					System.out.println("Manifest is Already Deselected");
				}
				CommonUtils.Thread_Sleep(5);
				if(!elements.DownloadManifest_checkbox.isSelected()) {
					elements.DownloadManifest_checkbox.click();
				}else {
					System.out.println("Download Manifest is Already Deselected");
				}
				elements.Save_PP_btn.click();
				CommonUtils.Thread_Sleep(5);
			} catch (Exception e) {
				// TODO: handle exception
		}
	}

}
