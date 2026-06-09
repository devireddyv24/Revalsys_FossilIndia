package com.klm.elements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Thank_You_Page_Script_Elements {

	@FindBy(how = How.XPATH, using = "//*[@id='form1Example1']")
	public WebElement Existing_User_Email_Address;

	@FindBy(how = How.XPATH,using="//*[@id='promo']")
	public WebElement PromoCode;
	
	@FindBy(how = How.XPATH,using = "//*[@alt='header-logo']")
    public WebElement logo;

    @FindBy(how = How.XPATH,using = "(//*[@alt='header-icon'])[2]")
    public WebElement logo1;

	@FindBy(how = How.XPATH,using = "//*[@alt='header-search']")
	public WebElement Search_icon;

	@FindBy(how = How.XPATH,using = "//input[contains(@placeholder,'Enter your search')]")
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

	@FindBy(how = How.XPATH, using = "//img[contains(@class,'Img')]")
	public WebElement Home_Mens_First_Product;

	

	
	

	@FindBy(how = How.XPATH, using = "//*[@class='form-select custom-select ng-untouched ng-pristine ng-valid']")
	public WebElement Qtydropdown;

	
	@FindBy(how = How.XPATH, using = "//*[text()=' Checkout ']")
	public WebElement check_Out;

	

	

	

	@FindBy(how = How.XPATH, using = "//button[@class='svelte-8ja8q9']")
	public WebElement Net_Banking_Andra_Bank;

	@FindBy(how = How.XPATH, using = "(//*[text()='PROCEED'])[1]")
	public WebElement Net_Banking_Andra_Bank_Submit;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='pay_button'])[1]")
	public WebElement Pay_Button;

	

	
	
	//Welcome site UI Elements
	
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
   
   @FindBy(how = How.XPATH, using = "//*[text()='Place Order']")
   public WebElement PlaceOrderbtn;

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


	//Reshipment Elements
	
	@FindBy (how = How.XPATH, using = "//*[text()='ReShip Entire Order']")
	public WebElement Reship_entire_order;

	@FindBy (how = How.XPATH,using = "(//*[@class='border_left_top'])[5]")
	public WebElement product_details_table;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rbnAutoCourier']")
	public WebElement Auto_courier;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rbnManualCourier']")
	public WebElement Manual_courier;

	@FindBy (how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$txtReshipComments']")
	public WebElement Comments_textbox_Reship;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lnkReshipAllItems']")
	public WebElement Yes_btn;
	
	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblupdatemsg']")
    public WebElement Reshipsuccessmsg;

	@FindBy (how = How.XPATH, using = "(//*[@title='No'])[2]")
	public WebElement No_btn;

	@FindBy (how = How.XPATH, using = "(//*[@class='popup-close'])[14]")
	public WebElement Popup_close;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlCourierItems']")
	public WebElement Courier_dropdown;
	
	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlCourierItems']/option[2]")
    public WebElement Courier_name;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtAWBNumberItems']")
	public WebElement AWB_number_textbox;

	@FindBy (how = How.XPATH, using = "(//*[text()='Select courier name.'])[2]")
	public WebElement Select_courier_error;

	@FindBy (how = How.XPATH, using = "(//*[text()='Please enter AWB number.'])[2]")
	public WebElement Enter_AWB_number_error;
	
	@FindBy (how = How.XPATH, using = "(//*[text()='Invalid AWB number.'])[2]")
    public WebElement Invalid_AWB_number_error;
	
	@FindBy (how = How.XPATH, using = "//*[text()='AWB number already exits. Please enter another AWB Number.']")
    public WebElement AWB_number_existed_error;

	@FindBy (how = How.XPATH, using = "(//*[text()='Enter comments'])")
	public WebElement Enter_comments_error;

	@FindBy (how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Search_field_courier_module;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblSPincode']")
	public WebElement pincode;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_chkPublish']")
	public WebElement courier_publish_checkbox;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement Save_Close_btn;

	@FindBy (how = How.XPATH, using = "(//*[text()='Edit'])[1]")
	public WebElement Edit_Courier;		
	
	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber']")
    public WebElement AWB_number_oms;
	
	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_hlShippingPdf']")
    public WebElement Shipping_label_oms;
	
	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_hlInvoicePdf']")
    public WebElement invoice_pdf_oms;
	
	@FindBy (how = How.XPATH, using = "//*[text()='Reference StoreOrder Number']")
    public WebElement Reference_store_order_number;
	
	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblReferenceOrderNumberText']")
    public WebElement Old_order_number;


	@FindBy(how = How.XPATH, using = "//*[normalize-space()='Add To Bag']")
	public WebElement Add_To_Bag;

	@FindBy(how = How.XPATH, using = "//*[text()='View Shopping Bag']")
	public WebElement Go_To_Bag;
	
	@FindBy(how = How.XPATH,using = "//*[@class='form-select custom-select ng-pristine ng-valid ng-touched']")
    public WebElement Quantity;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary yellow-bg-btn w-100'] | //*[@class='checkout-btn blue-rounded']")
	public WebElement Proceed_To_check_Out;
	
	@FindBy(how = How.XPATH, using = "//*[text()='checkout']")
	public WebElement Proceed_To_check_Out_UAT;

	@FindBy(how = How.XPATH, using = "//*[text()=' Add new address ']")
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

	@FindBy(how = How.XPATH, using = "//*[text()=' Save & use this address ']")
	public WebElement Add_New_Address_Save;

	@FindBy(how = How.XPATH, using = "(//*[@name='markerType1'])[1]")
	public WebElement Choose_Address;

	@FindBy(how = How.XPATH, using = "//*[text()=' Continue to Payment ']")
	public WebElement Continue_To_Payment;

	@FindBy(how = How.XPATH, using = "//*[@id='wallet']")
	public WebElement Net_Banking;
	
	
	@FindBy(how = How.XPATH, using = "//*[@class='option-button btn-wallets merchant-secondary-bg-color merchant-secondary-fg-color false undefined svelte-l2ugns new-button-styles'] | //*[contains(@class, 'payment-btn-group')]/button[4]")
	public WebElement Wallet;
	
	@FindBy(how = How.XPATH,using = "//*[@id='sidebar-backBtn']")
	public WebElement Cancel_transaction_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='order-failed-message']")
	public WebElement Payment_failure_msg;
	
	@FindBy(how = How.XPATH,using = "//*[@class='payment-failure']")
	public WebElement Payment_failure_msg_UAT;

	@FindBy(how = How.XPATH, using = "//*[text()='Make Payment']")
	public WebElement Make_Payment;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Make Payment ']")
	public WebElement Make_Payment_UAT;

	@FindBy(how = How.XPATH, using = "(//*[text()='Back'])[1]")
	public WebElement Make_Payment_Back_Btn;
	@FindBy(how = How.XPATH, using = "//*[text()='PAYMENT FAILURE']")
	public WebElement Payment_Cancelled_Msg;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Airtel Payments Bank']")
	public WebElement Net_Banking_Airtel_Bank;

	@FindBy(how = How.XPATH, using = "(//*[text()='PROCEED'])[1]")
	public WebElement Net_Banking_Airtel_Bank_Submit;
	
	@FindBy(how = How.XPATH, using = "//*[@id='OTP']")
	public WebElement EntetOTP;
	
	@FindBy(how = How.XPATH, using = "//*[@alt='close-circle']")
	public WebElement CloseReviewpopup;

	@FindBy(how = How.XPATH, using = "//*[@id='OTP']")
	public WebElement Net_Banking_Airtel_Bank_OTP;

	@FindBy(how = How.XPATH, using = "//*[@id='username']")
	public WebElement Net_Banking_Andra_Bank_UserID;

	@FindBy(how = How.XPATH, using = "//*[@id='password']")
	public WebElement Net_Banking_Andra_Bank_Password;
	
	@FindBy(how = How.XPATH, using = "//*[@id='submit']")
	public WebElement Net_Banking_Airtel_Bank_Submit_Btn;

	@FindBy(how = How.XPATH, using = "//*[@class='cmn-btn otp-cmn-btn']")
	public WebElement Net_Banking_Andra_Bank_login_Btn;

	@FindBy(how = How.XPATH, using = "//*[@class='cmn-btn form-btn-space full-width btn-full']")
	public WebElement Simulate_Success_Btn;

	@FindBy(how = How.XPATH, using = "(//*[@class='left'])[1]")
	public WebElement Payment_Cancel_Arrow;

	@FindBy(how = How.XPATH, using = "//*[normalize-space()='Thank you for your order!']")
	public WebElement Thank_You_msg;

	// BACKEND

	@FindBy(how = How.XPATH, using = "//*[@title='COD'] | //*[contains(@class, 'payment-btn-group')]/button[5]")
	public WebElement COD;
	
	@FindBy(how = How.XPATH, using = "//span[text()='Cash on Delivery']")
	public WebElement COD1;
	@FindBy(how = How.XPATH, using = "//div[@class='left-section svelte-l2ugns']")
	public WebElement Walet;


	@FindBy(how = How.XPATH, using = "//*[text()=' Place Order ']")
	public WebElement Place_Order;

	@FindBy(how = How.XPATH, using = "//*[text()='COD is not applicable for smartwatches and orders above ₹ 10000.'] | //*[normalize-space()='Cash on Delivery is disabled for this cart']")
	public WebElement CODNotApplicable_msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Yes']")
	public WebElement Yes;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='remove-icon'])[1]")
	public WebElement Remove_btn;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' View More ']")
	public WebElement Viewmore;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Mens'] | //*[@href='/en-in/mens/products']")
	public WebElement menu;
	
	@FindBy(how = How.XPATH,using = "(//*[@aria-label='Bifold Wallets' and text()='Bifold Wallets'])[1] | (//*[@href='/watches/mens-watches/stainless-steel-watches'])[1]")
	public WebElement submenu;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='column position-relative'])[1] | (//*[contains(@class,'listImg plp-list-img')])[1]")
	public WebElement product1;
	
	@FindBy(how = How.XPATH,using = "//*[@aria-label='Default select example']")
	public WebElement quantity;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='svelte-8ja8q9'])[1]")
	public WebElement airtel;
	
	@FindBy(how = How.XPATH,using = "//*[@id='submit']")
	public WebElement submitbtn;
	
	@FindBy(how = How.XPATH,using = "//*[@name='authenticate']")
	public WebElement authenticate;
	
	@FindBy(how = How.XPATH,using = "//*[@alt='close-circle']")
	public WebElement close;
	
	@FindBy(how = How.XPATH,using = "//*[@name='failure1']")
	public WebElement simulatefailure;
	
	 @FindBy(xpath = "//button[contains(@class,'tracking-consent-module') and text()='Ok']")
	    private WebElement trackingConsentButton;
	    
	    @FindBy(xpath = "//button[contains(text(), 'Decline')]")
	    private WebElement declineOfferMethod;
    
	    WebDriverWait	 wait;
	 public void clickOnTrackingConsent() {
		
	        WebElement trackingConsent = wait.until(
	                ExpectedConditions.visibilityOf(trackingConsentButton)
	        );
	        trackingConsent.click();
	    //    js.executeScript("arguments[0].click();", trackingConsent);
	    }
	    
	    
	    public void declineOffer() throws InterruptedException {
	    	Thread.sleep(4000);
	        WebElement acceptAll = wait.until(
	                ExpectedConditions.visibilityOf(declineOfferMethod)
	        );
	        acceptAll.click();
	    }	
	
public Thank_You_Page_Script_Elements(WebDriver driver) {
	wait=new WebDriverWait(driver, Duration.ofSeconds(40));
         
		PageFactory.initElements(driver, this);
	}
}
