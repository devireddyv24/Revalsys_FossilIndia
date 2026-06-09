package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class ReturnUI_Elements {

	@FindBy(how = How.XPATH, using = "//*[@id='form1Example1']")
	public WebElement Existing_User_Email_Address;

	@FindBy(how = How.XPATH,using="//*[@id='promo']")
	public WebElement PromoCode;

	@FindBy(how = How.XPATH,using = "(//*[@alt='header-search'])[1]")
	public WebElement Search_icon;

	@FindBy(how = How.XPATH,using = "//*[@id='headerInput']")
	public WebElement Search_txt;

	@FindBy(how = How.XPATH, using = "//*[@id='form1Example2']")
	public WebElement Existing_User_Password;

	@FindBy(how = How.XPATH, using = "//*[@formcontrolname='accessCode']")
	public WebElement Existing_User_Access_Code;

	@FindBy(how = How.XPATH, using = "(//*[text()='Login'])[2]")
	public WebElement Existing_User_Submit;

	@FindBy(how = How.XPATH, using = "(//*[@name='selectType'])[2]")
	public WebElement Existing_User_Radio_Btn;

	@FindBy(how = How.XPATH, using = "//*[@id='mens/products']")
	public WebElement Home_Mens;

	@FindBy(how = How.XPATH, using = "(//*[@class='card-img-top'])[1]")
	public WebElement Home_Mens_First_Product;

	@FindBy(how = How.XPATH, using = "//*[text()='Add To Bag']")
	public WebElement Add_To_Bag;

	@FindBy(how = How.XPATH, using = "//*[text()='Go To Cart']")
	public WebElement Go_To_Bag;

	@FindBy(how = How.XPATH, using = "//*[@class='form-select custom-select ng-untouched ng-pristine ng-valid']")
	public WebElement Qtydropdown;

	@FindBy(how = How.XPATH, using = "//*[@id='btn-chkout']")
	public WebElement Proceed_To_check_Out;
	
	@FindBy(how = How.XPATH, using = "//*[@id='promo']")
	public WebElement CouponText;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='ng-otp-input-wrapper wrapper'])/input[1]")
	public WebElement OTPText;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='ng-otp-input-wrapper wrapper'])/input[2]")
	public WebElement OTPText2;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='ng-otp-input-wrapper wrapper'])/input[3]")
	public WebElement OTPText3;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='ng-otp-input-wrapper wrapper'])/input[]")
	public WebElement OTPText4;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Submit']")
	public WebElement Couponsubmitbtn;
	
	@FindBy(how = How.XPATH, using = "(//*[@id='form1Example3'])")
	public WebElement CouponTermscheckbox;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Confirm'])")
	public WebElement CouponConfirmbtn;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Proceed to Checkout'])")
	public WebElement Couponproceedtocheckoutbtn;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-outline-primary text-14 w-100 font-600 plus-icon']")
	public WebElement Add_New_Address;

	@FindBy(how = How.XPATH, using = "//*[@id='shipping-first-name']")
	public WebElement Add_New_Address_Receivers_Name;

	@FindBy(how = How.XPATH, using = "//*[@id='shipping-address']")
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

	@FindBy(how = How.XPATH, using = "//*[@class='col-lg-5 btn btn-primary p-2 w-50']")
	public WebElement Add_New_Address_Save;

	@FindBy(how = How.XPATH, using = "(//*[@name='markerType1'])[1]")
	public WebElement Choose_Address;

	@FindBy(how = How.XPATH, using = "//*[@class='col-lg-7 btn btn-primary p-2 prime-yellow-btn']")
	public WebElement Continue_To_Payment;
	
	@FindBy(how = How.XPATH, using = "//*[@title='COD']")
	public WebElement COD;


	@FindBy(how = How.XPATH, using = "//*[text()='Place Order']")
	public WebElement Place_Order;


	@FindBy(how = How.XPATH, using = "//*[@id='wallet']")
	public WebElement Net_Banking;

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

	// BACKEND

	@FindBy(how = How.XPATH, using = "(//*[text()='Site Activity'])[1]")
	public WebElement Home_Site_Activity;

	@FindBy(how = How.XPATH,using = "(//*[text()='Go To Main Menu'])")    
	public  WebElement Mainmenu;

	@FindBy(how = How.XPATH, using = "//*[text()='PG Failure Panel']")
	public WebElement Home_Pg_Failure_Panel;

	@FindBy(how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Pg_Failure_Panel_Order_No;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Pg_Failure_Panel_Search_Btn_;

	@FindBy(how = How.XPATH, using = "(//*[@title='Order Number'])[1]")
	public WebElement Pg_Failure_Panel_Actual_Order_Number;

	@FindBy (how = How.XPATH, using = "(//*[text()='Site Activity'])[1]")
	public WebElement SiteActivity;

	@FindBy (how = How.ID, using = "AiteActivityManageInput")
	public WebElement SiteActivitySearch;


	//Refund module Elements

	@FindBy (how = How.XPATH, using = "//*[text()='Refunds']")
	public WebElement RefundsModule;

	@FindBy (how = How.XPATH, using = "//*[text()=' View Refunds']")
	public WebElement ViewRefundPage;

	@FindBy (how = How.NAME, using = "ctl00$ContentPlaceHolder1$txtSearch")
	public WebElement SearchBox;



	@FindBy (how = How.NAME, using = "ctl00$ContentPlaceHolder1$ddlReasonforRefund")
	public WebElement ReasonsForRefund;

	@FindBy (how = How.NAME, using = "ctl00$ContentPlaceHolder1$ddlRefundOrderStatus")
	public WebElement RefundOrderstatus;

	@FindBy (how = How.NAME, using = "ctl00$ContentPlaceHolder1$ddlRefundPaymentType")
	public WebElement RefundPaymentType;

	@FindBy (how = How.NAME, using = "ctl00$ContentPlaceHolder1$ddlPaymentGateWayType")
	public WebElement PaymentGateWayType;

	@FindBy (how = How.NAME, using = "ctl00$ContentPlaceHolder1$txtStartDate")
	public WebElement FromDate;

	@FindBy (how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']/preceding-sibling::label")
	public WebElement FromDateLabel;

	@FindBy (how = How.NAME, using = "ctl00$ContentPlaceHolder1$txtEndDate")
	public WebElement ToDate;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_btnSearch")
	public WebElement SerachButton;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_btnSearch'])")
	public WebElement SerachButton_oms;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_btnClearAll")
	public WebElement ClearAllButton;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_btnRefundApproveAll")
	public WebElement RefundApproveButton;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_btnExtract")
	public WebElement ExtractButton;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[3])")
	public WebElement Refund_Amt;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[4])")
	public WebElement PG_Refund_Amt;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[5])")
	public WebElement GC_Refund_Amt;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[9])")
	public WebElement RefundCreatedBy;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[10])/span[2]/a/img")
	public WebElement Refund_Edit;


	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[7])")
	public WebElement Refundstatustabledata;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[8])")
	public WebElement ReasonForRefundtabledata;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[6])")
	public WebElement RefundPaymentTypetabledata;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[2])")
	public WebElement OrderIddata;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[6])")
	public WebElement RefundPaymentTypeTableData;

	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl'])/tbody/tr[2]/td[1]")
	public WebElement GridTable;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab'])")
	public WebElement Pagination;

	@FindBy (how = How.XPATH, using = "//*[text()='No Refund orders Available.']")
	public WebElement Search_Error;

	@FindBy (how = How.XPATH, using = "//*[text()='Enter from date.']")
	public WebElement FromDateEmptyError;

	@FindBy (how = How.XPATH, using = "//*[text()='Enter End date.']")
	public WebElement ToDateEmptyError;

	@FindBy (how = How.XPATH, using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;

	@FindBy (how = How.XPATH, using = "//*[text()='Invalid from date.']")
	public WebElement InvalidFromdate;

	@FindBy (how = How.XPATH, using = "//*[text()='From date should not be greater than Current date.']")
	public WebElement FutureFromdate;

	@FindBy (how = How.XPATH, using = "//*[text()='Invalid End date.']")
	public WebElement InvalidTodate;

	@FindBy (how = How.XPATH, using = "//*[text()='To date should not be greater than the Current Date.']")
	public WebElement FutureTodate;

	@FindBy (how = How.XPATH, using = "//*[text()='To date should be greater than or equal to From date.']")
	public WebElement Todatelesser;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_hDivPagingTab")
	public WebElement Pagenation;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_TempRefundOrderNumber']")
	public WebElement FirstRefenceNumber;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnOrderNumber']")
	public WebElement FirstOrdernumber;

	@FindBy (how = How.XPATH, using = "//*[text()='Refund Details']")
	public WebElement RefundDetailsPage;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnEdit']")
	public WebElement FirstEditButton;

	@FindBy (how = How.XPATH, using = "//*[@class='close_icon']")
	public WebElement CloseButton;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllCheckboxes']")
	public WebElement AllCheckBox;

	@FindBy (how = How.XPATH, using = "(//*[@type='checkbox'])[2]")
	public WebElement FirstCheckBox;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top']/tbody/tr[2]/td[2]/a/span)")
	public WebElement OrderNumber;

	@FindBy (how = How.XPATH, using = "//*[text()='File has been imported successfully.']")
	public WebElement Successmesg;

	@FindBy (how = How.XPATH, using = "//*[text()='Record updated successfully.']")
	public WebElement Successmesg2;

	@FindBy (how = How.XPATH, using = "//*[text()='Order Management']")
	public WebElement OrderManagementButton;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblOrderStatus']")
	public WebElement OrderStatus;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblStoreOrderNumber']")
	public WebElement Ordernumber;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_lblpaymentLog")
	public WebElement PaymentLog;

	@FindBy (how = How.XPATH, using = "//*[text()='Show Request XML']")
	public WebElement ShowRequestLink;

	@FindBy (how = How.XPATH, using = "//*[text()='Show Response XML']")
	public WebElement ShowResponseLink;

	@FindBy (how = How.XPATH, using = "//*[text()='Hide Request XML']")
	public WebElement HideRequestLink;

	@FindBy (how = How.XPATH, using = "//*[text()='Hide Request XML']")
	public WebElement HideResponseLink;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_gvPaymentLog_ctl02_divRequestXMLContent")
	public WebElement RequestXML;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_gvPaymentLog_ctl02_divResponseXMLContent")
	public WebElement ResponseXML;

	@FindBy (how = How.XPATH, using = "//*[text()='View Refund Completed Upload']")
	public WebElement ViewReundTab;


	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_lbtnSampleRefundCompletedOrderUpload'])")
	public WebElement Sampleupload;

	@FindBy (how = How.XPATH, using = "(//*[text()='Download Success Data'])[1]")
	public WebElement SuccessFile;

	@FindBy (how = How.XPATH, using = "//*[text()='Add Refund Completed Upload']")
	public WebElement AddRefundTab;

	@FindBy (how = How.XPATH, using = "(//*[text()='Download Original File'])[1]")
	public WebElement OrginalFile;

	@FindBy (how = How.XPATH, using = "(//*[text()='Download Erroneous Data'])[1]")
	public WebElement ErrorFile;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_lbtnSampleRefundCompletedOrderUpload")
	public WebElement SampleFile;

	@FindBy (how = How.XPATH, using = "//*[@title='Add Refund Complete orders Upload']")
	public WebElement AddRefundPage;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_lnkbtnSave")
	public WebElement SaveButton;

	@FindBy (how = How.XPATH, using = "//*[text()='Please select a  file with extension .xls (or) .xlsx.']")
	public WebElement EmptyFile;

	@FindBy (how = How.XPATH, using = "//*[text()='Upload the files with extension .xls, .xlsx only.']")
	public WebElement InvalidFileFormat;

	@FindBy (how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$fuRefundCompleteOrderUpload']")
	public WebElement ChouseButton;

	@FindBy (how = How.XPATH, using = "//*[text()='Select schedule date and time.']")
	public WebElement EmptyDate;

	@FindBy (how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$ddlYear']")
	public WebElement Year;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlMonth']")
	public WebElement Month;

	@FindBy (how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$ddlHours']")
	public WebElement Hours;

	@FindBy (how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$ddlMeridian']")
	public WebElement Meridian;

	@FindBy (how = How.XPATH, using = "//*[text()='Schedule date and time should be greater than current date and time.']")
	public WebElement InvaliddateandTime;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_imgtoCalendar")
	public WebElement FromDate_Calendar;

	@FindBy (how = How.XPATH, using = "(//*[text()='Today'])[2]/following::td[1]")
	public WebElement Calendar_Next;

	@FindBy (how = How.XPATH, using = "(//*[text()='Today'])[3]/preceding::td[1]")
	public WebElement Calendar_Prev;

	@FindBy (how = How.XPATH, using = "(//*[@class='day selected'])[1]")
	public WebElement Calendar_DaySelected;

	@FindBy (how = How.XPATH, using = "(//*[@class='day selected'])[2]")
	public WebElement Calendar_DaySelected2;

	@FindBy (how = How.XPATH, using = "//*[@class='day selected today']")
	public WebElement Calendar_DaySelected_Today;

	@FindBy (how = How.XPATH, using = "(//*[@class='day selected weekend'])")
	public WebElement Calendar_DaySelected_Weekend;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_img2")
	public WebElement ToDate_Calendar;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvOrderNumber'])/label//following::br[1]//following::span[1]")
	public WebElement Ordernumber1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvRefundReferenceNumber'])/label//following::br[1]//following::span[1]")
	public WebElement ReferenceNumber1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvReturnOrderNumber'])/label//following::br[1]//following::span[1]")
	public WebElement ReturnCancelnumber_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvInstantRefundTriggered'])/label//following::br[1]//following::span[1]")
	public WebElement InstantRefundTriggered_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvInstantRefundProcess'])/label//following::br[1]//following::span[1]")
	public WebElement InstantRefundProcess_in_Results;


	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvTotalOrderAmount'])/label//following::span[1]")
	public WebElement RefundAmount1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvPGPaidAmount'])/label//following::span[1]")
	public WebElement PGRefundAmount1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvGiftCardRedeemAmount'])/label//following::span[1]")
	public WebElement GCRefundAmount1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvGCRefundAmount'])/label//following::span[1]")
	public WebElement GiftcardRedeem_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@class='grid_color1'])[1]/td[6]")
	public WebElement RefundPaymentType_view;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_dvRefundPaymentType'])/label//following::br[1]//following::span[1]")
	public WebElement RefundPaymentType1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvRefundStatus'])/label//following::br[1]//following::span[1]")
	public WebElement RefundStatus1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvRefundApprovedBy'])/label//following::br[1]//following::span[1]")
	public WebElement RefundApprovedBy_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvReasonForRefund'])/label//following::br[1]//following::span[1]")
	public WebElement ReasonforRefund1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvRefundCreatedBy'])/label//following::br[1]//following::span[1]")
	public WebElement RefundCreated_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvRefundCreatedDate'])/label//following::br[1]//following::span[1]")
	public WebElement RefundCreated_Date1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvRefundApprovedDate'])/label//following::br[1]//following::span[1]")
	public WebElement RefundApproved_Date1_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvPGRefundAmount'])/label//following::span[1]")
	public WebElement PGRefund_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvCODOrderRefundAmount'])/label//following::span[1]")
	public WebElement CODOrderRefund_in_Results;

	@FindBy (how = How.XPATH, using = "(//*[@ID='ctl00_ContentPlaceHolder1_dvTotalRefundAmount'])/label//following::span[1]")
	public WebElement TotalRefundAmt_in_Results;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnEdit']")
	public WebElement Edit1_in_Results;

	@FindBy (how = How.ID, using = "ctl00_ContentPlaceHolder1_lbnLast")
	public WebElement Last_page;


	@FindBy (how = How.XPATH, using = "(//*[contains (text(),'Refund Initiated')])[2]//following::td[3]/span/span/input")
	public WebElement Checkbox_individual;

	@FindBy (how = How.XPATH, using = "(//*[contains (text(),'Refund Approved')])[2]")
	public WebElement Refund_ApproveStatus;

	@FindBy (how = How.XPATH, using = "(//*[contains (@class,'tbl-alink')])[1]//following::div[2]/a[2]")
	public WebElement DownnloadErrorbtn;

	@FindBy (how = How.XPATH, using = "(//*[contains (@class,'tbl-alink')])[1]//following::div[2]/a[3]")
	public WebElement DownnloadSuccesrbtn;

	@FindBy (how = How.XPATH, using = "(//*[@class='border_left_top'])/tbody/tr[2]/td[6]")
	public WebElement Payment_Type;

	@FindBy (how = How.XPATH, using = "(//*[contains (@class,'spndates total-records')])[1]")
	public WebElement Totalrecords;

	@FindBy (how = How.XPATH, using = "(//*[contains (@class,'spndates error-records')])[1]")
	public WebElement Errorrecords;

	@FindBy (how = How.XPATH, using = "(//*[contains (@class,'spndates')])[3]")
	public WebElement Date_schduele;

	@FindBy (how = How.XPATH, using = "(//*[contains (@class,'spndates')])[4]")
	public WebElement Date_created;

	@FindBy (how = How.XPATH, using = "(//*[@class='view-pro-details noviewimg'])[1]/span/span/span//following::b[1]")
	public WebElement Order_Status;

	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl gridviewtbl tblGiftcard'])/tbody/tr[2]/td[1]")
	public WebElement Payment_ID;

	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl gridviewtbl tblGiftcard'])/tbody/tr[2]/td[2]")
	public WebElement Refund_TransactionID;

	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl gridviewtbl tblGiftcard'])/tbody/tr[2]/td[3]")
	public WebElement PG_Name;

	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl gridviewtbl tblGiftcard'])/tbody/tr[2]/td[4]")
	public WebElement PaymentType;

	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl gridviewtbl tblGiftcard'])/tbody/tr[2]/td[5]")
	public WebElement PG_Amt;

	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl gridviewtbl tblGiftcard'])/tbody/tr[2]/td[6]")
	public WebElement PG_RefundAmt;



	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl gridviewtbl tblGiftcard'])/tbody/tr[2]/td[8]")
	public WebElement ReponseCode;

	@FindBy (how = How.XPATH, using = "(//*[@class='viewpage-tbl gridviewtbl tblGiftcard'])/tbody/tr[2]/td[9]")
	public WebElement ResponseMsg;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_gvPaymentLog_ctl02_ancRequestXML'])")
	public WebElement ShowRequestXML;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_gvPaymentLog_ctl02_divRequestXMLContent'])")
	public WebElement ShowRequestXML_Message;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_gvPaymentLog_ctl02_ancResponseXML'])")
	public WebElement ShowResponseXML;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_gvPaymentLog_ctl02_divResponseXMLContent'])")
	public WebElement ShowResponseXML_Message;

	@FindBy (how = How.XPATH, using = "//img[@src='images/icon-rollback.png']")
	public WebElement RefundDetails_OMS_BTN;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_rptRefundDetails_ctl00_spnRefundAmount'])")
	public WebElement RefundDetails_OMS;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_lblPGAmount'])")
	public WebElement PGDetails_OMS;

	@FindBy (how = How.XPATH, using = "(//*[@id='ctl00_ContentPlaceHolder1_lblGiftCardAmount'])")
	public WebElement GCDetails_OMS;

	@FindBy (how = How.XPATH, using = "//*[@class='viewpage-tbl gridviewtbl tblGiftcard']/tbody/tr/td[6]/div")
	public WebElement RefundDetails_Paymentlog;

	@FindBy (how = How.XPATH, using = "//*[@class='viewpage-tbl gridviewtbl tblGiftcard']/tbody/tr/td[5]/div")
	public WebElement PGAmt_Paymentlog;


	@FindBy(how = How.XPATH,using = "(//*[@class='static-table tableMobile'])/table/tbody/tr/td[7]/span/span/input")  //   
	public  List<WebElement> Cols_Count;

	@FindBy(how = How.XPATH, using = "//*[text()='Order Date']//following::label[1]")
	public WebElement OrderDate_Text;

	@FindBy(how = How.XPATH, using = "//*[text()='SKU']//following::span[2]")
	public WebElement SKU_Text;

	@FindBy(how = How.XPATH, using = "//*[text()='Each']//following::span[2]")
	public WebElement Each_Text;

	@FindBy(how = How.XPATH, using = "//*[text()='Qty']//following::span[2]")
	public WebElement Qty_Text;

	@FindBy(how = How.XPATH, using = "(//*[text()='Total']//following::span[2])[1]")
	public WebElement Total_Text;

	@FindBy(how = How.XPATH, using = "//*[@class='grand-total float-end font-600 fnt_12r']")
	public WebElement GrandTotal_Text;

	@FindBy(how = How.XPATH, using = "//*[text()='Subtotal']//following::span[1]")
	public WebElement Subtotal_Text;

	@FindBy(how = How.XPATH, using = "//*[text()='Shipping Cost']//following::span[1]")
	public WebElement ShippingCost_Text;

	@FindBy(how = How.XPATH, using = "(//*[text()='Total']//following::span[1])[2]")
	public WebElement SummaryTotal_Text;

	@FindBy(how = How.XPATH, using = "//*[text()='Order Number']//following::label[1]")
	public WebElement OrderNumber_Text;

	//OMS VIEW PAGE ELEMENTS
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement OMSSearchtext;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement OMSSearchbutton;

	@FindBy(how = How.XPATH, using = "//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders\"]/tbody/tr[2]/td[1]/div/div[1]/div/span/span/b")
	public WebElement OrderSatusViewOrders;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnEdit']")
	public WebElement EditViewOrders;

	//STORE ORDER DEATILS PAGE ELEMENTS

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblAmount']")
	public WebElement totalOrderAmount;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lnkCancelOrderItemsBottom']")
	public WebElement cancelSelectedOrderbutton;


	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails']")
	public WebElement ShowStatusDetails_ExpandIcon;


	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']")
	public WebElement Status_dropdown;


	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")
	public WebElement Comments_textbox;


	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")
	public WebElement Save_button;
	
	//Return UI Elements

	@FindBy(how = How.XPATH, using = "//*[@id='formCheckChecked_0']")
	public WebElement Return_button;
	
	
	
	@FindBy(how = How.XPATH, using = "//*[@id='formCheckChecked_1']")
	public WebElement Return_button2;
	
	@FindBy(how = How.XPATH, using = "//*[@id='formCheckChecked_2']")
	public WebElement Return_button3;
	
	@FindBy(how = How.XPATH, using = "//*[@id='formCheckChecked_3']")
	public WebElement Return_button4;
	
	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary returnbtn me-1 mt-3 successbtn']")
	public WebElement Return_greenbtn;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Reason for Return :']")
	public WebElement Return_POPUP;
	
	@FindBy(how = How.XPATH, using = "//*[text()='click here']")
	public WebElement clickherebtnret;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Please select reason.']")
	public WebElement selectreasonerrormsg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Your return request has been initiated successfully and expected to be picked up within 3 working days.']")
	public WebElement returnsuccessmsg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Return is not available for this category product(s).']")
	public WebElement returnerrormsg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Reverse pickup is not available for this pincode. we cannot raise return for this order.']")
	public WebElement returnerrormsg2;
	
	
	@FindBy(how = How.XPATH, using = "//*[text()='Order Return']")
	public WebElement returnsuccessmsgcrm;
	
	@FindBy(how = How.XPATH, using = "//*[text()='OrderItem(s) updated successfully.']")
	public WebElement returnsuccessmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid UPI Id.']")
	public WebElement invalidupierrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@class='alert alert-success']")
	public WebElement UPIIDSuccmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblVerifyUPIID']")
	public WebElement UPIIDSuccmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Invalid UPIID. ']")
	public WebElement invalidupierrmsg2;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Invalid UPIID.'])")
	public WebElement invalidupierrmsgBE;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Invalid UPIID.'])[2]")
	public WebElement invalidupierrmsgBE2;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' UPI ID ']")
	public WebElement  upidbtn ;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Bank Account Details ']")
	public WebElement  BankAccountbtn ;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rbnBankDetails']")
	public WebElement  BankAccountbtnBE ;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Please enter a valid UPI Id Address. ']")
	public WebElement blankupierrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Enter UPIID.']")
	public WebElement blankupierrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid Account holder name.']")
	public WebElement invalidactholdnameerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_revReturnBankAccountName']")
	public WebElement invalidactholdnameerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Account holder name can not be empty. ']")
	public WebElement blankactholnameerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rfvReturnBankAccountName']")
	public WebElement blankactholnameerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid Bank name.']")
	public WebElement invalidbanknameerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Bank name can not be empty. ']")
	public WebElement blankbanknameerrmsg;
	
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid Bank account number.']")
	public WebElement invalidbankactnumerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Invalid account number.']")
	public WebElement invalidbankactnumerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Bank account number can not be empty. ']")
	public WebElement blankbankactnumerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Please enter account number.']")
	public WebElement blankbankactnumerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Please enter account number.'])[2]")
	public WebElement blankbankactnumerrmsgCRM;
	
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid Confirm bank account number.']")
	public WebElement invalidconfirmbankactnumerrmsg;
	
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Invalid account number.'])[2]")
	public WebElement invalidconfirmbankactnumerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Confirm bank account number can not be empty. ']")
	public WebElement blankconfirmbankactnumerrmsg;
	
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Please enter account number.'])[2]")
	public WebElement blankconfirmbankactnumerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Please enter account number.'])[3]")
	public WebElement blankconfirmbankactnumerrmsgCRM;
	
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Confirm bank account number is not matched with Bank account number.']")
	public WebElement mismatchconfirmactnumrrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_cvReturnConfirmBankAccNo']")
	public WebElement mismatchconfirmactnumrrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ctl81']")
	public WebElement mismatchconfirmactnumrrmsgCRM;
	
	@FindBy(how = How.XPATH, using = "//*[text()='IFSC code can not be empty. ']")
	public WebElement blankifsccodeerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rfvReturnBankIFSCCode']")
	public WebElement blankifsccodeerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid IFSC Code.']")
	public WebElement invalidifsccodeerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblInvaildIFSCCode']")
	public WebElement invalidifsccodeerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnBankIFSCCode']")
	public WebElement PleasesselectifsccodeerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_revReturnBankIFSCCode']")
	public WebElement invalidifsccodeerrmsgBE2;
	
	
	@FindBy(how = How.XPATH, using = "//*[@class='alert alert-success p-0']")
	public WebElement Ifscsuccessmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblIFSCCode']")
	public WebElement IfscsuccessmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Confirm']")
	public WebElement confirmretbtn;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='form-select ng-untouched ng-pristine ng-valid'])")
	public WebElement Selectreasondropdown;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='form-select ng-valid ng-dirty ng-touched'])")
	public WebElement Selectreasondropdown2;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Submit ']")
	public WebElement Submitbtnret;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Cancel']")
	public WebElement Cancelbtnret;
	
	
	@FindBy(how = How.XPATH, using = "(//*[@alt='close-circle'])[2]")
	public WebElement Closebtnret;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Close'])")
	public WebElement Closebtnret2;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Reason']")
	public WebElement Add_reason;
	
	//reason code BE module elements
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPublish']")
	public WebElement Publish_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkAllowReturn']")
	public WebElement Allowreturn_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsAllowReturn']")
	public WebElement Allowreturn_Categorycheckbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPrimaryReason']")
	public WebElement Primaryreason_checkbox;
	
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
	
	@FindBy(how = How.XPATH,using = "(//img[@src='Images/edit.gif'])[1]")
	public WebElement EDIT; 
	
	@FindBy(how = How.XPATH,using = "(//img[@src='images/edit.gif'])[1]")
	public WebElement EDIT2;  
	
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
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Close'])[5]")
	public WebElement Close_btnBE;
	
	@FindBy(how = How.XPATH,using = "(//img[@src='images/icon_close.png'])[6]")
	public WebElement Close_btnCRM;
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement  search_bar;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement  search_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rbnPickUpYes']")
	public WebElement  PickupYes;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rbnPickUpNo']")
	public WebElement  PickupNo;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Reverse pickup is not available for this pincode. we cannot raise return for this order.']")
	public WebElement  Pickuperromsg;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='UPIId']")
	public WebElement  UPIID;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtUPIID']")
	public WebElement  UPIIDBE;

	@FindBy(how = How.XPATH,using = "//*[text()='Verify UPI ID']")
	public WebElement  VerifyUPIbtn;

	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='AccountHolderName']")
	public WebElement  Accountholdername;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnBankAccountName']")
	public WebElement  AccountholdernameBE;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='wsi']")
	public WebElement  WSIBTNBE;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnItemRetunnProcessTypeSite1']")
	public WebElement  WSIBTNCRM;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='BankAccountNumber']")
	public WebElement  BankAccountNumber;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnBankAccountNo']")
	public WebElement  BankAccountNumberBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='ConfirmBankAccountNumber']")
	public WebElement  ConfirmBankAccountNumber;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnConfirmBankAccNo']")
	public WebElement  ConfirmBankAccountNumberBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='BankName']")
	public WebElement  BankName;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnBankName']")
	public WebElement  BankNameCRM;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnBankName']")
	public WebElement  BankNameBE;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Please enter a valid IFSC Code.']")
	public WebElement  Invalidifscerrmsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Bank name can not be empty. ']")
	public WebElement  BLankbankerrmsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please enter bank name.']")
	public WebElement  BLankbankerrmsgBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='IFSCCode']")
	public WebElement  IFSCCode;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnBankIFSCCode']")
	public WebElement  IFSCCodeBE;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Verify IFSC Code']")
	public WebElement  VerifyIFSCCodeBE;
	
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='fullName']")
	public WebElement  fullName;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnCustomerFullName']")
	public WebElement  fullNameBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid name.']")
	public WebElement invalidfullnameerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_revReturnCustomerFullName']")
	public WebElement invalidfullnameerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Full name can not be empty. ']")
	public WebElement blankfullnameerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rfvReturnCustomerFullName']")
	public WebElement blankfullnameerrmsgBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='fullAddress']")
	public WebElement  fullAddress;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnCustomerFullAddress']")
	public WebElement  fullAddressBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid Full Address.']")
	public WebElement invalidfulladdresserrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_revReturnCustomerFullAddress']")
	public WebElement invalidfulladdresserrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Full Address can not be empty. ']")
	public WebElement blankfulladdresserrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rfvReturnCustomerFullAddress']")
	public WebElement blankfulladdresserrmsgBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='pinCode']")
	public WebElement  pinCode;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnCustomerPincode']")
	public WebElement  pinCodeBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Please enter a valid pin code.']")
	public WebElement invalidpincodeerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblPincodeError']")
	public WebElement invalidpincodeerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='This pin code is currently not serviced by our courier partner(s).']")
	public WebElement NOnservicepincodeerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblPincodeError']")
	public WebElement NOnservicepincodeerrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Pin code can not be empty. ']")
	public WebElement blankpincodeerrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rfvReturnCustomerPincode']")
	public WebElement blankpincodeerrmsgBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='country']")
	public WebElement  country;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnCustomerCountry']")
	public WebElement  countryBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='state']")
	public WebElement  state;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnCustomerState']")
	public WebElement  stateBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='city']")
	public WebElement  city;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnCustomerCity']")
	public WebElement  cityBE;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='phoneNumber']")
	public WebElement  phoneNumber;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnCustomerPhoneNo']")
	public WebElement  phoneNumberBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Please enter a valid 10 digit mobile number.']")
	public WebElement invalidphonenumbererrmsg;
	

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_revReturnCustomerPhoneNo']")
	public WebElement invalidphonenumbererrmsgBE;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Phone number can not be empty. ']")
	public WebElement blankphonenumbererrmsg;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rfvReturnCustomerPhoneNo']")
	public WebElement blankphonenumbererrmsgBE;
	
	@FindBy(how = How.XPATH,using = "//*[@class='delivery_address']/p")
	public WebElement  Deliveryaddress;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Change Address']")
	public WebElement  Changeaddressbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Change Address'])[1]")
	public WebElement  ChangeaddressbtnBE;
	
	@FindBy(how = How.XPATH,using = "//*[@class='order-total-summary p-2 my-3']/div/div/span")
	public WebElement  RefundAmt;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please enter your UPI ID or your bank account details.']")
	public WebElement  Addbankdetailspopup;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_tblHomeMenu']")
	public WebElement  GotoHomeMeNU;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Partner Process Report']")
	public WebElement  Partnerprocessreport;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearchword']")
	public WebElement  Searchtxt;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlPartnerProcess']")
	public WebElement  Partnerprocessdropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlPartner']")
	public WebElement  Partnerdropdown;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement  Searchbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='gridveiw-left gridview-left-nopadding'])[1]/div/div[1]/span[1]")
	public WebElement  Referencenumber;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_ancResponseXML'])")
	public WebElement  Showresponsexml;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_divResponseXMLContent'])")
	public WebElement  Showresponsecontent;

	public ReturnUI_Elements(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}
}
