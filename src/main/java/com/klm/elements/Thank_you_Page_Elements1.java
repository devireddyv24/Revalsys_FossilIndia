package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Thank_you_Page_Elements1 {
	
	@FindBy(how = How.XPATH, using = "//*[@id='form1Example1']")
	public WebElement Existing_User_Email_Address;
	
	@FindBy(how = How.XPATH,using="//*[@id='promo']")
	public WebElement PromoCode;

	@FindBy(how = How.XPATH,using = "//*[@alt='header-search']")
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

	@FindBy(how = How.XPATH, using = "//*[@id='btn-chkout']")
	public WebElement Proceed_To_check_Out;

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

	@FindBy(how = How.XPATH, using = "//*[text()='PG Failure Panel']")
	public WebElement Home_Pg_Failure_Panel;

	@FindBy(how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Pg_Failure_Panel_Order_No;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Pg_Failure_Panel_Search_Btn_;

	@FindBy(how = How.XPATH, using = "(//*[@title='Order Number'])[1]")
	public WebElement Pg_Failure_Panel_Actual_Order_Number;
	
	@FindBy(how = How.XPATH, using = "//*[@id='main-content']/div/div/div/div/div[2]/div[2]/label")
	public WebElement OrderNumber;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"main-content\"]/div/div/div/div/div[2]/div[1]/label")
	public WebElement OrderDate;
	
	@FindBy(how = How.XPATH, using = "//*[@class='shipping-total-cost']")
	public WebElement ShippingCost;
	
	@FindBy(how = How.XPATH, using = "//*[@class='sub-total font-600']")
	public WebElement Subtotal;
	
	@FindBy(how = How.XPATH, using = "//*[@class='grand-total float-end font-600 fnt_12r']")
	public WebElement Grandtotal;
	
	@FindBy(how = How.XPATH, using = "(//*[@class=\"weight-bold\"])[1]")
	public WebElement ShippingAddress_Name;
	
	@FindBy(how = How.XPATH, using = "(//*[@class=\"weight-bold\"])[2]")
	public WebElement ShippingAddress_Address;
	
	@FindBy(how = How.XPATH, using = "(//*[@class=\\\"weight-bold\\\"])[3]")
	public WebElement ShippingAddress_MobileNo;
	
	
	
	//OMS VIEW PAGE ELEMENTS
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement OMSSearchtext;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement OMSSearchbutton;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders\"]/tbody/tr[2]/td[1]/div/div[1]/div/span/span/b")
	public WebElement OrderSatusViewOrders;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_lnkbtnEdit\"]")
	public WebElement EditViewOrders;
	
	//STORE ORDER DEATILS PAGE ELEMENTS
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblAmount']")
	public WebElement totalOrderAmount;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lnkCancelOrderItemsBottom']")
	public WebElement cancelSelectedOrderbutton;

	//Thankyou Page Elements
	
	@FindBy(how = How.XPATH, using = "//*[text()='Order Number']//following::label[1]")
	public WebElement OrderNumber_Text;
	
	@FindBy(how = How.XPATH, using = "//*[@class='shipping-total-cost']")
	public WebElement Shipping_cost;
	
	@FindBy(how = How.XPATH, using = "//*[@class='grand-total text-end w-100 font-600']")
	public WebElement Grand_total;
	
	@FindBy(how = How.XPATH, using = "//*[@class='fnt_12r']")
	public WebElement Grand_total_element;
	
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
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Go To Main Menu'])")    
	public  WebElement Mainmenu;
	
	//New Elements Class
	
	@FindBy(how = How.XPATH,using = "(//*[@alt='header-icon'])[2]")
	public WebElement Homepage_Link;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='price-tag ps-2'])[1]")
	public WebElement Product1SubTotal;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='price-tag ps-2'])[2]")
	public WebElement Product2SubTotal;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='price-tag ps-2'])[3]")
	public WebElement Product3SubTotal;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='order-receipt-label float-end'])[2]")
	public WebElement Shipping_Charges;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='grand-total text-end w-100 font-600'])")
	public WebElement GrandTotal;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='col-6 col-lg-6 d-flex mb-2'])[2]/label")
	public WebElement Order_number;
	// BACKEND

	
	@FindBy(how = How.XPATH, using = "//*[@id='form1Example1']")
	public WebElement My_account;
	
	@FindBy(how = How.XPATH, using = "//*[@class='user_icon']")
	public WebElement Sign_In;


	@FindBy (how = How.XPATH,using = "//*[@id='txtUserName']")
    public WebElement username;
	
	@FindBy (how = How.XPATH,using = "//*[@id='txtPassword']")
    public WebElement password;
	
	@FindBy (how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
    public WebElement Login_btn;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement Main_menu;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")
	public WebElement Site_activity;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Order Management']")
	public WebElement Order_management_module;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Search_box_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")
	public WebElement From_date_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_btn_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@class='popup-close ']")
	public WebElement Popup_close;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Edit'])[2]")
	public WebElement Edit_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblOrderStatus']")
	public WebElement Order_status;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Billing Address']")
	public WebElement Billing_address_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails']")
	public WebElement Plus_icon;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_txtComments']")
	public WebElement comments_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ancShowStatusDetails']")
	public WebElement Plus_icon2;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$ddlStatus']")
	public WebElement Status_oms;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Yes'])[3]")
	public WebElement shipped_yes;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='popup-close'])[4]")
	public WebElement popup_close;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Order ID'])[2]")
	public WebElement order_ID_scroll ;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Yes'])[3]")
	public WebElement Delivered_yes;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='popup-close'])[4]")
	public WebElement popup_close2;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$txtDeliveryDate']")
	public WebElement Delivery_date_textbox;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$btnUpdateStatus']")
	public WebElement Save_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblCourierName']")
	public WebElement courier_oms;
	
	@FindBy (how = How.XPATH,using = "//*[text()='AWB Number']")
	public WebElement AWB_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber']")
	public WebElement AWB_number_oms;
	
	@FindBy (how = How.XPATH,using = "//*[text()='PG Offer Id']")
	public WebElement PG_offer_Id_oms;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Pending Orders']")
	public WebElement Pending_order_module;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Search_order_textbox_pending_order;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")
	public WebElement From_date_pending_order;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_btn_pending_order;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl02_cbPendingOrder']")
	public WebElement pending_order_checkbox;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Download Orders']")
	public WebElement Download_order_pending_order;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Order Scan for RTS-Invoice']")
	public WebElement Order_scan_for_RTS_invoice;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStoreOrderNumber']")
	public WebElement Scan_order_number;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Scan']")
	public WebElement Scan_btn;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_chkStoreOrderNumer']")
	public WebElement Scan_order_checkbox;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[1]")
	public WebElement Scan_order_checkbox1;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[2]")
	public WebElement Scan_order_checkbox2;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[3]")
	public WebElement Scan_order_checkbox3;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[4]")
	public WebElement Scan_order_checkbox4;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[5]")
	public WebElement Scan_order_checkbox5;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[6]")
	public WebElement Scan_order_checkbox6;
	
	@FindBy (how = How.XPATH,using = "//*[text()=' Submit ']")
	public WebElement Scan_order_submit;
	
	@FindBy (how = How.XPATH,using = "//*[@class='tbl-alink']")
	public WebElement Order_result;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Scan Invoice Before Manifest']")
	public WebElement Scan_invoice_Before_manifest_module;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnAddRTSScanUpload']")
	public WebElement RTS_Scan_upload;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_RTSScanType_0']")
	public WebElement Single_AWB_number;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlCourier']")
	public WebElement Courier_Scan_invoice_Before_manifest_module;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlPartner']")
	public WebElement Partner_Scan_invoice_Before_manifest_module;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtAWBNumber']")
	public WebElement AWB_number;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
	public WebElement Save_btn;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
	public WebElement close_btn;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Trigger Manifest']")
	public WebElement Trigger_manifest_module;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Search_trigger_manifest;
	
	@FindBy (how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$ddlTriggermanifest'])/option[3]")
	public WebElement Manifest_triggered;
	
	@FindBy (how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$ddlPartner'])/option[2]")
	public WebElement Select_partner;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCourier']")
	public WebElement Courier;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")
	public WebElement From_date_tm;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_btn_tm;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvInVoiceOrders_ctl02_chkInvoice']")
	public WebElement tm_checkbox;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[2]")
	public WebElement tm_checkbox1;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[3]")
	public WebElement tm_checkbox2;
	
	@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[4]")
	public WebElement tm_checkbox3;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkTriggerManifest']")
	public WebElement Trigger_manifest_btn;
	
	//Return flow
	
		@FindBy (how = How.XPATH,using = "(//*[text()='Return Selected Order'])[1]")
		public WebElement Return_selected_order;
		
		@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[1]")
		public WebElement checkbox_return;
		
		@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[2]")
		public WebElement checkbox_return2;
		
		@FindBy (how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$ddlReturnReason'])/option[4]")
		public WebElement Return_reason;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnItemReturnProcessTypeCustomer']")
		public WebElement customer_btn_return_selected_order;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnItemRetunnProcessTypeKK']")
		public WebElement FossilUAT_btn_return_selected_order;

		@FindBy (how = How.XPATH,using = "(//*[text()='Yes'])[2]")
		public WebElement Return_yes2;

		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_lblStoreProductName']")
		public WebElement Return_initiated_status;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName']")
		public WebElement Return_rejected_status;

		@FindBy (how = How.XPATH,using = "//*[text()='Return Orders']")
		public WebElement Return_order_module;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
		public WebElement Search_return;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
		public WebElement search_btn_return;
		
		@FindBy (how = How.XPATH,using = "(//*[text()='Edit'])[2]")
		public WebElement edit_btn_return;
		
		@FindBy (how = How.XPATH,using = "//*[text()='Return Type']")
		public WebElement Returntype;
		
		@FindBy (how = How.XPATH,using = "(//*[text()='Return Approved'])[1]")
		public WebElement Return_approved_btn;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtApprovedComments']")
		public WebElement Comments_return;
		
		@FindBy (how = How.XPATH,using = "(//*[text()='Yes'])[1]")
		public WebElement Yes_btn_return;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$btnStatusPopupYes']")
		public WebElement Yes_btn_returnaccepted;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_ancShowStatusDetails']")
		public WebElement Plus_icon_return_module;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_ancShowStatusDetails']")
		public WebElement Plus_icon_return_module2;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl02_ancShowStatusDetails']")
		public WebElement Plus_icon_return_module3;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$ddlStatus']")
		public WebElement Return_status;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl01$ddlStatus']")
		public WebElement Return_status1;
		
		@FindBy (how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$ddlStatus'])/option[3]")
		public WebElement Return_status2;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl02$ddlStatus']")
		public WebElement Return_status3;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$txtAWBNumber']")
		public WebElement AWB_return_module;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl01$txtAWBNumber']")
		public WebElement AWB_return_module1;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$txtComments']")
		public WebElement Comments_return_module;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl01$txtComments']")
		public WebElement Comments_return_module1;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl02$txtComments']")
		public WebElement Comments_return_module2;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$btnUpdateStatus']")
		public WebElement Save_return_module;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl01$btnUpdateStatus']")
		public WebElement Save_return_module1;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl02$btnUpdateStatus']")
		public WebElement Save_return_module2;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkAplyAll']")
		public WebElement Yes_btn_return2;
		
		@FindBy (how = How.XPATH,using = "//*[text()='Return Entire Order']")
		public WebElement Return_entire_order;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnEntireReturnProcessTypeCustomer']")
		public WebElement customer_btn_return;
		
		//Cancel flow
		
		@FindBy (how = How.XPATH,using = "(//*[text()='Cancel Selected Order'])[1]")
		public WebElement Cancel_selected_order_oms;
		
		@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[2]")
		public WebElement checkbox_cancel;
		
		@FindBy (how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$ddlCancelReasonName'])/option[2]")
		public WebElement Reason_Cancel;
		
		@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtReasonRemarks']")
		public WebElement Reason_remarks_Cancel;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnItemCancelProcessTypeCustomer']")
		public WebElement Customer_btn_partial_cancel_oms;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl01_lblStoreProductName']")
		public WebElement Cancelled_status;
		
		@FindBy (how = How.XPATH,using = "(//*[text()='Return Details'])[1]")
		public WebElement Return_details;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rptRefundDetails_ctl00_spnRefundAmount']")
		public WebElement Refund_amount;
		
		@FindBy (how = How.XPATH,using = "(//*[@class='popup-close'])[8]")
		public WebElement Popup_close_cancel;
		
		//Refund flow
		
		@FindBy (how = How.XPATH,using = "//*[text()='Refunds']")
		public WebElement Refunds_module;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
		public WebElement Search_refunds;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
		public WebElement search_btn_refunds;
		
		@FindBy (how = How.XPATH,using = "(//*[@type='checkbox'])[2]")
		public WebElement Checkbox_refunds;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnRefundApproveAll']")
		public WebElement Refund_approve_btn;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStoreOrders_ctl03_TempRefundOrderNumber']")
		public WebElement Refund_reference_number;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_divAddRefundCompleteUpload']")
		public WebElement Add_refund_completed_Upload;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fuRefundCompletedOrderUpload']")
		public WebElement Upload_refund_file;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
		public WebElement Save_btn_refund_upload;
		
		@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
		public WebElement Close_btn_refund_upload;
		
	public void Thank_You_Page_Script_Elements(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}



}
