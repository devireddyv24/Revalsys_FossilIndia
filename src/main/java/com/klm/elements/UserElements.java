package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class UserElements {

	@FindBy(how = How.XPATH,using = "(//*[text()='Administration'])[1]")    
	public WebElement Administration;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Users']")    
	public WebElement usermodule;
	
	@FindBy(how = How.XPATH,using = "//*[@class='headding_text']")    
	public WebElement viewuser;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")    
	public WebElement searchtextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")    
	public WebElement searchbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='leftmenu_link']")    
	public WebElement adduserbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")    
	public WebElement helpbutton;
	
	@FindBy(how = How.XPATH,using = "//body[1]/form[1]/div[6]/div[1]/div[1]/div[1]/div[1]/span[2]/div[1]/strong[1]")    
	public WebElement helpcontent;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")    
	public WebElement pagenation;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvViewusers_ctl02_lnkbtnEdit']")    
	public WebElement editbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvViewusers_ctl02_lnkBtnDelete']")    
	public WebElement deletebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='view-spncheck']")    
	public WebElement enabled;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnGo']")    
	public WebElement pagenationgobutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblTitle']")    
	public WebElement edituserpage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblTitle']")    
	public WebElement adduserpage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtUserName']")    
	public WebElement usernametextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtFirstName']")    
	public WebElement firstnametextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtLastName']")    
	public WebElement lastnametextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtInitialName']")    
	public WebElement nicknametextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtUserEmail']")    
	public WebElement emailnametextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPassword']")    
	public WebElement passwordnametextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtRTPassword']")    
	public WebElement retypepasswordnametextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_divPartnerOrderPartnerddl']")    
	public WebElement selectpartnerdropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkUserDisable']")    
	public WebElement userdisabledcbeckbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvSite_ctl02_chkSiteName']")    
	public WebElement DepartmentNamecheckbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvSite_ctl02_ddlRole']")    
	public WebElement selectroledropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_dtlPartnerOrderPartner_ctl00_chkPartnerUserPartnerId']")    
	public WebElement selectpartnercheckbox;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='small-btn'])[1]")    
	public WebElement selectpartnerselectbutton;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='small-btn'])[2]")    
	public WebElement selectpartnerclosebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")    
	public WebElement savebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")    
	public WebElement saveclosebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")    
	public WebElement closebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")    
	public WebElement addhelpbutton;
	
	@FindBy(how = How.XPATH,using = "//body[1]/form[1]/div[6]/div[1]/div[1]/div[1]/div[1]/span[2]/div[1]/strong[1]")    
	public WebElement addhelpcontent;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter user name']")    
	public WebElement usernameerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter first name.']")    
	public WebElement firstnameerrormessage;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter email.']")    
	public WebElement emailnameerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter password.']")    
	public WebElement passwordrrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Retype password.']")    
	public WebElement retypepasswordrrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please select atleast one department.']")    
	public WebElement departmentrrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please select role']")    
	public WebElement rolerrormessage;
	
	
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")    
	public WebElement edithelpbutton;
	
	@FindBy(how = How.XPATH,using = "//body[1]/form[1]/div[6]/div[1]/div[1]/div[1]/div[1]/span[2]/div[1]/strong[1]")    
	public WebElement edithelpcontent;
	
	@FindBy(how = How.XPATH,using = "//*[text()='User inserted successfully']")    
	public WebElement adduserpageinsertedsuccessfully;
	
	@FindBy(how = How.XPATH,using = "//*[text()='User inserted successfully']")    
	public WebElement viewadduserpageinsertedsuccessfully;

	@FindBy(how = How.XPATH,using = "//*[text()='User updated successfully']")    
	public WebElement edituserpageupdatedsuccessfully;
	
	@FindBy(how = How.XPATH,using = "//*[text()='User updated successfully']")    
	public WebElement viewedituserpageupdatedsuccessfully;
	
	@FindBy(how = How.XPATH,using = "//*[text()='shekar']")    
	public WebElement username;
	
	@FindBy(how = How.XPATH,using = "//*[text()='E-Mail: shekar@gmail.com ']")    
	public WebElement email;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[1]")    
	public WebElement created;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[2]")    
	public WebElement updated;
	
	@FindBy(how = How.XPATH,using = "//*[text()='User Deleted Successfully.']")    
	public WebElement DeletedSuccessfully;
	
	@FindBy(how = How.XPATH,using = "//*[text()='shekar t']")    
	public WebElement profilename;
	
	@FindBy(how = How.XPATH,using = "//*[@class='profilelink']")    
	public WebElement profilebutton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No users available.']")    
	public WebElement NOUSERerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvViewusers_ctl02_lnkbtnTitle']")    
	public WebElement allresults;
	
	@FindBy(how = How.XPATH,using = "//*[text()='User name already exists.']")    
	public WebElement Usenamealreadyexistserrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_lnkbtnSignOut']")    
	public WebElement logout;
	
	@FindBy(how = How.XPATH,using = "//*[@name='txtUserName']")    
	public WebElement signinusername;
	

	@FindBy(how = How.XPATH,using = "//*[@name='txtPassword']")    
	public WebElement signpassword;
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")    
	public WebElement signin ;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid User credentials.']")    
	public WebElement InvalidUsercredentialserrormessage ;
	
	@FindBy(how = How.XPATH,using = "//*[text()='E-Mail: shekar333@gmail.com ']")    
	public WebElement updatedresults ;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Roletest']")    
	public WebElement addedrole ;
	
	
	
	//Roles Elements
	
	@FindBy(how = How.XPATH,using = "//*[text()='Roles']")    
	public WebElement Rolemodule;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='leftmenu_link'])")    
	public WebElement AddRolebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkActive']")    
	public WebElement rolepublishcheckbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtRoleName']")    
	public WebElement rolenametextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rpRootModules_ctl01_gvPermissions_ctl02_chkModule']")    
	public WebElement usercheckbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rpRootModules_ctl01_gvPermissions_ctl03_chkModule']")    
	public WebElement rolecheckbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")    
	public WebElement rolesavebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")    
	public WebElement rolesaveclosebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_hAncLogo']")    
	public WebElement RevalLogo;
	
	
}
