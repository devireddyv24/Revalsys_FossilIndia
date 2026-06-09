package initiate_refund;

import java.awt.AWTException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import Invoice_Validation.CommonUtil;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Permisonstests extends BaseSetup {
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
	
		
		driver = getDriver();

		driver.manage().window().maximize();
		




		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// CommonUtils.Authonitication_Login();
		CommonUtils.Thread_Sleep(6);
		CommonUtils.AdminLogin(driver);
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("initiate refund module roles permision.html", "initiate refund module roles permision");
		CommonUtils.ModuleName = "initiate refund module roles permision";


	}

	@Test
	public void verifyCreateRolePermissions() throws BiffException, IOException, AWTException, Exception {
		RoleModule roles=new RoleModule(driver);

	    // Search Role and Open Edit Page
		roles. searchAndEditRole("ADMIN");
		CommonUtils.scroll_down(driver);

	    // Select Create Checkbox
		roles. selectCreateCheckbox("Initiate Refund");

		try {
	    // Extract Checkbox Status
	CommonUtils.Click(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")));
	 // Extract Checkbox Status
    // Extract Checkbox Status
	
	   CommonUtils.Click(driver.findElement(By.xpath("//*[@id='ctl00_lnkbtnSignOut']")));
	   CommonUtils.AdminLogin(driver);
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	   
	   try {
	   roles.performActionWithoutSelection("Approve");
	   CommonUtils.captureScreenshot_fail(driver, "TC0011673_Approve Button is Showing Without approve role", "TC0011673_Approve Button is Showing Without approve role");
	  
	   }
	   catch (Exception e) {
		// TODO: handle exception
		   try {
			   roles.performExtract(); 
			   
			   CommonUtils.captureScreenshot_pass(driver, "TC0011673_extract Button is Showing only approve role off", "TC0011673_extract Button is Showing only approve role off");
		   }
		   catch (Exception e1) {
			// TODO: handle exception
			   CommonUtils.captureScreenshot_pass(driver, "TC0011673_extract Button is Showing only approve role off", "TC0011673_extract Button is Showing only approve role off");
		}
	}
	   
	   
	 

	    // Search Role and Open Edit Page
		roles. searchAndEditRole("ADMIN");
        CommonUtils.scroll_down(driver);
	    // Select Create Checkbox
		roles. selectCreateCheckbox("Initiate Refund");
		roles. selectExtractCheckbox("Initiate Refund");

	    // Extract Checkbox Status
	    // Extract Checkbox Status
		CommonUtils.Click(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")));
		try{
		   CommonUtils.Click(driver.findElement(By.xpath("//*[@id='ctl00_lnkbtnSignOut']")));
		   CommonUtils.AdminLogin(driver);
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		  try { 
		   roles.performExtract();
		   CommonUtils.captureScreenshot_fail(driver, "extract button is showing even extract role is off", "extract button is showing even extract role is off");
		  }
		  catch (Exception e) {
			// TODO: handle exception
			  CommonUtils.captureScreenshot_pass(driver, "extract button is not showing when extract role is off", "extract button is not showing when extract role is off");
		}
	}
	   
	   

	
	//@Test
	public void verifyExtractRolePermissions() throws BiffException, IOException, AWTException, Exception {
		RoleModule roles=new RoleModule(driver);

	    // Search Role and Open Edit Page
		roles. searchAndEditRole("ADMIN");
         CommonUtils.scroll_down(driver);
	    // Select Create Checkbox
		roles. selectCreateCheckbox("Initiate Refund");
		roles. selectExtractCheckbox("Initiate Refund");

	    // Extract Checkbox Status
	    // Extract Checkbox Status
		CommonUtils.Click(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")));
		try{
		   CommonUtils.Click(driver.findElement(By.xpath("//*[@id='ctl00_lnkbtnSignOut']")));
		   CommonUtils.AdminLogin(driver);
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		  try { 
		   roles.performExtract();
		   CommonUtils.captureScreenshot_fail(driver, "extract button is showing even extract role is off", "extract button is showing even extract role is off");
		  }
		  catch (Exception e) {
			// TODO: handle exception
			  CommonUtils.captureScreenshot_pass(driver, "extract button is not showing when extract role is off", "extract button is not showing when extract role is off");
		}
		 

	}
}

