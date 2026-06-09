package FossilIndia_Ordeflow;

import java.awt.AWTException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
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
import OrderPlacing.Orderplacing;
import initiate_refund.Insertinexcel;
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

public class OrderPlacing extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public String Ordernumber;
	public JavascriptExecutor JS;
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
	


	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		System.out.println(" Scenario 1 started      ____________*********___");
		driver = getDriver();
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "WSI - Regression Scenarios.xls", 0);

		// Login to UI
		driver.get(baseUrll);
     
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get(baseUrll);
		try {
		driver.findElement(By.xpath("//*[@id=\"formControlInput\"]")).sendKeys(CommonUtils.UIuserName,Keys.ENTER);
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		
		
		CommonUtils.Authonitication_Login(driver);
		CommonUtils.Thread_Sleep(6);
		//CommonUtils.WSI_AdminLogin(driver);
				try {
					Thread.sleep(5000);
					//click on tracking consent button
					Elements.clickOnTrackingConsent();
					
					//click on Decline offer method
					Elements.declineOffer();
					}
					catch (Exception e) {
						// TODO: handle exception
						System.out.println(" Offer Popup is NOt is Displaying");
					}
		System.out.println("Authonitication Successfully");
		try {
			//CommonUtils.UIlogin(driver);
			WsiUILogin.login(driver);
			System.out.println("Login Successfully");
		} catch (Exception e) {
			// TODO: handle exception
		}
		//CommonUtils.WSI_AdminLogin(driver);
		try {
			Thread.sleep(5000);
			//click on tracking consent button
			Elements.clickOnTrackingConsent();
			
			//click on Decline offer method
			Elements.declineOffer();
			}
			catch (Exception e) {
				// TODO: handle exception
				System.out.println(" Offer Popup is NOt is Displaying");
			}
		
			
		
		
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("FossilIndia//Scenario_1_OrderPlacing.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_1";

	}

	@Test(priority = 1)
	public void orderpalcingUI() throws Exception {
		
		//Excel to write 
		
		/*
		 * File fi1 = new File("F:\\Sample\\Revalshop\\Excels\\myexcel.xls");//EXCEL FOR
		 * WRITING Workbook wb1= Workbook.getWorkbook(fi1); WritableWorkbook wbb1 =
		 * Workbook.createWorkbook(fi1, wb1); WritableSheet ws1 = wbb1.getSheet(0);
		 */
		driver.get(baseUrll);
		
		
		for (int i =4; i <= 4; i++) {
			//String Productcode=CommonUtils.getExcelData(3, i, sheet1);
			String Productcode="ML3683201";
			//Elements.Search_txt.sendKeys(CommonUtils.getExcelData(3, i, sheet1));// search textbox
			Orderplacing.orderpalcingUI(driver,Productcode);
		}
		//Orderplacing.Place_COD(driver);
		Orderplacing.Place_Prepaid(driver);
		Thread.sleep(3000);
		driver.switchTo().defaultContent();
		 WebElement ordernumber=driver.findElement(By.xpath("//span[contains(text(),'Order Number')]/..//span[2]"));
		  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(60));
		  wait.until(ExpectedConditions.visibilityOf(ordernumber));
		   Ordernumber=ordernumber.getText();
		  System.out.println(Ordernumber);	
		 Insertinexcel. writeToExcel(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0, 4, 2, Ordernumber);
		
	}
}


