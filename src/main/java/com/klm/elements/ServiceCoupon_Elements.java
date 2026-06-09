package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import utils.CommonUtils;

public class ServiceCoupon_Elements {
	
	@FindBy(xpath="//*[text()='Modules']")
	public WebElement Modules;
	
	@FindBy(xpath="//*[@id='ModuleManageInput']")
	public WebElement Modulessearchtxt;
	
	@FindBy(xpath="//*[text()='Service Coupons']")
	public WebElement ServiceCoupons;
	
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
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnGo1']")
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
	
	@FindBy(xpath="(//*[text()='Help'])[3]")
	public WebElement Help;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lbtnAssociatedCoupon'][1]")
	public WebElement General;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_txtServiceCouponSearch'][1]")
	public WebElement Search;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnCustomerCouponSearch'][1]")
	public WebElement Search_btn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnClearAll'][1]")
	public WebElement clearall_btn;

	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnExtract'][1]")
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
	
	@FindBy(how = How.XPATH,using = "//*[text()='(Please upload the file with the following header: Email*, Mobile*, CouponCode*, CouponValue*, Validity*)']")
	public WebElement Sug_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid File '])[1]")
	public WebElement Invalidfile_ErrorMessage;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates total-records'])[1]")    
	public  WebElement TotalRecords;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates error-records'])[1]")    
	public  WebElement ErrorRecords;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[2]")    
	public  WebElement UploadedDate_Time;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_chkIsPublish'])")    
	public  WebElement publish_checkbox;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnNext'])")    
	public  WebElement Nextbtn;
	
	
	@FindBy(xpath="(//img[@src='images/edit.gif'])[1]")
	public WebElement EditbtnDashboard;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnLast'])")    
	public  WebElement DoubleNextbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='menuicon'])")    
	public  WebElement MenuPanel;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Go To Main Menu'])")    
	public  WebElement Mainmenu;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnPrevious'])")    
	public  WebElement Previousbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='downarrow'])[2]")    
	public  WebElement DownArrowbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='uparrow'])[2]")    
	public  WebElement Uparrowbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_uscHelp_tdHelp'])")    
	public  WebElement ViewHelp;

	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnFirst'])")    
	public  WebElement DoublePreviousbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtPage'])")    
	public  WebElement PageInputtext;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtPageSize'])")    
	public  WebElement RecordInputtext;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='menuicon'])")    
	public  WebElement Toggle;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='input-label-title'])[1]")    
	public  WebElement selectfile_wateramark;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid headers in file (or) Invalid file. '])[1]")
	public WebElement InvalidReason_ErrorMessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Upload the files with extension .xls or .xlsx only.']")
	public WebElement Invalidformat_ErrorMessage;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[5]")    
	public  WebElement FileProcess_Status;
	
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
	
	@FindBy(xpath="(//*[text()='Service Coupon Dashboard'])")
	public WebElement serviceCouponsDashboard;
	
	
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


	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[2]/span")
	public WebElement CouponcodecolEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[3]/span")
	public WebElement CouponstatuscolEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[1]/span")
	public WebElement EmpEmailcolEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[3]/td[1]/span")
	public WebElement EmpEmailcolEditpage2;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[5]")
	public WebElement EmpEmailcolEditpage3;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[2]/span")
	public WebElement HRBPEmailcolEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[4]/span/span/input")
	public WebElement CouponSelecthcheckbox;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_gvCouponResults_ctl03_cbServiceCoupon']")
	public WebElement CouponSelecthcheckbox2;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[4]/td[5]/span/span/input")
	public WebElement CouponSelecthcheckbox3;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[4]")
	public WebElement EmailSentcolEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[6]/a")
	public WebElement EmailSentcolEditpage2;
	
	@FindBy(xpath="(//img[@src='Images/edit.gif'])[1]")
	public WebElement Editbtndetailpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_dvCustomer']/div/table/tbody/tr[2]/td[6]/a")
	public WebElement Editbtndetailpage2;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_rfvCouponComments']")
	public WebElement Pleaseentercommentserrormsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_txtCouponComments']")
	public WebElement Commentstxtbox;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_regTicketCommentes']")
	public WebElement Invalidcommentserrormsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnApprove']")
	public WebElement Approvebtn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_spnErrorMsg']")
	public WebElement Pleaseselctitemerrormsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement CouponApprovesuccmsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement CouponCancelsuccmsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement CouponRejectsuccmsg;
	
	
	@FindBy(xpath="//*[text()='No Records Found!']")
	public WebElement Norecordserrormsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
	public WebElement ApprovebtnEdit;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lnkbtnCancel']")
	public WebElement CancelbtnEdit;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lbtnSubmit']")
	public WebElement SubmitbtnApproveReject;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnReject']")
	public WebElement Rejectbtn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement Rejectbtnedit;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblCustomerEmail']")
	public WebElement CustomerEmailEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblEmployeeName']")
	public WebElement EmpNameEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblCouponCode']")
	public WebElement CouponcodeEditpage;
	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblEmployeeId']")
	public WebElement EmpIDEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblCouponValue']")
	public WebElement CouponValueEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_txtValidityDays']")
	public WebElement ValidityDaysEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lblCouponDays']")
	public WebElement CouponDaysEditpage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ddlCouponStatuses']")
	public WebElement CouponstatusEditpage;
	
	
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_txtMetaDescription']")
	public WebElement Descriptiontextbox;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_rvComments']")
	public WebElement DescriptiontErrmsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_txtServiceCouponSearch']")
	public WebElement couponsearchtextbox;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ddlCouponStatus']")
	public WebElement Couponstatusdropdown;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnCustomerCouponSearch']")
	public WebElement Searchbtn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnClearAll']")
	public WebElement Clearallbtn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement Extractbtn;
	
	@FindBy(how = How.XPATH, using = "//*[@id='promo']")
	public WebElement CouponText;
	
	
	@FindBy(how = How.XPATH, using = "//*[text()='Submit']")
	public WebElement Couponsubmitbtn;

	
	@FindBy(how = How.XPATH, using = "(//*[@class='ng-otp-input-wrapper wrapper'])/input[1]")
	public WebElement OTPText;

	@FindBy(how = How.XPATH, using = "(//*[text()='Confirm'])")
	public WebElement CouponConfirmbtn;
	
	@FindBy(how = How.XPATH, using = "(//*[@id='form1Example3'])")
	public WebElement checkboxtermsandcond;
	
	@FindBy(how = How.XPATH, using = "//*[@id='brands/products']")
	public WebElement Home_Brands;
	
	
	@FindBy(how = How.XPATH, using = "//*[text()='Coupon cannot be added to your cart']")
	public WebElement CouponErrormsg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Invalid coupon code.']")
	public WebElement CouponErrormsg2;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Invalid login or password. Remember that password is case-sensitive. Please try again. ']")
	public WebElement invalidloginErrormsg;
	
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Proceed to Checkout'])")
	public WebElement Couponproceedtocheckoutbtn;
	
	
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
	
	@FindBy(how = How.XPATH, using = "//*[text()='Save & use this address']")
	public WebElement Add_New_Address_Save;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Place Order']")
    public WebElement Placeorderbtn;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Thank you for Your order!']")
	public WebElement Thank_You_msg;
	
	
	@FindBy(how = How.XPATH, using = "(//*[@class='card-img-top'])[1]")
	public WebElement Home_Mens_First_Product;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary btn-block prime-yellow-btn w-100']")
	public WebElement Add_To_Bag;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary btn-block prime-yellow-btn w-100']")
	public WebElement Go_To_Bag;
	
	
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

	@FindBy(how = How.XPATH, using = "(//*[text()='PROCEED'])[1]")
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
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
