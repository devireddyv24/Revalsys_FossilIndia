package Preload;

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
import OrderPlacing.Orderplacing;
import initiate_refund.Insertinexcel;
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

public class OrderPlacing extends  BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public static String Ordernumber;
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
	public String omsurl = "https://wsiuatadmin.watchstationindia.com/ViewOrders";
	public String returnurl = "https://wsiuatadmin.watchstationindia.com/ViewReturnOrders";


	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		System.out.println(" ____****____Scenario 33 Start______***_____");
		driver = getDriver();
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);

		// Login to UI
		driver.get(baseUrll);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		CommonUtils.Authonitication_Login(driver);
		CommonUtils.Thread_Sleep(6);
		try {
			
			//comment this line vamshi
			//CommonUtils.UIlogin(driver);
			
			// uncoment this line later
			WsiUILogin.login(driver);
		} catch (Exception e) {
		}

		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Preload//Preload_OrderPlacing.html", "Preload");
		CommonUtils.ModuleName = "Preload";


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
		
		
		
		CommonUtils.Thread_Sleep(5);
      List<WebElement> search=driver.findElements(By.xpath("//img[contains(@alt,'Search')]"));
      for (WebElement webElement : search) {
		try {
			webElement.click();
			break;
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}
		
		//Elements.Search_icon.click();
		CommonUtils.Thread_Sleep(2);
		
		//Elements.Search_txt.sendKeys("ME3260"+Keys.ENTER);
		System.out.println(CommonUtils.getExcelData(3, 2, sheet1));
		//Elements.Search_txt.sendKeys(CommonUtils.getExcelData(3, 2, sheet1)+Keys.ENTER);// search textbox //1st product
		//Elements.Search_txt.sendKeys(CommonUtils.getExcelData(3, i, sheet1));// search textbox
		Orderplacing.orderpalcingUI1(driver,CommonUtils.getExcelData(3, 2, sheet1));
		
		PreloadValidation.prload(driver,"checkout");
		
	//Orderplacing.Place_COD(driver);
	Orderplacing.Place_Prepaid(driver);
	PreloadValidation.prload(driver,"Thankyou page");
	Thread.sleep(3000);
	driver.switchTo().defaultContent();
	 WebElement ordernumber=driver.findElement(By.xpath("//span[contains(text(),'Order Number')]/..//span[2]"));
		PreloadValidation.prload(driver," Thankyou page");
	  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(60));
	  wait.until(ExpectedConditions.visibilityOf(ordernumber));
	   Ordernumber=ordernumber.getText();
	  System.out.println(Ordernumber);	
	  Insertinexcel. writeToExcel(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0, 106, 2, Ordernumber);
//
//	Insertinexcel.writeToExcel(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0, 106, 2, Ordernumber);

	}
}


