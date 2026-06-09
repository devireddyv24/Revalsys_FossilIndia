package FossilIndia_Ordeflow;

import java.awt.AWTException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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

public class CancelFromUi extends  BaseSetup {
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
		//CommonUtils.Authonitication_Login(driver);
		CommonUtils.Thread_Sleep(6);
		System.out.println("Authonitication Successfully");
		try {
			//CommonUtils.UIlogin(driver);
			WsiUILogin.login(driver);
			System.out.println("Login Successfully");
		} catch (Exception e) {
			// TODO: handle exception
		}
		
			
		
		
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_1//Scenario_1_OrderPlacing.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_1";

	}
	
	public static void parchasedateValidation(String Actualdate) throws IOException {

       // String input = "Date Purchased : 01/29/2026";
		String input = Actualdate;

        // Extract date part
        String datePart = input.split(":")[1].trim();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        LocalDate inputDate = LocalDate.parse(datePart, formatter);
        LocalDate currentDate = LocalDate.now();

        if (inputDate.equals(currentDate)) {
            System.out.println("Date matches current date");
            CommonUtils.captureScreenshot_pass(driver,"TC0010277_Purchased date Matched", "TC0010277_Purchased date Matched");
        } else {
            System.out.println("Date does not match current date");
            CommonUtils.captureScreenshot_fail(driver,"TC0010277_Purchased date not Matched", "TC0010277_Purchased date not Matched");
        }
    }
	
	
	@Test
	public void test() throws Exception {
		orderCancelled1("FI9842463396");
		//ineligibaleCancel("FI9396157714","Refund Initiated");
	}

	//@Test(priority = 1)
	public void orderCancelled(String ordernumber) throws Exception {
		
		//String Ordersatusurl=baseUrll.replace("en-in", "en-in/myaccount/order-list");
		String Ordersatusurl=baseUrll.replace("en-in", "en-in/myaccount/order-list");
		System.out.println(Ordersatusurl);
		driver.get(Ordersatusurl);
		
		WebElement Cancelbutton=driver.findElement(By.xpath("//h4[contains(.,'"+ordernumber+"')]/../..//*[text()='Cancel']"));
		Thread.sleep(3000);
		Actions act=new Actions(driver);
		act.moveToElement(Cancelbutton).perform();
		WebElement parchasedate=driver.findElement(By.xpath("//h4[contains(.,'"+ordernumber+"')]/../..//b[text()='Date Purchased :']/.."));
		String date=parchasedate.getText();
		System.out.println(date);
		parchasedateValidation(date);
		WebElement status=driver.findElement(By.xpath("//h4[contains(.,'"+ordernumber+"')]/../..//b[text()='Order Status :']/.."));
		System.out.println(status);
		CommonUtils.captureScreenshot_pass(driver,"TC0010266_TC0010276_Cancel Button is Showing in List Page", "TC0010266_TC0010276_Cancel Button is Showing in List Page");
		CommonUtils.Click(Cancelbutton);
		
		WebElement totalAmount=driver.findElement(By.xpath("//*[@id=\"main-content\"]/div/div/div[3]/div[2]/div[1]/div[1]/div"));
		System.out.println(totalAmount.getText());
		CommonUtils.captureScreenshot_pass(driver, "TC0010278_Total amount is displaying", "TC0010278_Total amount is displaying");
		
	//	WebElement Cancelbuttons=driver.findElement(By.xpath("(//*[contains(text(),'"+FI1721967685+"')]/../..//*[text()='Cancel'])"));
		Thread.sleep(5000);
	//	for(int i=0;i<=1;i++) {
			WebElement Cancelbuttons=driver.findElement(By.xpath("(//h1[contains(.,'"+ordernumber+"')]/../..//*[text()='Cancel'])"));
			CommonUtils.captureScreenshot_pass(driver,"TC0010266_TC0010276_Cancel Button is Showing in order detil Page", "TC0010266_TC0010276_Cancel Button is Showing in order detail page");
			
			
			
	
			//total Amount
			WebElement Total_productAmount=driver.findElement(By.xpath("(//h1[contains(.,'"+ordernumber+"')]/../..//*[text()='Cancel'])/../../../../..//*[contains(text(),'Total')]"));
			String Productamount=Total_productAmount.getText().replace(",", "");
			
			CommonUtils.captureScreenshot_pass(driver,"TC0010281_to_TC0010285", "TC0010281_to_TC0010285");
			act.moveToElement(Cancelbuttons).perform();
			//Cancelbuttons.click();
			CommonUtils.Click(Cancelbuttons);
			CommonUtils.captureScreenshot_pass(driver,"TC0010285", "TC0010285");
			WebElement selectreson=driver.findElement(By.xpath("//select[@class='form-select ng-untouched ng-pristine ng-valid']"));
			Select CancelReson=new Select(selectreson);
			//CancelReson.selectByIndex(1);
			WebElement submit=driver.findElement(By.xpath("//span[text()=' Submit ']"));
			submit.click();
			
		
			CommonUtils.captureScreenshot_pass(driver,"TC0010275_Please select reson error is shown", "TC0010275_Please select reson error is shown");
			Thread.sleep(3000);
			CancelReson.selectByIndex(1);
			Thread.sleep(3000);
			WebElement submit1=driver.findElement(By.xpath("//span[text()=' Submit ']"));
			submit1.click();
			Thread.sleep(3000);
			WebElement refundPopupProductamount=driver.findElement(By.xpath("(//span[contains(text(),' Product Amount  : ')]/..//span)[2]"));
			if(Productamount.equals(refundPopupProductamount)){
				CommonUtils.captureScreenshot_pass(driver, "TC0010271_TC0010274_refund Amount is matched", "TC0010271_TC0010274_refund Amount is matched");
			
			}
			else {
				CommonUtils.captureScreenshot_fail(driver, " TC0010271_TC0010274_refund Amount is not matched", "TC0010271_TC0010274refund Amount is not matched");
			}
			
			WebElement conform=driver.findElement(By.xpath("//*[text()=' Confirm ']"));
			CommonUtils.captureScreenshot_pass(driver, "TC0010293_Conform Button", " TC0010293_Conform Button");
			CommonUtils.Click(conform);
			
			
			
			Thread.sleep(6000);
			WebElement close=driver.findElement(By.xpath("//*[text()=' Close ']"));
		
			CommonUtils.captureScreenshot_pass(driver, "TC0010294_Succesfully cancelled", " TC0010294_Succesfully cancelled");
			
			CommonUtils.Click(close);
		//	CommonUtils.captureScreenshot_pass(driver, " order succesfully cancelled", " order succesfully cancelled");
			CommonUtils.captureScreenshot_pass(driver, "TC0010268_Complete Cancel ","TC0010268_Complete Cancel");
			
			//WebElement cancel=driver.findElement(By.xpath("//*[text()=' Cancel ']"));
			
			
			
		}
	
