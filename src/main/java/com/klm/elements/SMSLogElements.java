package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class SMSLogElements {

	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Site Activity']")
	public WebElement siteactivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='SMS Log']")
	public WebElement SMSLog;
	
	@FindBy(how = How.XPATH,using = "//*[@class='page-heading']")
	public WebElement SMSLogPage;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement SearchWord;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSentSms']")
	public WebElement SMSSent;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement ExtractButton;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")
	public WebElement StartDate;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEndDate']")
	public WebElement EndDate;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
	public WebElement HelpButton;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_btnSearch")
	public WebElement SearchButton;
	
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$btnGo")
	public WebElement GoButton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='viewpage-tbl']")
	public WebElement GridTable;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No SMS Log available.']")
	public WebElement NoRecords;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")
	public WebElement searchBox;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")
	public WebElement PagingTab;

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[3]")
	public WebElement SMSCreatedDate;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvSMSLog_ctl02_lnkbtnEdit']")
	public WebElement EditButton;

	@FindBy(how = How.XPATH,using = "//*[text()='View SMS Log Details']")
	public WebElement ViewSMSLog;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='viewpro-details']//span[3])[1]")
	public WebElement SMSYesorNo;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid Start date.']")
	public WebElement InvlidStartDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Start date should not be greater than Current date.']")
	public WebElement FutureDate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_imgtoCalendar']")
	public WebElement StartDatecalanderImage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid End date.']")
	public WebElement InvlidEndDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='End date should be greater than or equal to Start date.']")
	public WebElement FutureEndDate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_img2']")
	public WebElement EndDatecalanderImage;
	
	@FindBy(how = How.XPATH,using = "//*[@class='close_icon']")
	public WebElement CloseButton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select Start date.']")
	public WebElement WithoutStartDate;
	

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPaging']")
	public WebElement Pages;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnNext']")
	public WebElement NextButton;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Previous ']")
	public WebElement Previous;
	
	@FindBy(how = How.XPATH,using = "//*[@title='last']")
	public WebElement Last;
	
	@FindBy(how = How.XPATH,using = "//*[@title='First']")
	public WebElement First;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPage']")
	public WebElement Pagenumber;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPageSize']")
	public WebElement PageSize;
	
	@FindBy(how = How.XPATH,using = "//*[@class='grid_color1']")
	public WebElement ItemSize;
}
