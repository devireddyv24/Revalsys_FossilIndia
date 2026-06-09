package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Reason_Code_elements {
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Mangement'])")
	public WebElement Site_Management;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Reason Code'])")
	public WebElement Reason_code_module;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Reason']")
	public WebElement Add_reason;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPublish']")
	public WebElement Publish_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtReasonName']")
	public WebElement Reason_name_field;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtReasonCode']")
	public WebElement Reason_code;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlReasonType']")
	public WebElement Reason_type_dropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Cancel'])")
	public WebElement dropdown_value1_cancel;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Return'])")
	public WebElement dropdown_value2_return;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='General'])")
	public WebElement dropdown_value3_general;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='On Hold'])")
	public WebElement dropdown_value4_onhold;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Verified'])")
	public WebElement dropdown_value5_verified;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='COD Cancel'])")
	public WebElement dropdown_value6_codcancel;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Refund Initiated'])")
	public WebElement dropdown_value7_Refundinitiated;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtThirdPartyReasonCode']")
	public WebElement Third_party_reasoncode;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtShortDescription']")
	public WebElement  Short_Description;


	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPage']")
	public WebElement  Page_number;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPageSize']")
	public WebElement  Page_size;
	
	@FindBy(how = How.XPATH,using = "//*[@class='uparrow']")
	public WebElement  uparrow_pagenumber;
	
	@FindBy(how = How.XPATH,using = "//*[@class='downarrow']")
	public WebElement  downarrow_pagenumber;
	
	
	
	
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@class='icon-edit']")
	public WebElement EDIT;  
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Submit'])")
	public WebElement SUBMIT;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvReason_ctl02_lnkbtnEdit']")
	public WebElement EDIT1;

	@FindBy(how = How.XPATH,using = "//*[@class='spnHelp']")
	public WebElement HELP;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement  search_bar;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement  search_button;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Delete'])")
	public WebElement  delete_button;

	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Save'])")
	public WebElement Save_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Save & Close']")
	public WebElement SaveAndClose_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement Save_and_close_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Close'])")
	public WebElement Close_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnGo']")
	public WebElement Go_button;
	
}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	