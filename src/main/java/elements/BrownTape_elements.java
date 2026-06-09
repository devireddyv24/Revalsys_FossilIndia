package elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class BrownTape_elements {
	@FindBy(how = How.XPATH,using = "//*[@placeholder='Email address']")
	public WebElement Email;

	@FindBy(how = How.XPATH,using = "//*[@placeholder='Password']")
	public WebElement Password;

	@FindBy(how = How.XPATH,using = "//*[text()='Sign in']")
	public WebElement Signin;

	@FindBy(how = How.XPATH,using = "//*[text()='Channels ']")
	public WebElement Channels;

	@FindBy(how = How.XPATH,using = "//*[@class='channel_title_span']")
	public List<WebElement> Channels_List;

	@FindBy(how = How.XPATH,using = "//*[@class='btn greenBtn btn-large']")
	public WebElement Upload_Data;

	@FindBy(how = How.XPATH,using = "(//*[@type='button'])[2]")
	public WebElement Choose_file;

	@FindBy(how = How.XPATH,using = "//*[@value='Upload Data']")
	public WebElement uploadbutton;

	@FindBy(how = How.XPATH,using = "//*[text()='Choose File']")
	public WebElement fileupload;

	@FindBy(how = How.XPATH,using = "(//*[contains(text(),'Imported/Updated 1 orders. Last order was  ID: ')])[1]")
	public WebElement OrderDetails;

	@FindBy(how = How.XPATH,using = "//*[@class='table table-hover table-chupload']/tbody/tr[1]/td[8]")
	public WebElement OrderPlaced;

	@FindBy(how = How.XPATH,using = "//*[text()='Orders ']")
	public WebElement orders;

	@FindBy(how = How.XPATH,using = "(//*[text()='Select Range'])[3]")
	public WebElement Select_Range;

	@FindBy(how = How.XPATH,using = "(//*[text()='Today'])[3]")
	public WebElement Today;

	@FindBy(how = How.XPATH,using = "(//*[text()='Filter'])[7]")
	public WebElement Filter;

	@FindBy(how = How.XPATH,using = "//*[@placeholder='Search Orders']")
	public WebElement Search;

	@FindBy(how = How.XPATH,using = "(//*[@class='btn dropdown-toggle'])")
	public WebElement Mark_As;

	@FindBy(how = How.XPATH,using = "(//*[text()='Mark as Shipped'])")
	public WebElement Shipped;

	@FindBy(how = How.XPATH,using = "(//*[text()='Mark as Delivered'])")
	public WebElement Delivered;

	@FindBy(how = How.XPATH,using = "(//*[text()='Cancelled'])[2]")
	public WebElement Cancelled_BT;

	@FindBy(how = How.XPATH,using = "//*[text()='Mark as Cancelled']")
	public WebElement Cancelled;

	@FindBy(how = How.XPATH,using = "(//*[text()='Shipped'])[2]")
	public WebElement Shipped_BT;

	@FindBy(how = How.XPATH,using = "(//*[text()='Delivered'])")
	public WebElement Delivered_BT;

	@FindBy(how = How.XPATH,using = "//*[text()='OK']")
	public WebElement Ok_btn;

	@FindBy(how = How.XPATH,using = "//*[text()='Return Initiated']")
	public WebElement Return_Initiated_BT;

	@FindBy(how = How.XPATH,using = "//*[text()='Rto Return Pending']")
	public WebElement Courier_Return_BT;

	//Partner Process elements

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvViewPartners_ctl02_lnkbtnEdit']")
	public WebElement Edit_RMPUAT;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rptAddPartnerProcesses_ctl03_chkIsPublished']")
	public WebElement Label_generation_checkbox;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rptAddPartnerProcesses_ctl10_chkIsPublished']")
	public WebElement DownloadManifest_checkbox;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rptAddPartnerProcesses_ctl09_chkIsPublished']")
	public WebElement Manifest;


	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rptAddPartnerProcesses_ctl06_chkIsPublished']")
	public WebElement shipped_checkbox;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rptAddPartnerProcesses_ctl11_chkIsPublished']")
	public WebElement delivered_checkbox;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rptAddPartnerProcesses_ctl15_chkIsPublished']")
	public WebElement Courier_return_checkbox;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_rptAddPartnerProcesses_ctl12_chkIsPublished']")
	public WebElement RTO_Initiated_checkbox;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
	public WebElement Save_PP_btn;


	//Order Management Elements
	@FindBy(how = How.XPATH,using = "//*[text()='Order Management']")
	public WebElement site_activity;

	@FindBy(how = How.XPATH,using = "(//*[text()='Modules'])[1]")
	public WebElement Modules;

	@FindBy(how = How.XPATH,using = "(//*[text()='Orders'])[1]")
	public WebElement Orders;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_LnkbtnRaiseTicket']")
	public WebElement Raise_Ticket_View_Orders;

	@FindBy (how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$TxtTicketTitle']")
	public WebElement Ticket_title_textbox;


	@FindBy(how = How.XPATH,using = "(//*[text()='Stores'])[1]")
	public WebElement Stores;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtStartDate']")
	public WebElement Start_Date;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_LnkbtnRaiseTicket1']")
	public WebElement RaiseTicket;

	@FindBy(how = How.XPATH,using = "(//*[text()='Pick Confirmed'])[1]")
	public WebElement Pick_COnfirmed;

	@FindBy(how = How.XPATH,using = "(//*[text()='Manifest Pending'])[1]")
	public WebElement Manifest_Pending;

	@FindBy(how = How.XPATH,using = "(//*[text()='Ready for Dispatch'])[1]")
	public WebElement Readytodispatch;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement Search_txt;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_btn;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lblStatus']/strong")
	public WebElement Status;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_divOrder']")
	public WebElement Order_Background;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnAccept']")
	public WebElement Status_Accept;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
	public WebElement Close_icon;

	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement Edit;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnEdit']")
	public WebElement Edit_Return_Order;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtOrderAlertEmail']")
	public WebElement OrderAlertEmail;

	@FindBy(how = How.XPATH,using = "(//*[text()='Raise Ticket'])[1]")
	public WebElement Raiseticket;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_TxtTicketTitle']")
	public WebElement Raiseticketfield1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtTicketComments']")
	public WebElement Raiseticketfield11;

	@FindBy(how = How.XPATH,using = "(//*[text()='Raise Ticket'])[3]")
	public WebElement Raiseticketpop;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPOSInvoiceNumber']")
	public WebElement Bill_InPOs_txt;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvTickets_ctl02_lnkTicketId']")
	public WebElement Ticketget;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvTickets_ctl02_lnkTicketId'])//following::div[1]//following-sibling::span[1]")
	public WebElement Tickettitle;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnPOSSubmit']")
	public WebElement Submit;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fuUploading']")
	public WebElement ManifestUpload;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnRMPManifestFile']")
	public WebElement ManifestDownload;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hlUploadedManifest']")
	public WebElement UploadedManifest;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnFileUpload']")
	public WebElement Manifest_upload_Btn;

	@FindBy(how = How.XPATH,using = "//*[text()='Manifest File uploaded successfully.']")
	public WebElement manifest_success_msg;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblStoreOrderNumber']")
	public WebElement Order_ID;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPartnerOrderNumber']")
	public WebElement PartnerOrder_number;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblOrderValue']")
	public WebElement Order_Amount;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblCODCharges']")
	public WebElement CODOrder_Amount;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMPOrderNumber']")
	public WebElement MarketPlace_OrderID;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblShippingCharges']")
	public WebElement Shipping_charges;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPartnerOrderDate']")
	public WebElement Partner_Order_Date;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblAmount']")
	public WebElement Total_Order_Amt;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblOrderStatus']")
	public WebElement Total_Order_Status;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSellerDiscount']")
	public WebElement Fossil_discount;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblOrderDate']")
	public WebElement Order_date;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMerchantDiscount']")
	public WebElement Marketplace_discount;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblShipByDate']")
	public WebElement Ship_By_Date;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPartnerName']")
	public WebElement Partner;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblCourierName']")
	public WebElement Courier;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber']")
	public WebElement AWB_Number;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPOSInvoiceNumber']")
	public WebElement POS_Inv_no;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblCustomerName']")
	public WebElement Customer_Name;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblCustomerEmail']")
	public WebElement Customer_email;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblBFirstName']")
	public WebElement FirstName;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblBAddress1']")
	public WebElement Address1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblBCity']")
	public WebElement City;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblBState']")
	public WebElement State;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblBPincode']")
	public WebElement Pincode;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblBMObile']")
	public WebElement Mobileno;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSFirstName']")
	public WebElement FirstNameS;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSAddress1']")
	public WebElement Address1S;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSCity']")
	public WebElement CityS;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSState']")
	public WebElement StateS;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSPincode']")
	public WebElement PincodeS;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSMObile']")
	public WebElement MobilenoS;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_h2RMPInvoicePdf']")
	public WebElement Invoice;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hlRMPInvoicePdf']")
	public WebElement Shippinglabel;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnReturnNotReceived']")
	public WebElement Return_Not_Received_btn;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtReturnComments']")
	public WebElement Comments_ReturnNotReceived;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName'])")
	public WebElement Return_status2;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lnkbtnReturnQcOk']")
	public WebElement Return_QCOK_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lnkbtnReturnQcOk']")
	public WebElement Return_QCOK_btn2;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll'])[1]")
	public WebElement Yesbtn;



	//Return Browntape elementsReturn_status
	@FindBy(how = How.XPATH,using = "/html/body/div[3]/div/div[1]/div[6]/div/div[1]/div/a")
	public WebElement Add_A_Returns;

	@FindBy(how = How.XPATH,using = "//*[@id='order']")
	public WebElement order_no;

	@FindBy(how = How.XPATH,using = "//*[@class='addToReturns']")
	public WebElement Product_Checkbox;

	@FindBy(how = How.XPATH,using = "//*[@class='item-return-row']/td[2]")
	public WebElement Quantity;

	@FindBy(how = How.XPATH,using = "//*[@class='item-return-row']/td[4]/input")
	public WebElement Expected_Quantity;

	@FindBy(how = How.XPATH, using = "//*[@id='return_type']")
	public WebElement resontype;

	@FindBy(how = How.XPATH,using = "//*[@id='returnReason']/option[2]")
	public WebElement Return_Reason;

	@FindBy(how = How.XPATH,using = "//*[@id='shippingMethod']")
	public WebElement Courier_Name;

	@FindBy(how = How.XPATH,using = "//*[@id='trackingNumber']")
	public WebElement AWB_NumberReturn;

	@FindBy(how = How.XPATH,using = "//*[text()='Create Return']")
	public WebElement Create_Return_Btn;

	@FindBy(how = How.XPATH,using = "//*[text()='Return Initiated']")
	public WebElement Return_Initiated;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")
	public WebElement Comments;

	@FindBy(how = How.XPATH,using = "(//*[text()='Yes'])[2]")
	public WebElement Yes;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_txtComments']")
	public WebElement Comments1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_btnUpdateStatus']")
	public WebElement Save_btn;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_btnUpdateStatus']")
	public WebElement Save_btn1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']/option[text()='Return QC NO / Return Dispute']")
	public WebElement Return_QC_No_Dispute;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ddlStatus']/option[text()='Return QC NO / Return Dispute']")
	public WebElement Return_QC_No_Dispute1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']/option[text()='Dispute Approved by MP']")
	public WebElement Dispute_Approved_by_MP;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll']")
	public WebElement Return_Yes;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_fudUnpackingImageFile'])")
	public WebElement ImageofReceivedproduct;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnUnPackingImageSubmit']")
	public WebElement QCOK_Yes_btn;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblupdatemsg']")
	public WebElement Update_Message;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
	public WebElement Return_Close;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='addToReturns'])[1]")
	public WebElement Return_checkbox;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='display-inline'])[2]/span//following::td[1]")
	public WebElement QtyBinded;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='input-mini expectedReturns'])[1]")
	public WebElement Return_Qty_input;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='return_type'])")
	public WebElement Return_Type_dropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='returnReason'])")
	public WebElement Return_Reason_dropdown;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@id='saveBtn'])")
	public WebElement Create_Return_btn;

	//Marketplace dispaute popup elements
	@FindBy(how = How.XPATH,using = "((//*[@class='headrow']))[2]")
	public WebElement calendertitle;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlProductBrand']//following::div[1]")
	public WebElement calenderspace;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_imgtoCalendar']")
	public WebElement calendericon;

	@FindBy(how = How.XPATH,using = "//*[text()='POD date should not be greater than current date.']")
	public WebElement Futuredaterr;

	@FindBy(how = How.XPATH,using = "//*[text()='Invalid pod date.']")
	public WebElement InvalidPOD;

	@FindBy(how = How.XPATH,using = "//*[text()='Please enter pod date.']")
	public WebElement EnterPOD;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName']")
	public WebElement First_message;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName']")
	public WebElement second_message;

	@FindBy(how = How.XPATH,using = "//*[contains(text(),'Return order status updated successfully. And also ')]")
	public WebElement Return_message;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPODDate']")
	public WebElement DatereceivedasperReturnPOD;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlProductBrand']")
	public WebElement Receivedproductbrand;

	@FindBy(how = How.XPATH,using = "//*[text()='Please select received product brand.']")
	public WebElement Receivedproductbranderr;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload image.'])[1]")
	public WebElement Receivedproductimagewithout;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload image.'])[2]")
	public WebElement Receivedproductimagewithout2;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload image.'])[3]")
	public WebElement Receivedproductimagewithout3;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload image.'])[4]")
	public WebElement Receivedproductimagewithout4;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlDisputeType']")
	public WebElement TypeofDispute;

	@FindBy(how = How.XPATH,using = "//*[text()='Please select received dispute type.']")
	public WebElement TypeofDisputeerr;

	@FindBy(how = How.XPATH,using = "((//*[@class='click-here-text'])[1]//following::a[1])[1]")
	public WebElement Clickhereref1;

	@FindBy(how = How.XPATH,using = "((//*[@class='click-here-text'])[1]//following::a[1])[2]")
	public WebElement Clickhereref2;

	@FindBy(how = How.XPATH,using = "((//*[@class='click-here-text']))[2]")
	public WebElement Clickhereref3;

	@FindBy(how = How.XPATH,using = "//*[@id='myPopup4']")
	public WebElement Clickhererefpopupclose;

	@FindBy(how = How.XPATH,using = "//*[@class='close toggle-text']")
	public WebElement Clickhererefpopupclose2;

	@FindBy(how = How.XPATH,using = "(((//*[@class='close toggle-text2'])))[2]")
	public WebElement Clickhererefpopupclose3;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtProductBrandName']")
	public WebElement Brandofrticle;

	@FindBy(how = How.XPATH,using = "//*[text()='Please enter brand.']")
	public WebElement Brandofrticleerr;

	@FindBy(how = How.XPATH,using = "//*[text()='Invalid brand name.']")
	public WebElement Brandofrticleerr2;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtDisputeFormComments']")
	public WebElement Pleasedescribedisputeissueindetail;

	@FindBy(how = How.XPATH,using = "(//*[text()='Invalid comments.'])[2]")
	public WebElement Pleasedescribedisputeissueindetailerr;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please enter comments.'])[2]")
	public WebElement Pleasedescribedisputeissueindetailenter;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudReceviedShipment']")
	public WebElement Receivedshipmentimage;

	@FindBy(how = How.XPATH,using = "(//*[@class='close toggle-text2'])[1]")
	public WebElement Closeicontypeofdispute;

	@FindBy(how = How.XPATH,using = "//*[@class='custom-popup__close js-close-popup']")
	public WebElement Closeicontypeofdispute2;

	@FindBy(how = How.XPATH,using = "//*[text()='Please upload upto 5 images only.']")
	public WebElement Receivedshipmentimageerr;

	@FindBy(how = How.XPATH,using = "//*[text()='Please upload atleast 4 images.']")
	public WebElement min4imageerr;

	@FindBy(how = How.XPATH,using = "//*[text()='Please upload single image.']")
	public WebElement singleimgerr;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload upto 5 images only.'])[2]")
	public WebElement Receivedshipmentimageerr2;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload upto 5 images only.'])[2]")
	public WebElement Receivedshipmentimageerr1;

	@FindBy(how = How.XPATH,using = "(//*[@class='custom-popup__close js-close-popup'])[1]")
	public WebElement Popupclose;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudFourSlidesImage']")
	public WebElement Min4sideimagesofdisputeproduct;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudShippedProduct']")
	public WebElement Imagesofshippedproduct;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudReceviedProduct']")
	public WebElement Imagesofreceviedproduct;

	@FindBy(how = How.XPATH,using = "//*[@class='inputBlock main-inputd']")
	public WebElement Comparision;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudPackingVideo']")
	public WebElement Packingvideofile;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload 720p or more video only.'])[1]")
	public WebElement lessthan720pixelvideo;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload file size upto 500 MB.'])[1]")
	public WebElement Morethan500MB;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload 720p or more video only.'])[2]")
	public WebElement lessthan720pixelvideo1;

	@FindBy(how = How.XPATH,using = "//*[text()='(Should be 720p or more)']")
	public WebElement Helppixelvideo;

	@FindBy(how = How.XPATH,using = "//*[text()='(Should be 720p or more) ** Incase of Myntra, share unpacking video of master bag till disputed order without any breaks.']")
	public WebElement HelpUnpixelvideo;

	@FindBy(how = How.XPATH,using = "//*[text()='Please upload packing video.']")
	public WebElement Packingvideofileerr;

	@FindBy(how = How.XPATH,using = "//*[text()='Please upload unpacking video.']")
	public WebElement UnPackingvideofileerr;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudUnpackingVideo']")
	public WebElement unPackingvideofile;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSkuReceivedProduct']")
	public WebElement skucode;

	@FindBy(how = How.XPATH,using = "//*[text()='Please enter sku code.']")
	public WebElement pleasenterskucode;

	@FindBy(how = How.XPATH,using = "//*[text()='Invalid sku code.']")
	public WebElement invalidskucode;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lnkbtnReturnQcNotOk']")
	public WebElement Return_QCNOTOK_btn2;
	
	@FindBy(xpath = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lnkbtnGenerateReturnPOSInvoice']")
	public WebElement Generateposinvoice;
	
	@FindBy(xpath = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lnkbtnGenerateReturnPOSInvoice']")
	public WebElement Generateposinvoice2;
	
	@FindBy(xpath = "//*[@id='ctl00_ContentPlaceHolder1_btnGenerateReturnPOSInvoiceYes']")
	public WebElement Yesgenerateinvoice;


	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtMrpReceivedProduct']")
	public WebElement MRP;


	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$lbnSave']")
	public WebElement Save;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudReturnIdStickerImage']")
	public WebElement ClearReadableReturnIDstickerimage;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload image.'])[5]")
	public WebElement ClearReadableReturnIDstickerimageUpload;

	@FindBy(how = How.XPATH,using = "(//*[text()='Please upload image.'])[6]")
	public WebElement ClearReadableReturnIDmasterimageUpload;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudMasterBagId']")
	public WebElement ClearReadableMasterbagIDimage;


	//Return Order Elements
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[2]")
	public WebElement Return_Edit;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lnkbtnReturnQcNotOk']")
	public WebElement Return_QCNOTOK_btn;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnReturnReceived']")
	public WebElement Return_Received_btn;

	@FindBy (how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lnkbtnReturnQcNotOk']")
	public WebElement Return_QC_Not_Ok_btn;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus'])")
	public WebElement Return_status;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus'])/option[4]")
	public WebElement Return_Not_Received;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fuUnpackingVideo2']")
	public WebElement Unpacking_video_btn;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_fuUnpackingVideo']")
	public WebElement Unpacking_video_btn2;

	@FindBy(how = How.XPATH,using = "//*[text()='Return Orders']")
	public WebElement ReturnOrder;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails']")
	public WebElement Plus_Icon;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancHideStatusDetails']")
	public WebElement Hide_Icon;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ancShowStatusDetails']")
	public WebElement Plus_Icon1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']/option[text()='Return Received']")
	public WebElement Return_Received;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']/option[text()='Return QC Not Ok-POS Return Complete']")
	public WebElement POS_Return_completed;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ddlStatus']/option[text()='Return QC Not Ok-POS Return Complete']")
	public WebElement POS_Return_completed1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblStoreOrderNumber']")
	public WebElement OrderNumber;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']/option[text()='Dispute Denied']")
	public WebElement Dispute_Denied;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']/option[text()='Return QC Ok']")
	public WebElement QCOK;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtPOSInvoiceNumber']")
	public WebElement InvReturn;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_txtPOSInvoiceNumber']")
	public WebElement InvReturn1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']/option[text()='Return Not Received']")
	public WebElement Return_not_Received;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ddlStatus']/option[text()='Return Lost in Transit']")
	public WebElement Return_lost_transit;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnReject']")
	public WebElement Status_Reject;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlRejectReason']")
	public WebElement Reject_Reason;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnRejectSubmit']")
	public WebElement Reject_submit;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtTicketComments']")
	public WebElement Raiseticketcomment;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnRaiseTicket']")
	public WebElement Raiseticketbtn;

	@FindBy(how = How.XPATH,using = "//*[contains(text(),'Ticket Inserted Successfully')]")
	public WebElement RaiseticketSuccessmsg;

	@FindBy(xpath = "//select[@name='ctl00$ContentPlaceHolder1$ddlProductBrand']")
	public WebElement recivedbrand;

	@FindBy(xpath = "//*[@name='ctl00$ContentPlaceHolder1$lbnSave']")
	public WebElement returnQCNOsubmit;

	@FindBy(xpath = "//span[contains(text(),'Please select received product brand')]")
	public WebElement errormessageforbrandrecived;

	@FindBy(xpath = "//a[contains(text(),'Click here for the reference')]")
	public WebElement clickhererefrencelink;

	@FindBy(xpath = "//div[@class='bg-white border popup1']")
	public WebElement referencepopup;

	@FindBy(xpath = "(//*[@*='myPopup4'])[3]")
	public WebElement closebutton;

	@FindBy(xpath = "//span[contains(text(),'Please select received dispute type')]")
	public WebElement errormessgaefortypedisput;

	@FindBy(xpath = "//*[@name='ctl00$ContentPlaceHolder1$txtProductBrandName']")
	public WebElement Brandarticle;

	@FindBy(xpath = "//span[contains(text(),'Please enter brand')]")
	public WebElement ErrormessgaeforBrandarticle;

	@FindBy(xpath = "//*[@name='ctl00$ContentPlaceHolder1$txtDisputeFormComments']")
	public WebElement disputecomenttextbox;

	@FindBy(xpath = "//*[@id='ctl00_ContentPlaceHolder1_revDisputeFormComments']")
	public WebElement Errormessageforcoment;

	@FindBy(xpath = "//*[@name='ctl00$ContentPlaceHolder1$fudReceviedShipment']")
	public WebElement Recivedshipmentchosefile;

	@FindBy(xpath = "//*[@id='ctl00_ContentPlaceHolder1_rfvDisputeFormComments']")
	public WebElement please_enter_comments;

	@FindBy(xpath = "//span[contains(text(),'Please upload image')]")
	public WebElement pleaseuploadimagerecived;

	@FindBy(xpath = "//span[contains(text(),'Please upload upto 5 images only')]")
	public WebElement pleaseupload5imagesonly;

	@FindBy(xpath = "//*[contains(text(),'dispute product')]/..//input")
	public WebElement disputechosefile;

	@FindBy(xpath = "(//a[contains(text(),'Click here for the reference')])[3]")
	public WebElement disputeclickhere;

	@FindBy(xpath = "//div[@class='bg-white border popup1']")
	public WebElement imagepopupopen;

	@FindBy(xpath = "//div[@class='bg-white border popup1']//span")
	public WebElement imagepopupclose;

	@FindBy(xpath = "//*[contains(text(),'Shipped vs Received product')]")
	public WebElement shipedvsrecevied;

	@FindBy(xpath = "(//a[contains(text(),'Click here for the reference')])[4]")
	public WebElement Shipedvsrecvied_clickhereLInk;

	@FindBy(xpath = "//*[@name='ctl00$ContentPlaceHolder1$fudReceviedProduct']")
	public WebElement imagerecivedchosefile;

	@FindBy(xpath = "(//*[contains(text(),'Comparison image')])[2]")
	public WebElement comparisonimageisdisplay;

	@FindBy(xpath = "//*[contains(text(),'Sent Product')]")
	public WebElement Sentimage;

	@FindBy(xpath = "//*[contains(text(),'Recevied Product')]")
	public WebElement Recivedproduct;

	@FindBy(xpath = "//input[@name='ctl00$ContentPlaceHolder1$txtSkuReceivedProduct']")
	public WebElement SkucodereturnQCNO;

	@FindBy(xpath = "//span[contains(text(),'Invalid sku code.')]")
	public WebElement InvalidSKUCode;

	@FindBy(xpath = "//*[contains(text(),'MRP of the product received')]/..//input")
	public WebElement MrpTextbox;

	@FindBy(xpath = "//span[contains(text(),'Invalid mrp')]")
	public WebElement invalidmrp;

	@FindBy(xpath = "//*[@*='ctl00$ContentPlaceHolder1$lbnSave']")
	public WebElement clickonsubmitbuttoninreturnqcno;

	@FindBy(xpath = "//*[text()='Clear']")
	public WebElement clearbutton;

	@FindBy(xpath = "//*[text()='Generate Return POS Invoice']")
	public WebElement posinvoice;

	@FindBy(xpath = "//div[@id='OverLayGenerateReturnPOSInvoice1']//a")
	public WebElement cancelbutton;

	@FindBy(xpath = "//div[@id='OverLayGenerateReturnPOSInvoice1']//a[text()='NO']")
	public WebElement nobutton;

	@FindBy(xpath = "//div[@id='OverLayGenerateReturnPOSInvoice1']//a[text()='Yes']")
	public WebElement yesbutton;

	@FindBy(xpath = "//label[contains(text(),'Pos Return Invoice Image')]/..//a")
	public WebElement Returnposinvoice;

	@FindBy(xpath = "//span[text()='Return QC Not Ok-POS Return Complete']")
	public WebElement returnqcnotok;

	@FindBy(xpath = "//div[@id='ctl00_ContentPlaceHolder1_divPartnersOrderddl']")
	public WebElement selectpatner;

	@FindBy(xpath = "//*[text()='Myntra']")
	public WebElement Myntra;

	@FindBy(xpath = "(//*[text()=' All '])[2]/..//input")
	public WebElement Allcheckbox;

	@FindBy(xpath = "//*[text()='Search']")
	public WebElement search;

	@FindBy(xpath = "//*[contains(text(),'Clear & Readable Return ID sticker image*')]/..//input")
	public WebElement clearandreadable;

	@FindBy(xpath = "//*[@id='ctl00_ContentPlaceHolder1_rfvReturnIdStickerImage']")
	public WebElement errormessgageclearrandable;

	@FindBy(xpath = "//label[contains(text(),'Clear & Readable Master bag ID image')]/../input")
	public WebElement returnidchosefile;

	@FindBy(xpath = "//span[text()='Stock Upload']")
	public WebElement stockupload;

	@FindBy(xpath = "//*[@*='ctl00$ContentPlaceHolder1$fuStockUpload']")
	public WebElement chosefile;

	@FindBy(xpath = "//a[text()='SAVE']")
	public WebElement Savebutton;

	@FindBy(xpath = "//input[@name='ctl00$ContentPlaceHolder1$txtPODDate']")
	public WebElement calenderfield;

	@FindBy(xpath = "//*[@name='ctl00$ContentPlaceHolder1$ddlDisputeType']")
	public WebElement typeofdispute;

	@FindBy(xpath = "//a[@id='ctl00_ContentPlaceHolder1_btnPOSSubmit']")
	public WebElement click;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnGenerateReturnPOSInvoiceYes']")
	public WebElement Yes_GenerateInvoice_btn;

	//Ticket Module elements

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement Ticketsearchfield;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Ticketsearchbtn;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvTickets_ctl02_lnkbtnTitle']")
	public WebElement Ticketid;

	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement Ticketedit;

	@FindBy(how = How.XPATH,using = "(//*[text()='Return Dispute Report'])[1]")
	public WebElement returndisputereport;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblOrderNumber'])[1]")
	public WebElement OrderNumberTicket;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblTicketNumber'])[1]")
	public WebElement TicketNumber;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblTicketType'])[1]")
	public WebElement TicketType;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblPartnerOrderNo'])[1]")
	public WebElement PartnerOrderNo;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblTicketSubject'])[1]")
	public WebElement TicketSubject;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblReason'])[1]")
	public WebElement ReasonTicket;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblMRKTOrderNo'])[1]")
	public WebElement MRKTOrderNo;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl00_lblStatus'])")
	public WebElement TicketStatus1;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl00_lblComments'])")
	public WebElement Ticketcomments1;

	@FindBy(how = How.XPATH,using = "(//*[@class='tkt_ID'])[1]")
	public WebElement Commentedby1;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl00_lblDateCreated'])[1]")
	public WebElement commenteddate1;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlTicketStatus']")
	public WebElement Ticketstatusdropdown;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudReturnImage']")
	public WebElement Imagesupload;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSubmit']")
	public WebElement Submitbutton;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl01_lblComments'])")
	public WebElement Ticketcomments2;

	@FindBy(how = How.XPATH,using = "(//*[@class='tkt_ID'])[2]")
	public WebElement Commentedby2;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl01_lblDateCreated'])[1]")
	public WebElement commenteddate2;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl01_lblStatus'])")
	public WebElement TicketStatus2;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl02_lblComments'])")
	public WebElement Ticketcomments3;

	@FindBy(how = How.XPATH,using = "(//*[@class='tkt_ID'])[3]")
	public WebElement Commentedby3;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl02_lblDateCreated'])[1]")
	public WebElement commenteddate3;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl02_lblStatus'])")
	public WebElement TicketStatus3;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl03_lblComments'])")
	public WebElement Ticketcomments4;

	@FindBy(how = How.XPATH,using = "(//*[@class='tkt_ID'])[4]")
	public WebElement Commentedby4;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl03_lblDateCreated'])[1]")
	public WebElement commenteddate4;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl03_lblStatus'])")
	public WebElement TicketStatus4;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl04_lblStatus'])")
	public WebElement TicketStatus5;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl01_dtlTicketImage_ctl00_imgImage'])")
	public WebElement Image1;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl01_dtlTicketImage_ctl01_imgImage'])")
	public WebElement Image2;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl01_dtlTicketImage_ctl02_imgImage'])")
	public WebElement Image3;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rptCommentDisplay_ctl02_dtlDocuments_ctl00_imgDocument'])")
	public WebElement Image21;

	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose'])")
	public WebElement Close;
	//View Ticket page

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[2]")
	public WebElement TicketitleView;

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[3]")
	public WebElement tickettypeview;

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[4]")
	public WebElement storecodeview;

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[5]")
	public WebElement createdby;

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[6]")
	public WebElement Datecreated;

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[7]")
	public WebElement updatedby;

	@FindBy(how = How.XPATH,using = "(//*[@class='spndates'])[8]")
	public WebElement Dateupdated;

	@FindBy(how = How.XPATH,using = "//*[text()='Enter ticket details.']")
	public WebElement err1;

	@FindBy(how = How.XPATH,using = "//*[text()='please upload the files with extention .jpg, .jpeg, .png, .bmp only.']")
	public WebElement err2;


	@FindBy(how = How.XPATH,using = "//*[contains(text(),'Store updated successfully.')]")
	public WebElement StoreSuccessmsg;

	@FindBy(how = How.XPATH, using = "//*[text()='Go To Main Menu']")
	public WebElement GoToMenu;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSave']")
	public WebElement StoreSave;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudPackingVideo']")
	public WebElement Packingvideoupload;


	public BrownTape_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
