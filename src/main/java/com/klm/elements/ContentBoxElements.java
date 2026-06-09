package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class ContentBoxElements {

	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Modules']")
	public WebElement Modules;
	
	@FindBy(how = How.XPATH,using = "//*[text()='ContentBox']")
	public WebElement ContentBox;
	
	@FindBy(how = How.XPATH,using = "//*[text()='View ContentBox']")
	public WebElement ViewContentPage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add ContentBox']")
	public WebElement AddContentBox;

	@FindBy(how = How.XPATH,using = "//*[@class='headding_text']")
	public WebElement AddContentBoxPage;

	@FindBy(how = How.XPATH,using = "//*[@class='save_icon']")
	public WebElement SaveButton;

	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lbnSaveClose")
	public WebElement SaveandClose;
	
	@FindBy(how = How.XPATH,using = "//*[@class='close_icon']")
	public WebElement CloseButton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anchelp-icon']")
	public WebElement HelpButton;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$btnSearch")
	public WebElement SearchButton;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtSearch")
	public WebElement SearchFeild;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_chkPublish")
	public WebElement Publish;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtContentBoxName")
	public WebElement ContentBoxName;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$ddlBoxType")
	public WebElement Boxtype;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$btnGo")
	public WebElement GoButton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='viewpage-tbl']")
	public WebElement GridTable;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Content box details available.']")
	public WebElement NoRecords;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPaging']")
	public WebElement Pages;
	

	@FindBy(how = How.XPATH,using = "//*[@title='Next ']")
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
	
	@FindBy(how = How.XPATH,using = "//*[text()='Content box details are updated successfully.']")
	public WebElement Contentboxsuccessmsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='ContentBox Deleted successfully']")
	public WebElement ContentboxDelsuccessmsg;
	
	
}
