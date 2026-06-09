package Scenario28;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.google.common.base.CharMatcher;
import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.wsi.UILogin.WsiUILogin;

import Excels.Excels;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import utils.CommonUtils;

public class Scenario_28_New extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public WebDriverWait wait;
	public JavascriptExecutor JS;
	public String order_number;
	
	public WebDriver driver;
	public String omsurl = baseUrl+"/ViewOrders"; //Update url as per requirement
	
	public String itemcode;
	public String itemQty;
	public String itemPrice;
	public int quantitycount;
	public static String NewStatus = "New";
	public static File fi;
	public static Workbook wb;
	public static Sheet s;

	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);



		// Login to ui

		// CommonUtils.Authonitication_Login();
		CommonUtils.Thread_Sleep(6);
		// Login to UIF@ss!l4432
		
		driver.get(baseUrll);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		CommonUtils.Authonitication_Login(driver);
		CommonUtils.Thread_Sleep(6);
		WsiUILogin.login(driver);
		System.out.println("Scenario  28 started");
		// Elements.Existing_User_Radio_Btn.click();

		CommonUtils.ModuleName = "Scenario28";
		CommonUtils.Reports("Scenario_28_New.html", "Scenario_28_New");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	}

	@Test(priority = 0)
	public void orderpalcingUI() throws Exception {


		CommonUtils.Thread_Sleep(5);

		Elements.Search_icon.click();
		CommonUtils.Thread_Sleep(2);
		Elements.Search_txt.sendKeys(CommonUtils.getExcelData(3, 93, sheet1)+Keys.ENTER);// search textbox //1st product
		CommonUtils.Thread_Sleep(5);
		//Elements.Home_Mens_First_Product.click();
		JavascriptExecutor js6 = (JavascriptExecutor) driver;
		js6.executeScript("arguments[0].click();", Elements.Home_Mens_First_Product);
		CommonUtils.Thread_Sleep(5);
		try {
			if( driver.findElement(By.xpath("(//*[@class='pdpSizeLink'])[1]/span")).isDisplayed()) {
				driver.findElement(By.xpath("(//*[@class='pdpSizeLink'])[1]/span")).click();
				Elements.Add_To_Bag.click();
			}}
		catch (Exception e) {
			//driver.findElement(By.xpath("(//*[@class='pdpSizeLink pdpfreesizelink'])[1]/span")).click();
			Elements.Add_To_Bag.click();
		}
		CommonUtils.Thread_Sleep(5);
		CommonUtils.Thread_Sleep(3);
		Elements.Go_To_Bag.click();
		CommonUtils.Thread_Sleep(3);
		Elements.Proceed_To_check_Out.click();
		CommonUtils.Thread_Sleep(3);
		CommonUtils.Thread_Sleep(3);
		Elements.Choose_Address.click();
		CommonUtils.Thread_Sleep(3);
		Elements.Continue_To_Payment.click();
		CommonUtils.Thread_Sleep(3);
		Elements.Net_Banking.click();
		CommonUtils.scrolldown(200);
		CommonUtils.Thread_Sleep(3);
		Elements.Make_Payment.click();
		CommonUtils.Thread_Sleep(6);
		
	}



	@Test (priority=1) 
	public void OMS() throws BiffException, InterruptedException, AWTException, Exception {
		driver.get(baseUrl);
		CommonUtils.AdminLogin(driver);
		driver.get(omsurl); //go to OMS

		CommonUtils.selectdropdown(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlOrderStatus']")),"visibleText" , "New");

		Elements.OMSSearchbutton.click();

		fi=new File("elementlocators.xls");
		wb = Workbook.getWorkbook(fi);
		s = wb.getSheet("Ordermanagement");
		String OrderStatus=driver.findElement(By.xpath(s.getCell(2,6).getContents())).getText();
		OrderStatus=OrderStatus.replace("STATUS :", "");
		System.out.println("oms status is:"+OrderStatus);

	
		if(OrderStatus.equalsIgnoreCase(CommonUtils.getExcelData(11, 96, sheet1)))
		{ 
			System.out.println("Order staus is: "+OrderStatus);
			CommonUtils.captureScreenshot_pass(driver, "Scenario28_3", "order status is NEW"); 
		} 
		else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario28_3","order status is incorrect"); 
		} 
		//Click on Edit order
		Elements.EditViewOrders.click(); //go to Store order detailS page
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblAmount']"))); //verify total order	  amount 
		String RefundAmount = Elements.totalOrderAmount.getText();
		RefundAmount = RefundAmount.replace("₹. ", "");
		if(RefundAmount.equalsIgnoreCase(CommonUtils.getExcelData(10, 96,sheet1))) {
			System.out.println("Total Order Amount is Store order details is correct");
			CommonUtils.captureScreenshot_pass(driver, "Scenario_28_New",
					"order amount is correct"); } else {
						CommonUtils.captureScreenshot_fail(driver,
								"Scenario28_4","order amount is incorrect"); }

		//verify order details 
		CommonUtils.scrolldown(250);

	}


	//Go to ORDER PRODUCT DETAILS

	@Test (priority=2)
	public void orderDetails_ChangeStatusToRefundInitiated() throws Exception {
		//click ON Expand icon
		Elements.ShowStatusDetails_ExpandIcon.click();
		//select Status as Refund initiated
		CommonUtils.selectDropDownValue(Elements.Status_dropdown, "visibleText", "Refund Initiated");
		Elements.Comments_textbox.sendKeys("Status changing to Refund Initiated");// enter comments
		Elements.Save_button.click(); //save
		//Check order status after status is updated.
		String UpdatedStatus = Elements.OrderStatus.getText();
		System.out.println(UpdatedStatus);
		if (UpdatedStatus.equalsIgnoreCase("Refund Initiated")) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_28_New", "order status is correct");
		}else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_28_New","order status is incorrect");
		}
	}

	@Test (priority=3)
	public void orderDetails_ChangeStatusToRefundCompleted() throws Exception {
		//click on Expand icon
		Thread.sleep(3000);
		CommonUtils.scrollTOElement(driver.findElement(By.xpath("(//*[text()='ORDER PRODUCT DETAILS'])")), driver);
		Thread.sleep(3000);
		Elements.ShowStatusDetails_ExpandIcon.click();
		//select Status as Refund Completed
		CommonUtils.selectDropDownValue(Elements.Status_dropdown, "visibleText", "Refund Completed");
		Elements.Comments_textbox.sendKeys("Status changing to Refund Completed");
		Elements.Save_button.click(); //save
		//Check order status after status is updated.
		String UpdatedStatus2 = Elements.OrderStatus.getText();
		System.out.println(UpdatedStatus2);
		if (UpdatedStatus2.equalsIgnoreCase("Refund Completed")) {
			CommonUtils.captureScreenshot_pass(driver, "Scenario_28_New", "order status is correct");
		}else {
			CommonUtils.captureScreenshot_fail(driver, "Scenario_28_New","order status is incorrect");
		}
	}

}
