package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class CourierApiLogElements {

	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
//	@FindBy(how = How.XPATH,using = "//*[@class='header-menuicon-siteactivity']")
//	public WebElement siteactivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='CourierAPI Log']")
	public WebElement CourierLog;
	
	@FindBy(how = How.XPATH,using = "//*[@class='page-heading']")
	public WebElement CourierLogPage;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement SearchWord;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCourierName']")
	public WebElement CourierName;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement ExtractButton;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")
	public WebElement FromDate;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEndDate']")
	public WebElement ToDate;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
	public WebElement HelpButton;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_btnSearch")
	public WebElement SearchButton;
	
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$btnGo")
	public WebElement GoButton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='viewpage-tbl']")
	public WebElement GridTable;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No CourierAPI Log available.']")
	public WebElement NoRecords;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")
	public WebElement searchBox;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")
	public WebElement PagingTab;

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[1]")
	public WebElement CourierCreatedDate;

	@FindBy(how = How.XPATH,using = "//*[text()='Select courier name.']")
	public WebElement WithoutCouierName;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClear']")
	public WebElement ClearAllButton;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='viewpro-details']//span[3])[1]")
	public WebElement CourierYesorNo;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid Start date.']")
	public WebElement InvlidFromDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Start date should not be greater than Current date.']")
	public WebElement FutureDate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_imgtoCalendar']")
	public WebElement FromDatecalanderImage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid End date.']")
	public WebElement InvlidToDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='End date should be greater than or equal to Start date.']")
	public WebElement FutureToDate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_img2']")
	public WebElement ToatecalanderImage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid search word.']")
	public WebElement InvalidSearchword;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select Start date.']")
	public WebElement WithoutFromDate;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Show Request XML'])[1]")
	public WebElement ShowRequestLink;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Show Response XML'])[1]")
	public WebElement ShowResponseLink;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Hide Request XML']")
	public WebElement HideRequestLink;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Hide Response XML']")
	public WebElement HideResponseLink;
	
	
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
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")
	public WebElement siteactivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
}

