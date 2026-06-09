package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class ReturnConfigurationElements {

	@FindBy(how = How.XPATH,using = "(//*[text()='Modules'])[1]")    
	public WebElement Modules;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ModuleManageInput']")    
	public WebElement Modulessearchtextbox;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Return Configuration']")    
	public WebElement Return_Configurationmodule;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")    
	public WebElement SiteActivity;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")    
	public WebElement SiteActivitysearchtextbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Order Management']")    
	public WebElement OrderManagement;

	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Return Orders'])[1]")    
	public WebElement ReturnOrders;
	
	
	@FindBy(how = How.XPATH,using = "//*[@class='headding_text']")    
	public WebElement viewreturnconfigurationpage;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearchword']")    
	public WebElement searchwordtextbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")    
	public WebElement searchbutton;
	
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")    
	public WebElement helpbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_uscHelp_tdHelp']")    
	public WebElement helpcontent;

	
	@FindBy(how = How.XPATH,using = "//*[text()='No Return Configuration available.']")    
	public WebElement noReturnConfigurationerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid search word.']")    
	public WebElement Invalidsearchworderrormessage;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")    
	public WebElement pagenation;
	
	
	@FindBy(how = How.XPATH,using = "//*[@class='gridveiw-left gridview-left-nopadding']")    
	public WebElement Resultsdata;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_tblHomeMenu']")    
	public WebElement MainMenu;

	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvDefault_ctl02_lnkbtnEdit']")    
	public WebElement Editbtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSubmit']")    
	public WebElement Addnewslabtbtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnAllowedDays']")    
	public WebElement ReturnAlloweddays;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvReturnConfiguratiion_ctl02_txtMinAmt']")    
	public WebElement MinAmount;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvReturnConfiguratiion_ctl02_txtMaxAmt']")    
	public WebElement MaxAmount;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvReturnConfiguratiion_ctl02_ddlReturnOrderStatus']")    
	public WebElement ReturnconfigurationStatusdropdown;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvReturnConfiguratiion_ctl02_lblDeleteReturnConfiguration']")    
	public WebElement Deletebtn;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rfvSiteDefaultName']")    
	public WebElement EnterAlloweddaysErrormsg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvReturnConfiguratiion_ctl02_rfvMinimumamt']")    
	public WebElement EnterminamtErrormsg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")    
	public WebElement savebtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")    
	public WebElement saveandclosebtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")    
	public WebElement closebtn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Return']")    
	public WebElement Return;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Exchange']")    
	public WebElement Exchange;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")    
	public WebElement successmsg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")    
	public WebElement deletesmsg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")    
	public WebElement updatesuccessmsg;
	
}
