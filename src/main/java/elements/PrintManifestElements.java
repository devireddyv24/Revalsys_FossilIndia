package elements;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;



import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class PrintManifestElements {

	public static File fi;
	PrintManifestElements Element;
	CommonUtils Data;

	public static By Username = By.xpath("//*[@name='txtUserName']");
	public static By Password = By.xpath("//*[@name='txtPassword']");
	public static By Modules = By.xpath("(//*[text()='Modules'])[1]");
	public static By siteactivity = By.xpath("(//*[text()='Site Activity'])[1]");
	public static By printmanifest = By.xpath("(//*[text()='Print Manifest'])[1]");
	public static By searchfield = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_txtSearch'])");
	public static By courierdropdown = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCourier']");
	public static By fromdate = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStartDate']");
	public static By todate = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtEndDate']");
	public static By searchbutton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']");
	public static By Manifestfilenmae = By.xpath("(//*[@class='tbl-alink'])[1]");
	public static By ManifestCreated = By.xpath("(//*[@class='spndates'])[1]");
	public static By PartnerCourierName = By.xpath("(//*[@class='spndates'])[2]");
	public static By ManifestDownloaded = By.xpath("(//*[@class='spndates'])[3]");
	public static By TotalOrderCount = By.xpath("(//*[@class='spndates'])[4]");
	public static By Downloadlink = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnTitle'])");
	public static By Nomanifestmsg = By.xpath("//*[text()='No manifests available.']");
	public static By invalidsearchword = By.xpath("//*[text()='Invalid search word.']");
	public static By leftcontainer = By.xpath("//*[@class='left_container']");
	public static By triggermanifest = By.xpath("//*[text()='Trigger Manifest']");
	public static By result1 = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvInVoiceOrders_ctl02_chkInvoice']");
	public static By Triggermanifestbutton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkTriggerManifest']");
	public static By Triggermanifestsuccess = By.xpath("//*[text()='Manifest triggered successfully.']");
	public static By submit = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_btnSubmit'])[1]");
	public static By menuicon = By.xpath("(//*[@class='menuicon'])[1]");
	public static By helpicon = By.xpath("(//*[@id='anchelp-icon'])[1]");
	public static By menuicontop = By.xpath("//*[@id='ctl00_hAncLogo']");
	public static By editclick = By.xpath("//*[@id='ctl00_hAncLogo']");
	public static By statussearch = By.xpath("((//*[@class='spndates spnorderstatus']))[1]");
	public static By editbtton = By.xpath("(//*[text()='Edit'])[2]");
	public static By OMS = By.xpath("//*[text()='Order Management']");
	public static By couriernameget = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblCourierName']");
	public static By closebutton = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose'])");
	public static By Pages = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblPaging']");
	public static By Next = By.xpath("//*[@class='previousrecordbtnroundedright']");
	public static By Previous = By.xpath("//*[@class='previousrecordbtnrounded']");
	public static By Last = By.xpath("//*[@title='last']");
	public static By First = By.xpath("//*[@title='First']");
	public static By Pagenumber = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtPage']");
	public static By PageSize = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtPageSize']");
	public static By ItemSize = By.xpath("//*[@class='grid_color1']");
	public static By NextButton = By.xpath("//*[text()=' next ']");
	public static By GoButton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnGo']");
	public static By result1manifest = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvInVoiceOrders_ctl02_chkInvoice']");
}
