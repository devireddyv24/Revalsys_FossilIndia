package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Change_Courier_Elements {
	
	@FindBy (how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement Main_menu;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")
	public WebElement Site_activity;
	
	@FindBy (how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")
	public WebElement Site_Search_Textbox;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Modules'])[1]")
	public WebElement Modules;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ModuleManageInput']")
	public WebElement module_Search_Textbox;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Change Courier']")
	public WebElement Change_Courier_Module;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Courier']")
	public WebElement Courier_Module;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Order Management']")
	public WebElement Order_Management_Module;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement Courierpincode_Search_box;

	@FindBy (how = How.XPATH,using = "//*[text()='Courier Service Name:']")
	public List<WebElement> Couriers_Grid;

	@FindBy (how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_chkPublish'])[1]")
	public WebElement Publishcheckbox;
	
	@FindBy (how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose'])[1]")
	public WebElement SAVEANDCLOSEBTN;
	
	@FindBy (how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose'])[1]")
	public WebElement CLOSEBTN;
	
	@FindBy (how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblSuccess'])[1]")
	public WebElement CourierUpdtaesucmsg;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Change Courier'])[2]")
	public WebElement Change_Courier_Module1;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Change Courier'])[3]")
	public WebElement Change_Courier_Module3;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='anchelp-icon'])")    
	public  WebElement Helpbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_btnGo'])")    
	public  WebElement Gobtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_uscHelp_tdHelp'])")    
	public  WebElement ViewHelp;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='menuicon'])")    
	public  WebElement MenuPanel;
	
	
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
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Change Courier'])[1]")
	public WebElement Change_Courier_Module2;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Change Courier'])[1]")
	public WebElement Change_Courier_Page;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Order_Number_Search_box;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_btn_Change_Courier_module;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClearAll']")
	public WebElement Clear_all_btn_Change_courier_module;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='tbl-alink'])[1]")
	public WebElement Results_Change_Courier_Module;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Search_Textbox_Change_Courier;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Order(s) not found']")
	public WebElement Orders_Not_Found_Message;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[1]")
	public WebElement Checkbox1;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[2]")
	public WebElement Checkbox2;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[3]")
	public WebElement Checkbox3;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[4]")
	public WebElement Checkbox4;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[5]")
	public WebElement Checkbox5;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[6]")
	public WebElement Checkbox6;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[7]")
	public WebElement Checkbox7;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[8]")
	public WebElement Checkbox8;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[9]")
	public WebElement Checkbox9;
	
	@FindBy (how = How.XPATH,using = "(//*[@type = 'checkbox'])[10]")
	public WebElement Checkbox10;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnChangeCourier']")
	public WebElement Change_Courier_btn;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Courier has been changed successfully']")
	public WebElement Success_message;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Please select at least one item.']")
	public WebElement Error_Message;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Select To Courier.']")
	public WebElement Error_message_To_Courier_dropdown;
	
	@FindBy (how = How.XPATH,using = "//*[@class='tbl-alink']")
	public WebElement Order_Number;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='spncreatedby'])[1]")
	public WebElement Order_status;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='spncreatedby'])[2]")
	public WebElement Order_Date;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='spncreatedby'])[3]")
	public WebElement Pincode;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='spncreatedby'])[4]")
	public WebElement Courier_Name;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$gvStoreOrders$ctl02$ddlCourier']")
	public WebElement To_Courier_dropdown;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPageSize']")
	public WebElement Item_textbox;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Order Management']")
	public WebElement Order_management_module;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Search_box_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_btn_oms;
	
	@FindBy (how = How.XPATH,using = "(//*[text()='Edit'])[2]")
	public WebElement Edit_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblOrderStatus']")
    public WebElement Order_Status_oms;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnNext']")
	public WebElement Next_arrow;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnPrevious']")
	public WebElement Previous_Arrow;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='uparrow'])[1]")
	public WebElement Up_Arrow;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='downarrow'])[1]")
	public WebElement Down_Arrow;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnLast']")
	public WebElement Right_Double_Arrow;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnFirst']")
	public WebElement Left_Double_Arrow;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPage']")
	public WebElement Page_number;
	
	@FindBy (how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPageSize']")
	public WebElement Item_number;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnGo']")
	public WebElement Go_btn;
	
	@FindBy (how = How.XPATH,using = "//*[@id='anchelp-icon']")
	public WebElement Help_btn;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_uscHelp_tdHelp']")
	public WebElement Help_content;
	
	@FindBy (how = How.XPATH,using = "//*[@class='menuicon']")
	public WebElement Toggle_btn;
	
	//Pagination
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPaging']")
	public WebElement Pages;
	
	@FindBy (how = How.XPATH,using = "//*[@class='previousrecordbtnroundedright']")
	public WebElement Next;
	
	@FindBy (how = How.XPATH,using = "//*[@class='previousrecordbtnrounded']")
	public WebElement Previous;
	
	@FindBy (how = How.XPATH,using = "//*[@title='last']")
	public WebElement Last;
	
	
	@FindBy (how = How.XPATH,using = "//*[@title='First']")
	public WebElement First;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPage']")
	public WebElement Pagenumber;
	
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPageSize']")
	public WebElement PageSize;
	
	@FindBy (how = How.XPATH,using = "//*[@class='grid_color1']")
	public WebElement ItemSize;
		
	@FindBy (how = How.XPATH,using = "//*[text()=' next ']")
	public WebElement NextButton;
		
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnGo']")
	public WebElement GoButton;
		
	@FindBy (how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClearAll']")
	public WebElement ClearAll;
	

		
		
		
	

}
