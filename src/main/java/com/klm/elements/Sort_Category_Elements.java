package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Sort_Category_Elements {
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")     // written by sasikanth
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Sort Category'])")
	public WebElement Sortcategory_module;
	


	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCategory']")
	public WebElement Category_dropdown;
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Men'])")
	public WebElement category_value1_Men;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Womens'])")
	public WebElement category__value2_Womens;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Watches'])")
	public WebElement category__value3_Watches;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Bags'])")
	public WebElement category__value4_Bags;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='--Root Category--'])")
	public WebElement category__value5_Rootcategory;
	

	@FindBy(how = How.XPATH,using = "(//*[text()='Smartwatches'])[1]")
	public WebElement category__value6_Smart_Watches;
	
	
	
	

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSubCategory']")
	public WebElement Subcategory_dropdown;

	
	@FindBy(how = How.XPATH,using = "(//*[text()='jackets'])")
	public WebElement subcategory_value1_jackets;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='kurta set'])")
	public WebElement subcategory_value2_kurtaset;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='only kurta'])")
	public WebElement subcategory_value3_onlykurta;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Shoes'])")
	public WebElement subcategory_value4_shoes;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Festival Gift Card'])")
	public WebElement subcategory_value4_Festivalgiftcard;
	

	@FindBy(how = How.XPATH,using = "(//*[text()='Home Furnishing'])")
	public WebElement subcategory_value4_Homefurnsishing;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Emergency Lights'])")
	public WebElement subcategory_value4_Emergecencylights;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlCategory']/option[11]")
	public WebElement subcategory_value5_Smart_Watches;
	
	
	

	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[5]")
	public WebElement Drag_watches;
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[4]")
	public WebElement Drag_homekitchen;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[3]")
	public WebElement Drag_jackets;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[2]")
	public WebElement Drag_kurta;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[5]")
	public WebElement Drag_emegencylights;

	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[4]")
	public WebElement Drag_computeracceessories;

	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[3]")
	public WebElement Drag_Automaticharginglights;
	
	

	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[2]")
	public WebElement Drag_Solarlights;

	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[2]")
	public WebElement Drag_smart_watches;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[3]")
	public WebElement Drag_hybrid_smart_watches;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[2]")
	public WebElement Drag_watchstrap;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-title'])[3]")
	public WebElement Drag_wearos_by_google;
	
	
	/*@FindBy(how = How.XPATH,using = "(//*[@class='calendar']//table/tbody/tr/td[text()='14'])[12]")
	public WebElement  select_end_date;*/
	
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[@name='chkImagePublish'])")
	public WebElement  publish_checkbox_in_images;
	
	

	@FindBy(how = How.XPATH,using = "//*[@name='fudPageImage']")
	public WebElement  Upload_image;
		
	
	@FindBy(how = How.XPATH,using = "//*[text()='Save']")
	public WebElement  save;
	
	

	
	
	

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
	
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbtnClose'])")
	public WebElement Close_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnGo']")             // written by sasikanth
	public WebElement Go_button;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Modules'])[1]")
	public WebElement Modules;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
//	@FindBy(how = How.XPATH,using = "(//*[text()='Sort Category'])")
//	public WebElement Sort_Category_module;
	
}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	