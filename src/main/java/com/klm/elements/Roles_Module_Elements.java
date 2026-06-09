package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Roles_Module_Elements {
	
	@FindBy(how = How.XPATH,using="(//*[text()='Administration'])[1]")
	public WebElement Administration;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using="(//*[text()='Site Mangement'])[1]")
	public WebElement SiteManagement;
	
	@FindBy(how = How.XPATH,using="(//*[text()='Modules'])[1]")
	public WebElement Modules;
	
	@FindBy(how = How.XPATH,using="(//*[text()='Site Activity'])[1]")
	public WebElement SiteActivity;
	
	@FindBy(how = How.XPATH,using="(//*[text()='Roles'])[1]")
	public WebElement Roles_Module;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Add Role'])[1]")
	public WebElement Roles_Add_Role;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_chkActive")
	public WebElement Roles_Publish;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtRoleName")
	public WebElement Roles_Role_Name;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtDesc")
	public WebElement Roles_Description;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Users'])[1]/following::*[text()='View'][1]")
	public WebElement Roles_Users_View;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Users'])[1]/following::*[text()='Create'][1]")
	public WebElement Roles_Users_Create;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Users'])[1]/following::*[text()='Update'][1]")
	public WebElement Roles_Users_Update;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Users'])[1]/following::*[text()='Delete'][1]")
	public WebElement Roles_Users_Delete;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Users'])[1]/following::*[text()='Publish'][1]")
	public WebElement Roles_Users_Publish;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Users'])[1]/following::*[text()='Un Lock'][1]")
	public WebElement Roles_Users_Unlock;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lbnSaveClose")
	public WebElement SaveAndClose;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lblSuccess")
	public WebElement Success;
	
	@FindBy(how = How.ID,using = "ctl00_lnkbtnSignOut")
	public WebElement Logout;
	
	@FindBy(how = How.XPATH,using = "//*[@name='txtUserName']")
	public WebElement Login_Username;
	
	@FindBy(how = How.XPATH,using = "//*[@name='txtPassword']")
	public WebElement Login_Password;
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login_Login;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Users']")
	public WebElement Users_Module;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtSearch")
	public WebElement Search_field;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_button;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_gvViewusers_ctl02_lnkbtnEdit")
	public WebElement Users_Edit1;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$gvSite$ctl02$ddlRole")
	public WebElement Users_Roles_Dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement All_Modules;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='page-heading'])[1]")
	public WebElement PageHeading;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtStartDate")
	public WebElement FromDate;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$txtEndDate")
	public WebElement EndDate;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Publish'])[1]")
	public WebElement Publish;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='icon-edit'])[1]")
	public WebElement Edit;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='close_icon'])[1]")
	public WebElement Close;

	@FindBy(how = How.XPATH,using = "//*[text()='Extract']")
	public WebElement Extract;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Show in Menu']")
	public WebElement ShowInMenu;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Delete'])[1]")
	public WebElement Delete;
	
}
