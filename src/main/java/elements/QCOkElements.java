package elements;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;




import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class QCOkElements {

	public static File fi;
	QCOkElements Element;
	CommonUtils Data;

	public static By Username = By.xpath("//*[@name='txtUserName']");
	public static By Password = By.xpath("//*[@name='txtPassword']");
	public static By Modules = By.xpath("(//*[text()='Modules'])[1]");
	public static By siteactivity = By.xpath("(//*[text()='Site Activity'])[1]");
	public static By QCOk = By.xpath("(//*[text()='Scan and Material Return QC OK'])[1]");
	public static By Partnerdropdown = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_ddlPartner'])[1]");
	public static By AWBnumber = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_txtSearchByScan'])[1]");
	public static By submit = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_btnSubmit'])[1]");
	public static By menuicon = By.xpath("(//*[@class='menuicon'])[1]");
	public static By helpicon = By.xpath("(//*[@id='anchelp-icon'])[1]");
	public static By awbnumberscanmsg = By.xpath("//*[contains(text(),'- Awb Number is already scanned.')]");
	public static By getproductname = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvDeal_ctl02_lnkbtnTitle']");
	public static By error1 = By.xpath("(//*[contains(text(),'Please enter AWB number.')])[1]");
	public static By invupdatemsg = By.xpath("(//*[contains(text(),' - Invoice updated successfully.')])[1]");
	public static By fromdate = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStartDate']");
	public static By awbnumberscanmsg1 = By.xpath("//*[contains(text(),' - Awb Number should be in  courier return status.')]");
	
	// OMS
	public static By menuicontop = By.xpath("//*[@id='ctl00_hAncLogo']");
	public static By OMS = By.xpath("//*[text()='Order Management']");
	public static By orderstatus = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlOrderStatus']");
	public static By searchbutton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']");
	public static By editbtton = By.xpath("(//*[text()='Edit'])[2]");
	public static By awbnumberget = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber'])");
	public static By ordernumberget = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblStoreOrderNumber']");
	public static By closebutton = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose'])");
	public static By statussearch = By.xpath("((//*[@class='spndates spnorderstatus']))[1]");
	public static By firstdetail = By.xpath("//*[@ID='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails']");
	public static By statusdropdown = By.xpath("//*[@ID='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']");
	public static By otherstatus = By.xpath("//*[contains(text(),'69541452046 - Awb Number should be in  courier return status.')]");
	public static By searchfield = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_txtSearch'])");
	public static By comments = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']");
	public static By save = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']");
	public static By selectall = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllApplyItems']");
	public static By yes = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll']");	
	public static By no = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnlCancel']");	
	
	//Return Module
	public static By Returnorder = By.xpath("//*[text()='Return Orders']");
	public static By awbnumgetreturn = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lblAWBNumber'])");
	public static By statusdropdownreturn = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']");
	public static By popupyes = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnStatusPopupYes']");

	//QC No
	
	public static By QCNo = By.xpath("(//*[text()='Scan and Material Return QC NO'])[1]");
}
