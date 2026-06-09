package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class EmailTemplateElements {
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "//*[@class='header-menuicon-siteactivity']")
	public WebElement siteactivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Email Templates']")
	public WebElement Email_Templates;
	
	@FindBy(how = How.XPATH,using = "//*[@class='page-heading']")
	public WebElement ViewEmailTemplatesPage;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement SearchWord;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")
	public WebElement Pagination;
	
	@FindBy(how = How.XPATH,using = "//*[@class='viewpage-tbl']")
	public WebElement GridTable;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No EmailTemplates available.']")
	public WebElement NoRecords;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")
	public WebElement searchBox;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
	public WebElement HelpButton;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_btnSearch")
	public WebElement SearchButton;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$btnGo")
	public WebElement GoButton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvEmailTemplates_ctl02_lnkbtnTitle']")
	public WebElement NameInGrid;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvEmailTemplates_ctl02_lnkbtnEdit']")
	public WebElement EditButton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Edit Email Template']")
	public WebElement EditPage;
	
	@FindBy(how = How.XPATH,using = "//*[@class='SuccessMsg']")
	public WebElement SucessMessage;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lnkbtnSave")
	public WebElement SaveButton;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lbnSaveClose")
	public WebElement SaveandCloseButton;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lnkbtnClose")
	public WebElement CloseButton;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtCC")
	public WebElement CCField;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtBCC")
	public WebElement BCCField;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtSubject")
	public WebElement Subject;
	
	@FindBy(how = How.XPATH,using = "//*[text()='EmailLog']")
	public WebElement EmailLog;
	
	@FindBy(how = How.XPATH,using = "//*[@class='login-title']")
	public WebElement Login_Page;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSubject']")
	public WebElement EmailLog_Subject;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lnkbtnCancel")
	public WebElement EmailLogClose;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='view-pro-details noviewimg'])[1]")
	public WebElement Email_Log_Grid;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvEmailLog_ctl02_lnkbtnEdit']")
	public WebElement EmailLog_EditButton;

//	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
//	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPaging']")
	public WebElement Pages;
	
	@FindBy(how = How.XPATH,using = "//*[@class='previousrecordbtnroundedright']")
	public WebElement Next;
	
	@FindBy(how = How.XPATH,using = "//*[@class='previousrecordbtnrounded']")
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
	
	@FindBy(how = How.XPATH,using = "//*[text()=' next ']")
	public WebElement NextButton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblCC']")
	public WebElement EmailLogCC;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblBCC']")
	public WebElement EmailLogBCC;
}
