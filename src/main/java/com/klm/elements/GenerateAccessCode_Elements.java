package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import utils.CommonUtils;

public class GenerateAccessCode_Elements {
	
	@FindBy(xpath="//*[text()='Modules']")
	public WebElement Modules;
	
	@FindBy(xpath="//*[text()='Site Activity']")
	public WebElement SiteActivity;
	
	@FindBy(xpath="//*[text()='Generate Access Code']")
	public WebElement Generate_Access_Code;
	
	@FindBy(xpath="(//*[text()='Customer Management'])[2]")
	public WebElement Customer_management;
	
	@FindBy(xpath="(//*[@id='ctl00_ContentPlaceHolder1_txtSearchWord'])[1]")
	public WebElement Searchbar_CM;
	
	@FindBy(xpath="(//*[@id='ctl00_ContentPlaceHolder1_btnSearch'])[1]")
	public WebElement SearchbTN_CM;
	
	@FindBy(xpath="(//*[@id='ctl00_ContentPlaceHolder1_gvStoreCustomers_ctl02_lnkbtnEdit'])[1]")
	public WebElement eDITbTN_CM;
	
	@FindBy(xpath="(//*[@id='ancGenral'])[1]")
	public WebElement GeneralAct_CM;
	
	@FindBy(xpath="(//*[@id='ctl00_ContentPlaceHolder1_ddlStoreCustomerStatus'])[1]")
	public WebElement Status_CM;
	
	@FindBy(xpath="(//*[@id='ctl00_ContentPlaceHolder1_lbnSave'])[1]")
	public WebElement Save_CM;

	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lbtnViewAssociatedCoupon']")
	public WebElement View_Access_code;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_fudProductUpload']")
	public WebElement Upload_file;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnUpload']")
	public WebElement upload_btn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_Button2']")
	public WebElement Go_btn;
	
	@FindBy(xpath="(//*[@class='gridveiw-block'])[1]")
	public WebElement Grid;
	
	@FindBy(xpath="(//*[@class='SuccessMsg'])[1]")
	public WebElement success_msg;
	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lbtnSampleProductUpload']")
	public WebElement Sample_file;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_gvCourierUpload_ctl02_lnkOriginalFile'][1]")
	public WebElement Download_originalfile;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_gvCourierUpload_ctl02_lnkDownloadSuccessDetail'][1]")
	public WebElement Download_successfile;
	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_gvCourierUpload_ctl02_lnkDownloadError'][1]")
	public WebElement Download_Errorfile;
	
	@FindBy(xpath="//*[text()='Help']")
	public WebElement Help;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lbtnAssociatedCoupon'][1]")
	public WebElement General;
	
	@FindBy(xpath="//*[@id='ctl00$ContentPlaceHolder1$txtCustomerCouponSearch'][1]")
	public WebElement Search;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnCustomerCouponSearch'][1]")
	public WebElement Search_btn;
	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnGo'][1]")
	public WebElement Extract_btn;
	

	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_gvCouponResults_ctl02_lbtnResendEmailCode'][1]")
	public WebElement ResendEmail_btn;
	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_gvCouponResults_ctl02_lbtnEnableDisableCodeAction'][1]")
	public WebElement Disable_btn;
	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_gvCouponResults_ctl03_lbtnEnableDisableCodeAction'][1]")
	public WebElement Enable_btn;
	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
	public WebElement Closebtn;
	
	@FindBy(xpath="(//*[contains(text(),'sasikanth.v@revalsys.in')])//following::td[1]/span")
	public WebElement Accesscode;
	
	@FindBy(xpath="(//*[contains(text(),'sasikanth.v@revalsys.in')])//following::td[2]")
	public WebElement Yes_No;
	
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	public WebElement Success_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid File '])[1]")
	public WebElement Invalidfile_ErrorMessage;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid headers in file (or) Invalid file. '])[1]")
	public WebElement InvalidReason_ErrorMessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Upload the files with extension .xls or .xlsx only.']")
	public WebElement Invalidformat_ErrorMessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please select a  file with extension .xls or .xlsx']")
	public WebElement SelectFile_ErrorMessage;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Completed '])[1]")
	public WebElement CompletedStatus;
	
	
	@FindBy(how = How.XPATH,using = "(//*[contains(text(),'ValidData')])[1]")
	public WebElement FilenameValid;
	
	@FindBy(how = How.XPATH,using = "(//*[contains(text(),'InValidData')])[1]")
	public WebElement FilenameInvalid;
	
	@FindBy(how = How.XPATH,using = "(//*[contains(text(),'No Records Found!')])[1]")
	public WebElement InvalidDataErrormsg;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Access denied. ']")
	public WebElement AccessDeniedErrormsg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Modules'])[2]")
	public WebElement Dashboard;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='email'])")
	public WebElement EMAILUI;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='text'])[1]")
	public WebElement MOBILEUI;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='password'])[1]")
	public WebElement PASSWORDUI;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='text'])[2]")
	public WebElement ACCESSCODEUI;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Submit'])")
	public WebElement SubmitbTNUI;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid Email.'])")
	public WebElement Invalidmailerrui;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid Mobile Number.'])")
	public WebElement Invalidmobileerrui;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])[1]")
	public WebElement Blankmailerrui;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])[2]")
	public WebElement Blanknumberrrui;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Email address*']")
	public WebElement Email_Astersik;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Mobile number*']")
	public WebElement Mobile_Astersik;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Access denied. ']")
	public WebElement Accessdeniedui;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])[4]")
	public WebElement Blankaccesscodeui;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Access code*']")
	public WebElement Accesscode_Astersik;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Password*']")
	public WebElement Password_Astersik;


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
