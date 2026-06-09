package Scenario40;

import java.awt.AWTException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.google.common.base.CharMatcher;
import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import com.wsi.UILogin.WsiUILogin;

import Excels.Excels;
import junit.framework.Assert;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import utils.CommonUtils;

import java.awt.AWTException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import Excels.Excels;
import jxl.Sheet;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Scenario_40_OrderPlacing extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public static String Ordernumber;
	public JavascriptExecutor JS;
	public String Shipping_In_UI;
	public static String Multiplestatus = "Multiple Statuses";
	public static String ReturnAWB = "Return AWB Assigned";
	public static String ReturnPicked = "Return Picked";
	public static String ReturnReceived = "Return Received";
	public static String QCok = "Return QC OkReturn QC Ok";
	public static String ReturnAccepted = "Return Accepted";
	public static String OMSStatus = "Refund Initiated";
	public static String RTOinitiated = "RTO Initiated";
	public static String Approved = "Approved";
	String ReasonSelect = "D3-Product quality is not good";
	String ReturnReasonSelect = "E34-Wrong product delivery";
	public String omsurl = "https://wsiuatadmin.watchstationindia.com/ViewOrders";
	public String returnurl = "https://wsiuatadmin.watchstationindia.com/ViewReturnOrders";


	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		System.out.println("_____****___Scenario 40 start_____***__");
		driver = getDriver();
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);

		// Login to UI
		driver.get(baseUrll);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		CommonUtils.Thread_Sleep(6);
		CommonUtils.Authonitication_Login(driver);
		CommonUtils.Thread_Sleep(6);
		try {
			//comment this line vamshi
			//CommonUtils.UIlogin(driver);
			
			// uncoment this line later
			WsiUILogin.login(driver);
		} catch (Exception e) {
			// TODO: handle exception
		}
		

		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_40//Scenario_40_OrderPlacing.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_40_OrderPlacing";


	}

	@Test(priority = 1)
	public void orderpalcingUI() throws Exception {
		
		//Excel to write 
		
		/*
		 * File fi1 = new File("F:\\Sample\\Revalshop\\Excels\\myexcel.xls");//EXCEL FOR
		 * WRITING Workbook wb1= Workbook.getWorkbook(fi1); WritableWorkbook wbb1 =
		 * Workbook.createWorkbook(fi1, wb1); WritableSheet ws1 = wbb1.getSheet(0);
		 */
		
		
		for (int i =125; i < 129; i++) {
			CommonUtils.Thread_Sleep(5);
			Elements.Search_icon.click();
			CommonUtils.Thread_Sleep(1);
			Elements.Search_txt.sendKeys(CommonUtils.getExcelData(3, i, sheet1));// search textbox
			driver.findElement(By.xpath("//*[text()='GO']")).click();
			CommonUtils.Thread_Sleep(5);
			 driver.navigate().refresh();	
			 CommonUtils.Thread_Sleep(3);
			// CommonUtils.Thread_Sleep(5);
			// Elements.Home_Mens_First_Product.click();
			JS = (JavascriptExecutor) driver;
			JS.executeScript("arguments[0].click();", Elements.Home_Mens_First_Product);
			CommonUtils.Thread_Sleep(5);
			try {
				driver.findElement(By.xpath("(//*[@class='pdpSizeLink'])[1]/span")).click();
				CommonUtils.scrolldown(200);
				CommonUtils.Thread_Sleep(2);
				Elements.Add_To_Bag.click();
				CommonUtils.Thread_Sleep(2);
				driver.findElement(By.xpath("//*[@alt='header-logo']")).click();
			} catch (Exception e) {
				CommonUtils.scrolldown(200);
				CommonUtils.Thread_Sleep(2);
				Elements.Add_To_Bag.click();
				CommonUtils.Thread_Sleep(2);
				driver.findElement(By.xpath("//*[@alt='header-logo']")).click();
				System.out.println(e);
			}
			CommonUtils.Thread_Sleep(2);
		}
		
	
		CommonUtils.Thread_Sleep(5);
		driver.findElement(By.xpath("//*[@id='viewcart']")).click();
		CommonUtils.Thread_Sleep(3);
		//CommonUtils.scrollTOElement(Elements.Proceed_To_check_Out, driver); //sasikanth comments : commented this line due to scrolling down at checkout
		CommonUtils.Thread_Sleep(3);
		Elements.Proceed_To_check_Out.click();
		CommonUtils.Thread_Sleep(3);
		Elements.Choose_Address.click();
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scrolldown(200);
		CommonUtils.Thread_Sleep(3);
		Elements.Continue_To_Payment.click();
		CommonUtils.Thread_Sleep(3);
		Elements.Net_Banking.click();
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scrolldown(200);
		CommonUtils.Thread_Sleep(3);
		Elements.Make_Payment.click();
		CommonUtils.Thread_Sleep(6);
		Elements.Net_Banking_Andra_Bank.click();
		CommonUtils.Thread_Sleep(2);
		Elements.Net_Banking_Andra_Bank_Submit.click();
		CommonUtils.Thread_Sleep(4);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(Elements.EntetOTP));
 
		
		Elements.EntetOTP.sendKeys("123456");
		CommonUtils.Thread_Sleep(4);
		Elements.Net_Banking_Andra_Bank_login_Btn.click();
		CommonUtils.Thread_Sleep(4);
		Elements.Simulate_Success_Btn.click();
		CommonUtils.Thread_Sleep(10);
		driver.findElement(By.xpath("//*[@alt='close-circle']")).click();
		String Quanity =driver.findElement(By.xpath("(//*[@class='col-3 font-600'])[2]//following::span[2]")).getText();
		System.out.println(Quanity);
		Ordernumber =driver.findElement(By.xpath("(//*[@class='col-6 col-lg-6 d-flex mb-2'])[2]/label")).getText();
		System.out.println(Ordernumber);
		scrolldown(300);
		String SubTotal_In_UI =driver.findElement(By.xpath("(//*[@class='sub-total font-600'])[1]")).getText();
		System.out.println(SubTotal_In_UI);
		String Split_Subtotal =SubTotal_In_UI.replace("₹", "");
		System.out.println(Split_Subtotal);
		try {
			 Shipping_In_UI =driver.findElement(By.xpath("(//*[@class='shipping-total-cost'])")).getText();
			System.out.println(Shipping_In_UI);
			String Split_Shipping_In_UI =SubTotal_In_UI.replace("₹.", "");
			System.out.println(Split_Shipping_In_UI);
		} catch (Exception e2) {
			// TODO: handle exception
		}
		


		String GrandTotal_In_UI =driver.findElement(By.xpath("(//*[@class='grand-total text-end w-100 font-600'])[1]")).getText();
		System.out.println(GrandTotal_In_UI);
		String Split_GrandTotal_In_UI =GrandTotal_In_UI.replace("₹.", "");
		System.out.println(Split_GrandTotal_In_UI);
		if(Split_GrandTotal_In_UI.contains(CommonUtils.getExcelData(10, 129, sheet1))) {
			CommonUtils.captureScreenshot_pass(driver,"Scenario_40_OrderPlacing", "TC_1","grandtotal is displaying as per excel");
			System.out.println("Pass");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver,"Scenario_40_OrderPlacing", "TC_1","grandtotal is not displaying as per excel");
			System.out.println("Fail");
		}
		if(Shipping_In_UI.contains("60.00")) {
			CommonUtils.captureScreenshot_pass(driver,"Scenario_40_OrderPlacing", "TC_2","shipping is displaying as per excel");
			System.out.println("Pass");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver,"Scenario_40_OrderPlacing", "TC_2","shipping is not displaying as per excel");
			System.out.println("Fail");
		}
		if(Elements.Thank_You_msg.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver,"Scenario_40_OrderPlacing", "TC_3","Thankyou page is displaying");
			System.out.println("Pass");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver,"Scenario_40_OrderPlacing", "TC_3","Thankyou page is not displaying");
			System.out.println("Fail");
		}
		/*
		 * Label l=new Label(0,1,Ordernumber); ws1.addCell(l); wbb1.write();
		 * wbb1.close();
		 */
		// driver.close();
	}
}


