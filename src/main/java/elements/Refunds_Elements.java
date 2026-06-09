package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Refunds_Elements {

	@FindBy (how = How.XPATH, using = "(//*[text()='Site Activity'])[1]")
	public WebElement SiteActivity;
	
	@FindBy (how = How.ID, using = "AiteActivityManageInput")
	public WebElement SiteActivitySearch;
	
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
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
