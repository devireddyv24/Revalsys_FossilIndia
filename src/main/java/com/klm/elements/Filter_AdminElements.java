package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Filter_AdminElements {

	@FindBy(xpath = "//*[@title='Logout']")
	public WebElement Logout;

	@FindBy(how = How.XPATH, using = "//*[@id='txtUserName']")
	public WebElement Email;

	@FindBy(how = How.XPATH, using = "//*[@id='txtPassword']")
	public WebElement Password;

	@FindBy(how = How.XPATH, using = "//*[@id='lnkbtnLogin']")
	public WebElement Submit;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_divSiteActivity']")
	public WebElement SiteActivity;

	@FindBy(xpath = "//*[@class='header-menuicon-siteactivity']")
	public WebElement SiteActivity1;

	@FindBy(how = How.XPATH, using = "//*[text()='Order Management']")
	public WebElement OrderManagement;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement Searchbox;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Searchbutton;

	@FindBy(xpath = "//*[@title='Order Number']")
	public WebElement vieworder_Ordernumber;

	@FindBy(how = How.ID, using = "ctl00_ContentPlaceHolder1_lblStoreOrderNumber")
	public WebElement OrderDetails_OrderNumber;

	@FindBy(how = How.XPATH, using = "(//*[@class='productexpand'])[1]")
	public WebElement PlusIcon;

	@FindBy(how = How.XPATH, using = "(//*[@class='productexpand'])[2]")
	public WebElement PlusIcon1;

	@FindBy(how = How.XPATH, using = "(//*[@class='dropdownlistclass'])[2]")
	public WebElement Statusdropdown;

	@FindBy(how = How.XPATH, using = "//*[text()='System Verified']")
	public WebElement SystemVerified;

	@FindBy(how = How.NAME, using = "ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$txtComments")
	public WebElement Comments;

	@FindBy(how = How.NAME, using = "ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$btnUpdateStatus")
	public WebElement Save;

	@FindBy(xpath = "//*[@class='arial_12']/input")
	public WebElement systemVerified_SelectAllCheckbox;

	@FindBy(xpath = "//*[text()='Yes']")
	public WebElement systemVerified_Yesbutton;

	@FindBy(xpath = "(//*[text()='No'])[2]")
	public WebElement systemVerified_Nobutton;

	@FindBy(xpath = "(//*[@class='popup-close'])2")
	public WebElement systemVerified_popupClose;

	@FindBy(how = How.XPATH, using = "//*[text()='Ready To Scan']")
	public WebElement ReadyToScan;

	@FindBy(how = How.XPATH, using = "(//*[@title='Store Invoice Date'])[2]")
	public WebElement InvoiceDate;

	@FindBy(xpath = "(//*[@class='imgCal'])[1]")
	public WebElement InvoiceDate_calender;

	@FindBy(xpath = "//*[contains(@class,'day selected today')]")
	public WebElement InvoiceCurrentDate;

	@FindBy(how = How.NAME, using = "ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$txtStoreInvoiceNumber")
	public WebElement InvoiceNumber;

	@FindBy(how = How.NAME, using = "ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$txtAWBNumber")
	public WebElement AwbNumber;

	@FindBy(css = "textarea[title*='Comments'][name*='ctl00$ContentPlaceHolder1$repStoreOrderDetails$ctl00$txtComments']")
	public WebElement ReadyToScan_comments;

	@FindBy(xpath = "(//*[@title='Save'])[2]")
	public WebElement SaveButton;

	// success message
	@FindBy(xpath = "//*[text()='OrderItem(s) updated successfully.']")
	public WebElement SystemVerified_SuccessMessage;

	@FindBy(how = How.XPATH, using = "(//*[@title='Close'])[2]")
	public WebElement Close;

	@FindBy(how = How.XPATH, using = "//*[text()='Go To Main Menu']")
	public WebElement GoToMenu;

	@FindBy(how = How.XPATH, using = "//*[text()='Print Invoice']")
	public WebElement PrintInvoice;

	@FindBy(xpath = "//*[@title='Search for Order Number']")
	public WebElement PrintInvoice_SearchForOrdernumber;

	@FindBy(xpath = "//*[text()='No items found']")
	public WebElement PrintInvoice_NoItemsFound;

	@FindBy(xpath = "//*[@title='Cancel Invoice']")
	public WebElement PrintInvoice_CancelInvoiceCheckBox;

	@FindBy(xpath = "//*[@title='Courier']")
	public WebElement PrintInvoice_CourierService;

	@FindBy(xpath = "//*[@title='Printed / NonPrinted']")
	public WebElement PrintInvoice_PrinedOrNonprinted;

	@FindBy(xpath = "//*[@title='From Date']")
	public WebElement PrintInvoice_FromDate;

	@FindBy(xpath = "(//*[@class='input-label-title'])[4]")
	public WebElement PrintInvoice_FromDate_label;

	@FindBy(xpath = "(//*[contains(@class,'button')]/div)[11]")
	public WebElement PrintInvoice_FromDate_prevyear;

	@FindBy(xpath = "(//tr[contains(@class,'headrow')])[2]/td[1]/div")
	public WebElement PrintInvoice_FromDate_prevyear1;

	@FindBy(xpath = "(//*[contains(@class,'button')]/div)[14]")
	public WebElement PrintInvoice_FromDate_Nextyear;

	@FindBy(xpath = "//*[contains(@class,'day selected today')]")
	public WebElement PrintInvoice_FromDate_day;

	// error message
	@FindBy(xpath = "//*[text()='From date should not be greater than current date.']")
	public WebElement PrintInvoice_FromDate_ErorMessage;

	@FindBy(xpath = "//*[@title='To Date']")
	public WebElement PrintInvoice_ToDate;

	@FindBy(xpath = "(//*[@class='imgCal'])[2]")
	public WebElement PrintInvoice_ToDate_calender;

	@FindBy(xpath = "//*[contains(@class,'day selected today')]")
	public WebElement PrintInvoice_ToDate_Currentday;

	@FindBy(xpath = "(//*[contains(@class,'button')]/div)[24]")
	public WebElement PrintInvoice_ToDate_prevyear;

	@FindBy(xpath = "(//*[contains(@class,'button')]/div)[28]")
	public WebElement PrintInvoice_ToDate_Nextyear;

	@FindBy(xpath = "(//*[contains(@class,'day selected')])[3]")
	public WebElement PrintInvoice_ToDate_day;

	// error message
	@FindBy(xpath = "//*[text()='To date should be greater than or equal to start date.']")
	public WebElement PrintInvoice_ToDate_ErorMessage1;

	@FindBy(xpath = "//*[text()='To date should not be greater than the current date.']")
	public WebElement PrintInvoice_ToDate_ErorMessage2;

	@FindBy(xpath = "//*[@title='Order Status']")
	public WebElement PrintInvoice_state;

	@FindBy(xpath = "//*[text()='Search']")
	public WebElement PrintInvoice_SearchButton;

	@FindBy(xpath = "//*[text()='Clear All']")
	public WebElement PrintInvoice_ClearAllButton;

	@FindBy(xpath = "//*[@title='Print Invoice']")
	public WebElement PrintInvoiceButton;

	@FindBy(xpath = "(//*[@title='Select'])[2]/input")
	public WebElement PrintInvoice_SelectCheckbox;

	@FindBy(xpath = "//*[@title='Page Number']")
	public WebElement PrintInvoice_pages_TextBox;

	@FindBy(xpath = "(//*[@class='uparrow'])[1]")
	public WebElement PrintInvoice_pages_Uparrow;

	@FindBy(xpath = "(//*[@class='downarrow'])[1]")
	public WebElement PrintInvoice_Pages_DownArrow;

	@FindBy(xpath = "//*[@title='Previous ']")
	public WebElement PrintInvoice_pages_previous;

	@FindBy(xpath = "//*[@title='Next ']")
	public WebElement PrintInvoice_pages_Next;

	@FindBy(xpath = "//*[@title='First']")
	public WebElement PrintInvoice_pages_FirstPage;

	@FindBy(xpath = "//*[@title='last']")
	public WebElement PrintInvoice_pages_LastPage;

	@FindBy(xpath = "//*[@title='PageSize']")
	public WebElement PrintInvoice_Items_TextBox;

	@FindBy(xpath = "(//*[@class='uparrow'])[2]")
	public WebElement PrintInvoice_items_UpArrow;

	@FindBy(xpath = "(//*[@class='downarrow'])[2]")
	public WebElement PrintInvoice_Items_DownArrow;

	@FindBy(xpath = "//*[@title='Go']")
	public WebElement PrintInvoice_GoButton;

	@FindBy(xpath = "//*[contains(@class,'tbl-alink')]")
	public WebElement printInvoice_OrderNumber;

	@FindBy(xpath = "//*[text()='Cancel Entire Order']")
	public WebElement CancelEntireOrder;

	@FindBy(xpath = "(//*[@title='Reason'])[2]")
	public WebElement Cancelorder_Reason;

	@FindBy(xpath = "//*[@title='Reason Remarks']")
	public WebElement Cancelorder_ReasonRemarks;

	@FindBy(xpath = "(//*[text()='Manyavar'])[5]")
	public WebElement Cancelorder_ManyavarButton;

	@FindBy(xpath = "(//*[@title='Customer'])[3]")
	public WebElement Cancelorder_CustomerButton;

	@FindBy(id = "ctl00_ContentPlaceHolder1_repStoreOrderDetails_ctl00_hlInvoicePdf")
	public WebElement pdfIcon;

	@FindBy(how = How.ID, using = "AiteActivityManageInput")
	public WebElement Searchbox1;

	@FindBy(how = How.XPATH, using = "//*[text()='Scan Invoice Before Manifest']")
	public WebElement ScanInvoiceBeforeManifest;

	@FindBy(how = How.XPATH, using = "//*[@class='menuicon']")
	public WebElement MenuinScanInvoiceBeforeManifest;

	@FindBy(how = How.ID, using = "ctl00_ContentPlaceHolder1_lnkbtnAddRTSScanUpload")
	public WebElement RTSscanUploadinScanInvoiceBeforeManifest;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_RTSScanType_0']")
	public WebElement SingleAWBNumberinScanInvoiceBeforeManifest;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlPartner']")
	public WebElement PartnerinScanInvoiceBeforeManifest;

	@FindBy(how = How.XPATH, using = "//*[text()='CSM']")
	public WebElement CSMPartnerinScanInvoiceBeforeManifest;

	@FindBy(how = How.NAME, using = "ctl00$ContentPlaceHolder1$txtAWBNumber")
	public WebElement AWBnumberinScanInvoiceBeforeManifest;

	@FindBy(how = How.ID, using = "ctl00_ContentPlaceHolder1_lnkbtnSave")
	public WebElement SaveinScanInvoiceBeforeManifest;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")
	public WebElement Success;

	@FindBy(how = How.XPATH, using = "//*[text()='Trigger Manifest']")
	public WebElement TriggerManifestmodule;

	@FindBy(how = How.ID, using = "ctl00_ContentPlaceHolder1_gvInVoiceOrders_ctl02_chkInvoice")
	public WebElement SelectCheckbox;

	@FindBy(how = How.ID, using = "ctl00_ContentPlaceHolder1_lnkTriggerManifest")
	public WebElement TriggerManifestbutton;

	@FindBy(how = How.XPATH, using = "//*[text()='Shipped']")
	public WebElement Shipped;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblupdatemsg']")
	public WebElement SuccessinOMS;

	@FindBy(how = How.XPATH, using = "//*[text()='Delivered']")
	public WebElement Delivered;
	
	//Filters
	
	@FindBy(xpath="//*[@class='header-menuicon-modules']")
	public WebElement Modules;
	
	@FindBy(xpath="//*[text()='Filters']")
	public WebElement Filters;
	
	@FindBy(xpath="//*[@class='headding_text']")
	public WebElement ViewFiltersPAge;
	
	@FindBy(xpath="//*[@title='Search Filter']")
	public WebElement ViewFilterspage_SearchInputField;
	
	@FindBy(xpath="(//*[@class='submitbtn'])[1]")
	public WebElement ViewFiltersPage_SearchButton;
	
	@FindBy(xpath="//*[@class='view-pro-details noviewimg']")
	public WebElement ViewFilterspage_FilterDetails;
	
	@FindBy(xpath="(//*[@class='noRecords'])[2]")
	public WebElement ViewFiltersPage_NoFiltersAvailableErrMsg;
	
	@FindBy(xpath="(//*[@class='submitbtn'])[2]")
	public WebElement ViewFiltersPage_gobutton;
	
	@FindBy(xpath="//*[@class='icon-edit']")
	public WebElement ViewFiltersPage_EditIcon;
	
	@FindBy(xpath="//*[text()='Edit Filter']")
	public WebElement EditFilterpage;
	
	@FindBy(xpath="//*[@title='Publish']/input")
	public WebElement EditFilterPage_PublishCheckBox;
	
	@FindBy(xpath="//*[@title='Filter Name']")
	public WebElement EditFilterPage_FilterNameField;
	
	@FindBy(xpath="(//*[@class='input-label-title'])[1]")
	public WebElement EditFilterpage_FilterNameFieldLabel;
	
	@FindBy(xpath="//*[@title='Filter Code']")
	public WebElement EditFilterPage_FilterCodeField;
	
	@FindBy(xpath="(//*[@class='input-label-title'])[2]")
	public WebElement EditFilterPage_FilterCodeFieldLabel;
	
	@FindBy(xpath="//*[@title='Save']")
	public WebElement Filters_SaveButton;
	
	@FindBy(xpath="//*[@class='save_close']")
	public WebElement Filters_SaveandCloseButton;
	
	@FindBy(xpath="//*[@class='close_icon']")
	public WebElement Filters_CloseButton;
	
	@FindBy(xpath="//*[@title='Filter Options']")
	public WebElement EditFilterPage_FilteroptionsButton;
	
	@FindBy(xpath="//*[text()='Add Filter Option']")
	public WebElement AddfilterOptionPage;
	
	@FindBy(xpath="//*[@title='Filter Option']")
	public WebElement AddFilterOption_FilterOptionField;
	
	@FindBy(xpath="//*[@class='submitbtn']")
	public WebElement AddFilterOption_SubmitButton;
	
	@FindBy(xpath="//*[@class='submitbtn btn-clear']")
	public WebElement AddFilterOption_ClearButton;
	
	@FindBy(xpath="//*[@title='Published']")
	public WebElement Addfilteroption_published;
	
	@FindBy(xpath="//*[@title='Published']")
	public WebElement Addfilteroption_Unpublished;
	
	@FindBy(xpath="//*[@class='icon-edit']")
	public WebElement Addfilteroption_EditIcon;
		
	@FindBy(xpath="//*[@class='icon-delete']")
	public WebElement Addfilteroption_DeleteIcon;
	
	@FindBy(xpath="//*[@class='SuccessMsg']")
	public WebElement Addfilteroption_Successmesage;
	
	@FindBy(xpath="//*[@class='icon-delete']")
	public WebElement EditFilterPage_DeleteIcon;
	
	@FindBy(xpath="//*[@class='SuccessMsg']")
	public WebElement EditFilterPage_Successmesage;
	
	@FindBy(xpath="(//*[@class='icon-delete'])[4]")
	public WebElement ViewFiltersPage_Deleteicon;
	
	@FindBy(xpath="//*[@title='Add Filter']")
	public WebElement ViewFiltersPage_AddFilterButton;
	
	@FindBy(xpath="//*[text()='Add Filter']")
	public WebElement AddFilterPage;
	
	@FindBy(xpath="//*[@class='input-label-title']")
	public WebElement AddFilterPage_FilterNameLabel;
	
	@FindBy(xpath="//*[@title='Filter Name']")
	public WebElement AddFilterPage_FilterNameField;
	
	@FindBy(xpath="//*[text()='Enter a Filter name.']")
	public WebElement AddFilterPage_EnterFilterNameErrMsg;
	
	@FindBy(xpath="//*[text()='Filter with same name Already exists.']")
	public WebElement AddFilterPage_FilterAlreadyExistsErrMsg;
	
	@FindBy(xpath="//*[@class='SuccessMsg']")
	public WebElement AddfilterPage_SuccessMessage;
	
	@FindBy(xpath="//*[@title='Filter Options']")
	public WebElement AddFilterPage_FilterOptionsButton;
	
	@FindBy(xpath="//*[text()='Filter Option *']")
	public WebElement AddFilterPage_FilterOptionlabel;
	
	@FindBy(xpath="//*[@title='Filter Option']")
	public WebElement AddFilterPage_FilterOptionField;
	
	@FindBy(xpath="//*[text()='Filter option already exist(s)!']")
	public WebElement Addfilterpage_FilterOptionFieldErrMsg;
	
	@FindBy(xpath="//*[@title='Page Number']")
	public WebElement ViewFilterPage_pgenumberfield;
	
	@FindBy(xpath="(//*[@class='downarrow'])[1]")
	public WebElement ViewFiltersPage_PageNumber_DownArrow;
	
	@FindBy(xpath="(//*[@class='uparrow'])[1]")
	public WebElement ViewFiltersPage_PageNumber_UpArrow;
	
	@FindBy(xpath="//*[@title='Previous ']")
	public WebElement ViewFiltersPage_PageNumber_Prev;
	
	@FindBy(xpath="//*[@title='Next ']")
	public WebElement ViewFiltersPage_PageNumber_Next;
	
	@FindBy(xpath="//*[@title='Last']")
	public WebElement ViewFiltersPage_PageNumber_LastPage;
	
	@FindBy(xpath="//*[@title='First']")
	public WebElement ViewFiltersPage_PageNumber_Firstpage;
	
	@FindBy(xpath="//*[@title='Page Size']")
	public WebElement ViewFiltersPage_ItemsNumberField;
	
	@FindBy(xpath="(//*[@class='downarrow'])[2]")
	public WebElement ViewFiltersPage_ItemsNumber_DownArrow;
	
	@FindBy(xpath="(//*[@class='uparrow'])[2]")
	public WebElement ViewFiltersPage_ItemsNumber_UpArrow;

	@FindBy(xpath="//*[text()='Product']")
	public WebElement Product;
	
	@FindBy(xpath="//*[@class='headding_text']")
	public WebElement ViewProductspage;
	
	@FindBy(xpath="//*[@class='tab-smallheading']") 
	public WebElement productname;
	
	@FindBy(xpath="//*[@title='General']")
	public WebElement ViewProducts_GeneralButton;
	
	@FindBy(xpath="//*[@title='Filters']")
	public WebElement ViewProducts_FiltersButton;
	
	@FindBy(xpath="(//*[@class='icon-edit'])[3]")
	public WebElement ViewProducts_EditButton;
	
	@FindBy(xpath="//*[@class='ParentNode']")
	public WebElement ViewProducts_AllfiltersHierarchy;
	
	@FindBy(id="ctl00_ContentPlaceHolder1_tvAttributest277")
	public WebElement ViewProducts_FilterAddedVisible;
	
	@FindBy(id="ctl00_ContentPlaceHolder1_tvAttributesn2CheckBox")
	public WebElement ViewProducts_FirstFilterCheckBox;
}
