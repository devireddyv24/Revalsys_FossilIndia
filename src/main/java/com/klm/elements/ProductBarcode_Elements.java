package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class ProductBarcode_Elements {
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")    
	public WebElement SiteActivity;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ModuleManageInput']")    
	public WebElement SiteActivitysearchtextbox;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Product BarCode Upload']")    
	public WebElement Product_BarCode_Uploadmodule;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Order Management']")    
	public WebElement OrderManagement;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Order Scan for RTS-Invoice']")    
	public WebElement Order_Scan_for_RTSInvoice;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']")    
	public WebElement ordernumbersearch;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")    
	public WebElement searchbtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")    
	public WebElement submitbtn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='headding_text']")    
	public WebElement viewProduct_BarCode_Uploadpage;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='grid_color1'])")    
	public List<WebElement> ExistedRecords;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbtnSampleProductGSTUpload'])")    
	public  WebElement SampleFilebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnAddEmployee'])")    
	public  WebElement AddProductBarcodebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_fudCourierMasterFile'])")    
	public  WebElement UploadFile;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_chkIsPublish'])")    
	public  WebElement publish_checkbox;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave'])")    
	public  WebElement savebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose'])")    
	public  WebElement closebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtSearch'])")    
	public  WebElement searchbar;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_btnGo'])")    
	public  WebElement Gobtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='anchelp-icon'])")    
	public  WebElement Helpbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnNext'])")    
	public  WebElement Nextbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnLast'])")    
	public  WebElement DoubleNextbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnPrevious'])")    
	public  WebElement Previousbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='downarrow'])[2]")    
	public  WebElement DownArrowbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='uparrow'])[2]")    
	public  WebElement Uparrowbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnFirst'])")    
	public  WebElement DoublePreviousbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtPage'])")    
	public  WebElement PageInputtext;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtPageSize'])")    
	public  WebElement RecordInputtext;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='menuicon'])")    
	public  WebElement Toggle;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvProductGSTUpload_ctl02_lnkOriginalFile'])")    
	public  WebElement Originalfilebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvProductGSTUpload_ctl02_lnkDownloadSuccessDetail'])")    
	public  WebElement Successfilebnt;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblError'])")    
	public  WebElement FileexistsErrormsg;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvProductGSTUpload_ctl02_lnkDownloadError'])")    
	public  WebElement Errorfilebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Go To Main Menu'])")    
	public  WebElement Gotofilebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblSuccess'])")    
	public  WebElement successmsg;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates total-records'])[1]")    
	public  WebElement TotalRecords;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates error-records'])[1]")    
	public  WebElement ErrorRecords;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[1]")    
	public  WebElement UploadedDate_Time;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rfvItemMasterFile'])[1]")    
	public  WebElement Errormsg_withoutfile;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_revItemMasterFile'])[1]")    
	public  WebElement InvalidFileErrormsg_withoutfile;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='input-label-title'])[1]")    
	public  WebElement selectfile_wateramark;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[3]")    
	public  WebElement FileProcess_Status;

	
	@FindBy(how = How.XPATH,using = "(//*[@class='menuicon'])")    
	public  WebElement MenuPanel;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Go To Main Menu'])")    
	public  WebElement Mainmenu;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_uscHelp_tdHelp'])")    
	public  WebElement ViewHelp;

	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtStoreOrderNumber']")    
	public WebElement ordernumber_rts_search;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSearch']")    
	public WebElement scan_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblSKU']")    
	public WebElement Barcode;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_chkStoreOrderNumer']")    
	public WebElement checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSubmit']")    
	public WebElement submit_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")    
	public WebElement downloadorder_btn;
	
	@FindBy(how = How.XPATH,using = "//img[contains(@src,'/assets/images/header-icons/search-desktop.svg')]")
	public WebElement Search_icon;
	
	@FindBy(how = How.XPATH,using = "//*[@id='headerInput']")
	public WebElement Search_txt;
	
	
	
	
	@FindBy(xpath="//*[@id='ModuleManageInput']")
	public WebElement Modulessearchtxt;
	
	
	
	
	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary btn-block prime-yellow-btn w-100']")
	public WebElement Add_To_Bag;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary btn-block prime-yellow-btn w-100']")
	public WebElement Go_To_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='price-tag text-start'])[1]//following::select[1]")
    public WebElement Quantity;

	@FindBy(how = How.XPATH, using = "//*[@id='btn-chkout']")
	public WebElement Proceed_To_check_Out;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-outline-primary text-14 w-100 font-600 plus-icon']")
	public WebElement Add_New_Address;

	@FindBy(how = How.XPATH, using = "//*[@id='shipping-first-name']")
	public WebElement Add_New_Address_Receivers_Name;

	@FindBy(how = How.XPATH, using = "(//*[@id='shipping-address'])[2]")
	public WebElement Add_New_Address_Full_address;

	@FindBy(how = How.XPATH, using = "//*[@id='shipping-zip-code']")
	public WebElement Add_New_Address_Pincode;

	@FindBy(how = How.XPATH, using = "//*[@id='shipping-phone-number']")
	public WebElement Add_New_Address_Phone_No;

	@FindBy(how = How.XPATH, using = "//*[@id='viewcart']")
	public WebElement Bag_Icon;

	@FindBy(how = How.XPATH, using = "//*[@class='remove-icon']")
	public WebElement Product_Removal_From_Bag;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary']")
	public WebElement Product_Removal_From_Bag_Yes;

	@FindBy(how = How.XPATH, using = "//*[text()='Save & use this address']")
	public WebElement Add_New_Address_Save;

	@FindBy(how = How.XPATH, using = "(//*[@name='markerType1'])[1]")
	public WebElement Choose_Address;

	@FindBy(how = How.XPATH, using = "//*[@class='col-lg-7 btn btn-primary p-2 prime-yellow-btn']")
	public WebElement Continue_To_Payment;

	@FindBy(how = How.XPATH, using = "//*[@id='netbanking']")
	public WebElement Net_Banking;
	
	
	@FindBy(how = How.XPATH, using = "//*[@id='wallet']")
	public WebElement Wallet;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Back'])[1]")
	public WebElement Cancel_transaction_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='PAYMENT FAILURE']")
	public WebElement Payment_failure_msg;

	@FindBy(how = How.XPATH, using = "//*[text()='Make Payment']")
	public WebElement Make_Payment;

	@FindBy(how = How.XPATH, using = "(//*[text()='Back'])[1]")
	public WebElement Make_Payment_Back_Btn;
	@FindBy(how = How.XPATH, using = "//*[text()='PAYMENT FAILURE']")
	public WebElement Payment_Cancelled_Msg;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Airtel Money'])")
	public WebElement Net_Banking_Andra_Bank;

	@FindBy(how = How.XPATH, using = "(//*[text()='PROCEED'])[2]")
	public WebElement Net_Banking_Andra_Bank_Submit;
	
	@FindBy(how = How.XPATH, using = "//*[@id='OTP']")
	public WebElement EntetOTP;
	
	@FindBy(how = How.XPATH, using = "//*[@alt='close-circle']")
	public WebElement CloseReviewpopup;


	@FindBy(how = How.XPATH, using = "//*[@id='username']")
	public WebElement Net_Banking_Andra_Bank_UserID;

	@FindBy(how = How.XPATH, using = "//*[@id='password']")
	public WebElement Net_Banking_Andra_Bank_Password;

	@FindBy(how = How.XPATH, using = "//*[@class='cmn-btn otp-cmn-btn']")
	public WebElement Net_Banking_Andra_Bank_login_Btn;

	@FindBy(how = How.XPATH, using = "//*[@class='cmn-btn form-btn-space full-width btn-full']")
	public WebElement Simulate_Success_Btn;

	@FindBy(how = How.XPATH, using = "(//*[@class='left'])[1]")
	public WebElement Payment_Cancel_Arrow;

	@FindBy(how = How.XPATH, using = "//*[text()=' Thank you for Your order!']")
	public WebElement Thank_You_msg;

	
	
	
	
	
	
}
