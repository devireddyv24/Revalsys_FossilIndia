package elements;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;



import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;


public class ScanInvoiceBeforeManifestElements {

	public static File fi;
	ScanInvoiceBeforeManifestElements Offer;
	CommonUtils Data;
	public static Workbook wb;
	public static Sheet rsh;
	public static By ListPagePane;
	
		public static By Username = By.xpath("//*[@name='txtUserName']");
		public static By Password = By.xpath("//*[@name='txtPassword']");
		public static By Modules = By.xpath("(//*[text()='Site Activity'])[1]");
		public static By Moduleclick = By.xpath("//*[text()='Scan Invoice Before Manifest']");
		public static By addbutton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnAddRTSScanUpload']");
		public static By singleawb = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_RTSScanType_0']");
		public static By partnerdropdown = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlPartner']");
		public static By awbnumberfield = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtAWBNumber']");
		public static By save = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']");
		public static By multipleawb = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_RTSScanType_1']");
		public static By uploadawb = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_fudCourierMasterFile']");
		public static By fileuploadmsg = By.xpath("//*[text()='File upload successfully.']");
		public static By invoiceupdatemsg = By.xpath("(//*[contains(text(),'Invoice updated successfully.')])[1]");
		public static By searchfield = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_txtSearch'])");
		public static By result1 = By.xpath("//*[@class='tbl-alink']");
		public static By totalrecords = By.xpath("//*[@class='spndates total-records']");
		public static By errorrecords = By.xpath("//*[@class='error-records']");
		public static By scheduledate = By.xpath("(//*[@class='spndates'])[1]");
		public static By uploadeddate = By.xpath("(//*[@class='spndates'])[2]");
		public static By processstatus = By.xpath("(//*[@class='spndates'])[3]");
		public static By selectpartner = By.xpath("//*[text()='Select partner.']");
		public static By Norecords = By.xpath("//*[text()='No RTSScan upload(s) available.']");
		public static By invname = By.xpath("//*[text()='Invalid search word.']");
		public static By helpview = By.xpath("//*[@id='anchelp-icon']");
		public static By toggleview = By.xpath("//*[@class='menuicon']");
		public static By helpadd = By.xpath("//*[@id='anchelp-icon']");
		public static By toggleadd = By.xpath("//*[@class='menuicon']");
		public static By leftcontainer = By.xpath("//*[@class='left_container']");
		public static By adderr = By.xpath("//*[text()='Select partner.']");
		public static By adderr1 = By.xpath("//*[text()='Please enter AWB number.']");
		public static By adderr2 = By.xpath("(//*[contains(text(),'Awb Number is not available.')])[1]");
		public static By invcolerr = By.xpath("//*[contains(text(),'Invalid column name(s): PartnerName, AWBNumber')]");
		public static By invfileerr = By.xpath("//*[contains(text(),'Error occured while file saving')]");
		public static By prsawb = By.xpath("(//*[contains(text(),'Awb Number is already scanned')])[1]");
		
		
		
		//OMS
		public static By menuicon = By.xpath("//*[@id='ctl00_hAncLogo']");
		public static By OMS = By.xpath("//*[text()='Order Management']");
		public static By orderstatus = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlOrderStatus']");
		public static By searchbutton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']");
		public static By editbtton = By.xpath("(//*[text()='Edit'])[2]");
		public static By awbnumberget = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber'])");
		public static By ordernumberget = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblStoreOrderNumber']");
		public static By closebutton = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose'])");
		public static By statussearch = By.xpath("((//*[@class='spndates spnorderstatus']))[1]");
		
	}