public void ineligibaleCancel(String ordernumber,String Status) throws Exception {
		
		//String Ordersatusurl=baseUrll.replace("en-in", "en-in/myaccount/order-list");
		String Ordersatusurl=baseUrll.replace("en-in", "en-in/myaccount/order-list");
		System.out.println(Ordersatusurl);
		driver.get(Ordersatusurl);
		try {
		WebElement Cancelbutton=driver.findElement(By.xpath("//h4[contains(.,'"+ordernumber+"')]/../..//*[text()='Cancel']"));
		Thread.sleep(3000);
		Actions act=new Actions(driver);
		act.moveToElement(Cancelbutton).perform();
		CommonUtils.captureScreenshot_fail(driver, "TC0010267_order is not eligible for cancel", "TC0010267_order is not eligible for cancel");
		}
		catch (Exception e) {
			// TODO: handle exception
			CommonUtils.captureScreenshot_pass(driver, "TC0010267_order is not eligible for cancel", "TC0010267_order is not eligible for cancel");
		}
		WebElement parchasedate=driver.findElement(By.xpath("//h4[contains(.,'"+ordernumber+"')]/../..//b[text()='Date Purchased : ']/.."));
		String date=parchasedate.getText();
		System.out.println(date);
		parchasedateValidation(date);
		WebElement status=driver.findElement(By.xpath("//h4[contains(.,'"+ordernumber+"')]/../..//b[text()='Order Status : ']/.."));
		System.out.println(status.getText());
String orderstatus	=status.getText().toLowerCase();
System.out.println(orderstatus);
if(orderstatus.contains(Status.toLowerCase()))
{
	CommonUtils.captureScreenshot_pass(driver, Status+" order is not eligible for cancel", Status+" order is not eligible for cancel");
}
else {
	CommonUtils.captureScreenshot_fail(driver, Status+" order is  eligible for cancel", orderstatus+" order is  eligible for cancel");
}
	//	CommonUtils.captureScreenshot_pass(driver,"TC0010266_TC0010276_Cancel Button is Showing in List Page", "TC0010266_TC0010276_Cancel Button is Showing in List Page");
		
		
			// TODO: handle exception
			CommonUtils.captureScreenshot_pass(driver,"Cancel button is not avilable_TC0010267 "+ Status, "Cancel button is not avilable_TC0010267 "+ Status);
	      WebElement orderdetaillink=driver.findElement(By.xpath("//*[contains(text(),'FI9842463396')]/../..//a[text()='Order Details']"));
	      CommonUtils.scrollTOElement(orderdetaillink, driver);
	      CommonUtils.Click(orderdetaillink);
		
		
		WebElement totalAmount=driver.findElement(By.xpath("//*[@id=\"main-content\"]/div/div/div[3]/div[2]/div[1]/div[1]/div"));
		System.out.println(totalAmount.getText());
		CommonUtils.captureScreenshot_pass(driver, "TC0010278_Total amount is displaying", "TC0010278_Total amount is displaying");
		
	//	WebElement Cancelbuttons=driver.findElement(By.xpath("(//*[contains(text(),'"+FI1721967685+"')]/../..//*[text()='Cancel'])"));
		Thread.sleep(5000);
	//	for(int i=0;i<=1;i++) {
			
				
			try {
				WebElement Cancelbuttons=driver.findElement(By.xpath("(//h4[contains(.,'"+ordernumber+"')]/../..//*[text()='Cancel'])"));
				CommonUtils.captureScreenshot_pass(driver,"TC0010266_TC0010276_Cancel Button is Showing in order detil Page", "TC0010266_TC0010276_Cancel Button is Showing in order detail page");
				Cancelbuttons.click();
				CommonUtils.captureScreenshot_fail(driver,"Cancel button is  avilable_TC0010267(1) "+ Status, "Cancel button is avilable_TC0010267(1) "+ Status);
			}
			catch (Exception e) {
				// TODO: handle exception
				CommonUtils.captureScreenshot_pass(driver,"Cancel button is not avilable_TC0010267(1) "+ Status, "Cancel button is not avilable_TC0010267 "+ Status);
			}
			
			
			
		}
	
	//@Test(priority = 1)
		public void orderCancelled1(String ordernumber) throws Exception {
			
			//String Ordersatusurl=baseUrll.replace("en-in", "en-in/myaccount/order-list");
			String Ordersatusurl=baseUrll.replace("en-in", "en-in/myaccount/order-list");
			System.out.println(Ordersatusurl);
			driver.get(Ordersatusurl);
			
			WebElement Cancelbutton=driver.findElement(By.xpath("//h4[contains(.,'"+ordernumber+"')]/../..//*[text()='Cancel']"));
			Thread.sleep(3000);
			Actions act=new Actions(driver);
			act.moveToElement(Cancelbutton).perform();
			//CommonUtils.scrollTo(driver, Cancelbutton);
			WebElement parchasedate=driver.findElement(By.xpath("//h4[contains(.,'"+ordernumber+"')]/../..//b[text()='Date Purchased : ']/.."));
			String date=parchasedate.getText();
			System.out.println(date);
			parchasedateValidation(date);
			CommonUtils.captureScreenshot_pass(driver,"TC0010266_TC0010276_Cancel Button is Showing in List Page", "TC0010266_TC0010276_Cancel Button is Showing in List Page");
			CommonUtils.Click(Cancelbutton);
			
			WebElement totalAmount=driver.findElement(By.xpath("//*[@id=\"main-content\"]/div/div/div[3]/div[2]/div[1]/div[1]/div"));
			System.out.println(totalAmount.getText());
			CommonUtils.captureScreenshot_pass(driver, "TC0010278_Total amount is displaying", "TC0010278_Total amount is displaying");
			
		//	WebElement Cancelbuttons=driver.findElement(By.xpath("(//*[contains(text(),'"+FI1721967685+"')]/../..//*[text()='Cancel'])"));
			Thread.sleep(5000);
		//	for(int i=0;i<=1;i++) {
				WebElement Cancelbuttons=driver.findElement(By.xpath("(//h4[contains(.,'"+ordernumber+"')]/../..//*[text()='Cancel'])"));
				CommonUtils.captureScreenshot_pass(driver,"TC0010266_TC0010276_Cancel Button is Showing in order detil Page", "TC0010266_TC0010276_Cancel Button is Showing in order detail page");
				
				
				
		
				//total Amount
				WebElement Total_productAmount=driver.findElement(By.xpath("(//h4[contains(.,'"+ordernumber+"')]/../..//*[text()='Cancel'])/../../../..//*[contains(text(),'Total')]"));
				String Productamount=Total_productAmount.getText().replace(",", "");
				
				CommonUtils.captureScreenshot_pass(driver,"TC0010281_to_TC0010285", "TC0010281_to_TC0010285");
				//Cancelbuttons.click();
				CommonUtils.Click(Cancelbuttons);
				CommonUtils.captureScreenshot_pass(driver,"TC0010285", "TC0010285");
				WebElement selectreson=driver.findElement(By.xpath("//select[@class='form-select ng-untouched ng-pristine ng-valid']"));
				Select CancelReson=new Select(selectreson);
				//CancelReson.selectByIndex(1);
				WebElement submit=driver.findElement(By.xpath("//span[text()=' Submit ']"));
				submit.click();
				
			
				CommonUtils.captureScreenshot_pass(driver,"TC0010275_Please select reson error is shown", "TC0010275_Please select reson error is shown");
				Thread.sleep(3000);
				CancelReson.selectByIndex(1);
				Thread.sleep(3000);
				WebElement submit1=driver.findElement(By.xpath("//span[text()=' Submit ']"));
				submit1.click();
				Thread.sleep(3000);
				WebElement refundPopupProductamount=driver.findElement(By.xpath("(//span[contains(text(),' Product Amount  : ')]/..//span)[2]"));
				if(Productamount.equals(refundPopupProductamount)){
					CommonUtils.captureScreenshot_pass(driver, "TC0010271_TC0010274_refund Amount is matched", "TC0010271_TC0010274_refund Amount is matched");
				
				}
				else {
					CommonUtils.captureScreenshot_fail(driver, " TC0010271_TC0010274_TC0010289_refund Amount is not matched", "TC0010271_TC0010274_TC0010289refund Amount is not matched");
				}
				
				WebElement cancel=driver.findElement(By.xpath("//*[text()=' Cancel ']"));
				
				CommonUtils.captureScreenshot_pass(driver, "TC0010288_Close Button is Diaplaying", "TC0010288_Close Button is Diaplaying");
			
				CommonUtils.Click(cancel);
				
				CommonUtils.captureScreenshot_pass(driver, "TC0010288(1)_Close Button is Diaplaying", "TC0010288(1)_Close Button is Diaplaying");
			
				
				
			}
		
		

	}



