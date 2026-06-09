package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Site_Default_elements {
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")     // written by sasikanth
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Mangement'])")
	public WebElement Site_Management;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Default'])")
	public WebElement site_default_module;
	
	@FindBy(xpath="//*[text()='Modules']")
	public WebElement Modules;
	
	@FindBy(xpath="//*[@id='ModuleManageInput']")
	public WebElement Modulessearchtxt;
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSiteDefault']")
	public WebElement shipping_charges_Apply_limit;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSiteDefault']")
	public WebElement welcomeprice_Apply_limit;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlDay']")
	public WebElement dropdown_effective_day;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='23'])")
	public WebElement dropdown_value1_effectivedate;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='11'])")
	public WebElement dropdown_value2_effectivedate;
	
	

	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlMonth']")
	public WebElement  dropdown_effective_month;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Dec'])")
	public WebElement dropdown_value1_effectivemonth;
	

	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlYear']")
	public WebElement dropdown_effective_year;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='2022'])")
	public WebElement dropdown_value1_effectiveyear;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='2023'])")
	public WebElement dropdown_value2_effectiveyear;
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlHours']")
	public WebElement dropdown_effective_hours;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='10'])")
	public WebElement dropdown_value1_effectivehrs;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlMins']")
	public WebElement dropdown_effective_minutes;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='50'])")
	public WebElement dropdown_value1_effectivemins;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlMeridian']")
	public WebElement dropdown_effective_meridian;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='AM'])")
	public WebElement dropdown_value1_effectivemeri;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSubmit']")
	public WebElement submit_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement successmsg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPublish']")
	public WebElement Publish_checkbox;
	

	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Save']")
	public WebElement  save;
	
	

	@FindBy(how = How.XPATH,using = "//*[@id='gvHomePageTemplateImage_ctl01_chkSelectAllCheckboxes']")
	public WebElement  All_checkbox;
	
	

	@FindBy(how = How.XPATH,using = "//*[@id='gvHomePageTemplateImage_ctl02_chkImage']")
	public WebElement  singlebox_checkbox;
	
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPage']")
	public WebElement  Page_number;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPageSize']")
	public WebElement  Page_size;
	
	@FindBy(how = How.XPATH,using = "//*[@class='uparrow']")
	public WebElement  uparrow_pagenumber;
	
	@FindBy(how = How.XPATH,using = "//*[@class='downarrow']")
	public WebElement  downarrow_pagenumber;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='downarrow'])[2]")
	public WebElement  uparrow_pagesize;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='uparrow'])[2]")
	public WebElement  downarrow_pagesize;
	
	
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='icon-edit'])[1]")
	public WebElement EDIT;  
	
	
	
	
	@FindBy(how = How.XPATH,using = "//span[text()='Delete']")
	public WebElement delete_btn;

	@FindBy(how = How.XPATH,using = "//*[@class='spnHelp']")
	public WebElement HELP;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement  search_bar;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement  search_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClearAll']")
	public WebElement  ClearAll_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement  Extract_button;
	
	
	
	
	@FindBy(how = How.XPATH,using = "(//span[text()='Delete'])[2]")
	public WebElement  delete_button;

	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Save'])")
	public WebElement Save_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_divSaveClose']")
	public WebElement SaveAndClose_btn;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose'])")
	public WebElement Close_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnGo']")             // written by sasikanth
	public WebElement Go_button;
	
	@FindBy(how = How.XPATH,using = "//*[@alt='header-search']")
	public WebElement Search_icon;

	@FindBy(how = How.XPATH,using = "//*[@id='headerInput']")
	public WebElement Search_txt;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='card-img-top'])[1]")
	public WebElement Home_Mens_First_Product;
}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	