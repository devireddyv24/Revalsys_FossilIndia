package NavisonLog;

import java.awt.AWTException;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import javax.xml.xpath.XPath;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.xmlgraphics.ps.PSCommandMap;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.google.common.base.CharMatcher;
import com.klm.base.BaseSetup;

import Excels.Excels;
import elements.UploadsElements;
import jxl.Sheet;
import jxl.read.biff.BiffException;
import utils.CommonUtils;


//Before running the script  need to rename excel files and update data in excels and give same names in  below string variables
//In code some comments are there change as per comments.
public class FSRUpload extends BaseSetup {
	public static FileInputStream fis;
	public static org.apache.poi.ss.usermodel.Workbook book;
	public  static org.apache.poi.ss.usermodel.Sheet sh;
	public static DataFormatter df;
	final int MAX_ATTEMPTS = 10;
	final int WAIT_TIME_MS = 10000;
	public UploadsElements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	//upload product.
	


	@BeforeClass
	public void openbrowser() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, UploadsElements.class);
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.WSI_AdminLogin(driver);
		CommonUtils.ModuleName = "FSR_Upload";
		CommonUtils.Reports("FSR_Upload/FSR_Upload.html", "FSR_Upload");
	}
	@BeforeMethod
	public void setUp() throws BiffException, AWTException, Exception {


		// Login with Admin
		//		CommonUtils.AdminLogin(driver);
		CommonUtils.Thread_Sleep(3);

	}
	
	
	public void FSRUpload(String fullPath) throws BiffException, AWTException, Exception {
		UploadsElements	Elements = PageFactory.initElements(driver, UploadsElements.class);
		
		// click on product upload module
		// Find the position of the last backslash
        int lastSeparatorIndex = fullPath.lastIndexOf("\\");
        
        // Extract everything after the backslash
        String fileName = fullPath.substring(lastSeparatorIndex + 1);
        
        System.out.println("File Name: " + fileName);
          
		
        driver.navigate().to(baseUrl+"/AddFSRReconciliationUpload");
			// Construct the upload page URL
        driver.navigate().to(baseUrl+"/AddFSRReconciliationUpload");
		// Construct the upload page URL
		Elements.UploadFile.sendKeys(fullPath);

		CommonUtils.Thread_Sleep(1);
		Elements.savebtn.click();
		CommonUtils.Thread_Sleep(1);
		Elements.successmsg.isDisplayed();
		CommonUtils.captureScreenshot_pass(driver,"TC0010737_SavebuttonCliceked", "TC0010737_SavebuttonCliceked");
		CommonUtils.Thread_Sleep(1);
		Elements.closebtn.click();
		CommonUtils.captureScreenshot_pass(driver,"TC0010738__CacnelbuttonCliceked", "TC0010738__CacnelbuttonCliceked");
		CommonUtils.Thread_Sleep(1);
		String data;
		if(fileName.contains(".xlsx")) {
			data = fileName.replace(".xlsx", "");
		}
		else {
			data=fileName.replace(".xls", "");
		}
		Elements.searchbar.sendKeys(data);
		Elements.searchbtn.click();
		CommonUtils.captureScreenshot_pass(driver, "TC0010741_TC0010743_SearchButton Clicked", "TC0010741_TC0010743_SearchButton Clicked");
		CommonUtils.Thread_Sleep(1);
		int k=0;
		for (int j = 1; j <= 10; j++) {

			try {
				Thread.sleep(6000);
				Elements.searchbtn.click();
				
				Thread.sleep(3000);
				
				if (Elements.DownloadOriginalFile.isDisplayed() && Elements.DownloadSuccessData.isDisplayed()) {
					CommonUtils.captureScreenshot_pass(driver, "TC0010727_TC0010744_TC0010746_Succes file genarated", "TC0010727_TC0010744_TC0010746 Succes  file genarated");
					System.out.println("File got success for valid file");
					
					k++;
					break;
				} // if close
			} // try close
			catch (Exception e) {

			} // catch close
		} // fo
		
		
		if(k==0) {
			CommonUtils.captureScreenshot_fail(driver, "TC0010727_Succes File is not  genarated", "TC0010727_succes File is not genarated");
			Elements.DownloadOriginalFile.click();
			CommonUtils.captureScreenshot_pass(driver, "TC0010745_Orginal File Downloded", "TC0010745_Orginal File Downloded");
		}
		
		WebElement samplefile=driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lbtnSampleProductUpload']"));
		CommonUtils.Click(samplefile);
		CommonUtils.captureScreenshot_pass(driver, "TC0010733_SampleFiledownloded", "TC0010733_SampleFiledownloded");
		

	}
	
	public void InvalidFSRUpload(String fullPath) throws BiffException, AWTException, Exception {
		UploadsElements	Elements = PageFactory.initElements(driver, UploadsElements.class);
	
		// click on product upload module
		// Find the position of the last backslash
        int lastSeparatorIndex = fullPath.lastIndexOf("\\");
        
        // Extract everything after the backslash
        String fileName = fullPath.substring(lastSeparatorIndex + 1);
        
        System.out.println("File Name: " + fileName +" and Full path "+fullPath);
          
		
        driver.navigate().to(baseUrl+"/AddFSRReconciliationUpload");
			// Construct the upload page URL
        driver.navigate().to(baseUrl+"/AddFSRReconciliationUpload");
		// Construct the upload page URL
		Elements.UploadFile.sendKeys(fullPath);

		CommonUtils.Thread_Sleep(1);
		Elements.savebtn.click();
		CommonUtils.Thread_Sleep(1);
		Elements.successmsg.isDisplayed();
		CommonUtils.Thread_Sleep(1);
		Elements.closebtn.click();
		CommonUtils.Thread_Sleep(1);
		String data;
		if(fileName.contains(".xlsx")) {
			data = fileName.replace(".xlsx", "");
		}
		else {
			data=fileName.replace(".xls", "");
		}
		Elements.searchbar.sendKeys(data);
		CommonUtils.Thread_Sleep(1);
		int k=0;
		for (int j = 1; j <= 10; j++) {

			try {
				Thread.sleep(6000);
				Elements.searchbtn.click();
				Thread.sleep(3000);
				if (Elements.DownloadOriginalFile.isDisplayed() && Elements.DownloadErroneousData.isDisplayed()) {
					CommonUtils.captureScreenshot_pass(driver,"TC0010728", "TC0010728_File got fail For Invalidata Upload");
					System.out.println("File got success for valid file");
					k++;
					break;
				} // if close
			} // try close
			catch (Exception e) {

			} // catch close
		} // fo
		
		
		
		//EmailLogAutomation.verifyEmailLogSearch("FSR_Reconsilation","TC0010730",driver);
		

	}

		






	

}