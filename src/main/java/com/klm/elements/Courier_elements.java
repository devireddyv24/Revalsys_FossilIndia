package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Courier_elements {
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")     // written by sasikanth
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Mangement'])")
	public WebElement Site_Management;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Modules'])[1]")
	public WebElement Modules;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Courier'])")
	public WebElement Courier_module;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Add Courier Service'])")
	public WebElement Add_Courier_service;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='View Courier Upload(s)'])")
	public WebElement View_courier_service_module;
	

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnAddEmployee']")
	public WebElement courier_upload_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnSampleCourierUpload']")
	public WebElement sample_file_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$fudCourierMasterFile']")
	public WebElement upload_file_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlDay']")
	public WebElement schedule_date_day;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='30'])")
	public WebElement dropdown_value1_date;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='30'])")
	public WebElement dropdown_value2_date;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlMonth']")
	public WebElement schedule_date_month;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Dec'])")
	public WebElement dropdown_value1_month;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlYear']")
	public WebElement schedule_date_year;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='2021'])")
	public WebElement dropdown_value1_year;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlHours']")
	public WebElement schedule_date_hours;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='11'])")
	public WebElement dropdown_value1_hours;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlMins']")
	public WebElement schedule_date_mins;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='15'])")
	public WebElement dropdown_value1_mins;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlMeridian']")
	public WebElement schedule_date_meridian;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='AM'])")
	public WebElement dropdown_value1_meridian;
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkPublish']")
	public WebElement Publish_checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCourierName']")
	public WebElement courier_name_dropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='DELHIVERY'])")
	public WebElement dropdown_value1_delhivery;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='DOTZOT'])")
	public WebElement dropdown_value2_Dotzot;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='FLIP KART'])")
	public WebElement dropdown_value3_Flipkart;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='BlueDart'])")
	public WebElement dropdown_value4_bluedart;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='EcomExpress'])")
	public WebElement dropdown_value5_Ecomexpress;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPinCode']")
	public WebElement pincode_field;

	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCountry']")
	public WebElement country_dropdown;

	
	@FindBy(how = How.XPATH,using = "(//*[text()='India'])")
	public WebElement dropdown_value1_india;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='ITALY'])")
	public WebElement dropdown_value2_italy;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='UNITED STATES'])")
	public WebElement dropdown_value3_unitedstates;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlState']")
	public WebElement state_dropdown;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='ANDHRA PRADESH'])")
	public WebElement dropdown_value1_AP;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCity']")
	public WebElement  city_dropdown;
	

	@FindBy(how = How.XPATH,using = "(//*[text()='ACHAMPET'])")
	public WebElement dropdown_value1_guntur;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='ADILABAD'])")
	public WebElement dropdown_value1_ADILABAD;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlZone']")
	public WebElement  zone_dropdown;
	

	@FindBy(how = How.XPATH,using = "(//*[text()='SOUTH'])")
	public WebElement dropdown_value1_south;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMinimumHours']")
	public WebElement  SLA_Min_hours;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtMaximumHours']")
	public WebElement  SLA_Max_hours;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rbnCODNo']")
	public WebElement  COD_NO_Radiobutton;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rbnCODYes']")
	public WebElement  COD_YES_Radiobutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rbnPickUpNo']")
	public WebElement  Pickup_NO_Radiobutton;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rbnPickUpYes']")
	public WebElement  Pickup_YES_Radiobutton;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rblDeliveryNo']")
	public WebElement  Delivery_NO_Radiobutton;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rblDeliveryYes']")
	public WebElement  Delivery_YES_Radiobutton;

	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlBiling']")
	public WebElement  Billing_dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlBiling']/option[2]")
	public WebElement dropdown_value1_01_billing;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='02'])")
	public WebElement dropdown_value1_02_billing;
	
	
	
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCODRealization']")
	public WebElement  COD_Realization_dropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='01'])[2]")
	public WebElement dropdown_value1_01_COD;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='02'])[2]")
	public WebElement dropdown_value1_02_COD;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlPerformance']")
	public WebElement  performance_dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlPerformance']/option[3]")
	public WebElement dropdown_value1_01_Performance;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='02'])[3]")
	public WebElement dropdown_value1_02_Performance;
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCustomerExperiance']")
	public WebElement  custom_experience_dropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='01'])[4]")
	public WebElement dropdown_value1_01_customexperience;
	

	@FindBy(how = How.XPATH,using = "(//*[text()='02'])[4]")
	public WebElement dropdown_value1_02_customexperience;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptCOD$ctl00$txtCODPrice']")
	public WebElement  COD_price_500;
	
	/*@FindBy(how = How.XPATH,using = "(//*[@class='calendar']//table/tbody/tr/td[text()='11'])[12]")
	public WebElement  select_start_date;*/

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptCOD$ctl01$txtCODPrice']")
	public WebElement  COD_price_1000;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptCOD$ctl02$txtCODPrice']")
	public WebElement  COD_price_1500;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptPrePaid$ctl00$txtPrePaidPrice']")
	public WebElement  Prepaid_500;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptPrePaid$ctl01$txtPrePaidPrice']")
	public WebElement  Prepaid_1000;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptPrePaid$ctl02$txtPrePaidPrice']")
	public WebElement  Prepaid_1500;
	
	
	
	
	
	/*@FindBy(how = How.XPATH,using = "(//*[@class='calendar']//table/tbody/tr/td[text()='14'])[12]")
	public WebElement  select_end_date;*/
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptSpeedPostCod$ctl00$txtSpeedPostCodPrice']")
	public WebElement  Speed_post_cod_50;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptSpeedPostCod$ctl01$txtSpeedPostCodPrice']")
	public WebElement  Speed_post_cod_200;
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptSpeedPostPrepaid$ctl00$txtSpeedPostPrePaidPrice']")
	public WebElement  Speed_post_prepaid_50;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$rptSpeedPostPrepaid$ctl01$txtSpeedPostPrePaidPrice']")
	public WebElement  Speed_post_prepaid_200;
	

	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtRoutingCityCode']")
	public WebElement  Routing_city_code;
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[@name='chkImagePublish'])")
	public WebElement  publish_checkbox_in_images;
	
	

	@FindBy(how = How.XPATH,using = "//*[@name='fudPageImage']")
	public WebElement  Upload_image;
		
	
	@FindBy(how = How.XPATH,using = "//*[text()='Save']")
	public WebElement  save;
	
	

	@FindBy(how = How.XPATH,using = "//*[@id='gvHomePageTemplateImage_ctl01_chkSelectAllCheckboxes']")
	public WebElement  All_checkbox;
	
	

	@FindBy(how = How.XPATH,using = "//*[@id='gvHomePageTemplateImage_ctl02_chkImage']")
	public WebElement  singlebox_checkbox;
	
	
	
	
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPage']")
	public WebElement  Page_number;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPageSize']")
	public WebElement  Page_size;
	
	@FindBy(how = How.XPATH,using = "//*[@class='uparrow']")
	public WebElement  uparrow_pagenumber;
	
	@FindBy(how = How.XPATH,using = "//*[@class='downarrow']")
	public WebElement  downarrow_pagenumber;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='downarrow'])[2]")
	public WebElement  uparrow_pagesize;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='uparrow'])[2]")
	public WebElement  downarrow_pagesize;
	
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@class='icon-edit']")
	public WebElement EDIT;  
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Submit'])")
	public WebElement SUBMIT;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvCourierUpload_ctl02_lnkOriginalFile']")
	public WebElement download_orginal_file_btn;

	@FindBy(how = How.XPATH,using = "//*[@class='spnHelp']")
	public WebElement HELP;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement  search_bar;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlState']")
	public WebElement  All_state_dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[text()='ANDHRA PRADESH']")
	public WebElement  dropdown_value_AP;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCourier']")
	public WebElement  All_courier_name_dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[text()='DELHIVERY']")
	public WebElement  dropdown_value1_Delihivery;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement  search_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClearAll']")
	public WebElement  ClearAll_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement  Extract_button;
	
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Delete'])")
	public WebElement  delete_button;

	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Save'])")
	public WebElement Save_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_divSaveClose']")
	public WebElement SaveAndClose_btn;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Close'])[2]")
	public WebElement Close_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnGo']")             // written by sasikanth
	public WebElement Go_button;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Courier Service']")
	public WebElement AddCourierPage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No courier service(s) available.']")
	public WebElement NoReords;
	
}

	
	
	
	
	

	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	