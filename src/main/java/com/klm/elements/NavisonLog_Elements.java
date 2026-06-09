package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class NavisonLog_Elements {

	@FindBy(how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")    
	public WebElement SiteActivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")    
	public WebElement SiteActivitysearchtextbox;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Navision Log']")    
	public WebElement Navisionmodule;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Order Management']")    
	public WebElement OrderManagement;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Return Orders'])[2]")    
	public WebElement ReturnOrders;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnPushOrders']")    
	public WebElement Pushorderomsbtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnPushReturnOrders']")    
	public WebElement Pushorderreturnbtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='aClose']")    
	public WebElement Pushorderclose;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")    
	public WebElement Extractbtn;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_sLblSearchMessage']")    
	public WebElement viewNavisionpage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearchword']")    
	public WebElement searchwordtextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlSAPProcess']")     
	public  List<WebElement> navisonprocessdropdownlist;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlSAPProcess']")    
	public WebElement navisonprocessdropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")    
	public WebElement searchbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClearAll']")    
	public WebElement clearallbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")    
	public WebElement helpbutton;
	
	@FindBy(how = How.XPATH,using = "//body[1]/form[1]/div[6]/div[1]/div[1]/div[1]/div[1]/span[2]/div[2]/strong[1]")    
	public WebElement helpcontent;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")    
	public WebElement fromdate;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEndDate']")    
	public WebElement todate;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']//following::img[1]")    
	public WebElement fromcalendericon;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEndDate']//following::img[1]")    
	public WebElement tocalendericon;

	
	@FindBy(how = How.XPATH,using = "//*[text()='From Date *']")    
	public WebElement mandatoryfromdate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='To Date *']")    
	public WebElement mandatorytodate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select Start date.']")    
	public WebElement selectstartdateerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select End date.']")    
	public WebElement selectenddateerrormessage;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='day selected today'])[2]")    
	public WebElement fromtodaydate;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='day selected today'])[3]")    
	public WebElement totodaydate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid from date.']")    
	public WebElement Invailedfromdate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid to date.']")    
	public WebElement Invailedtodate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='From date should not be greater than Current date.']")    
	public WebElement FromdategreatetanCurrentdateerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='To Date should not be greater than the Current Date.']")    
	public WebElement TodategreatetanCurrentdateerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Navision Log(s) available.']")    
	public WebElement nonavisonlogerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid search word.']")    
	public WebElement Invalidsearchworderrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select navision process.']")    
	public WebElement blanknavisionerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")    
	public WebElement pagenation;
	
	@FindBy(how = How.XPATH,using = "//*[text()='ReferenceNumber : ']")    
	public WebElement ReferenceNumber;
	
	@FindBy(how = How.XPATH,using = ("(//*[text()='ReferenceNumber : '])[1]"))    
	public WebElement ReferenceNumber1;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Date Processed:']")    
	public WebElement DateProcessed;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Upload Status:']")    
	public WebElement UploadStatus;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvSAPPIReport_ctl02_ancRequestXML'])[1]")    
	public WebElement showrequestxmllink;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvSAPPIReport_ctl02_ancRequestXML'])//following::div[1]/div[1]/div[1]/a")    
	public WebElement showrequestxmllink_order;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvSAPPIReport_ctl02_ancResponseXML'])[1]")    
	public WebElement showsuccessxmllink;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvSAPPIReport_ctl03_ancErrorResponseXML'])[1]")    
	public WebElement showerrorxmllink;
	
	@FindBy(how = How.XPATH,using = "//*[@class='gridveiw-left gridview-left-nopadding']")    
	public WebElement Resultsdata;
	
//	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_tblHomeMenu']")    
//	public WebElement MainMenu;
	
	
//	Ui Elements
	
	@FindBy(how = How.XPATH,using = "(//*[@class='navLink'])[1]")    
	public WebElement menlink;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='navLink'])[2]")    
	public WebElement womenlink;
	
//	@FindBy(how = How.XPATH,using = "(//*[text()='Book A Video Call'])[1]")    
//	public WebElement stores;
//	
//	@FindBy(how = How.XPATH,using = "(//*[text()='Stores'])[1]")    
//	public WebElement bookvediocall;
	
	
	
}
