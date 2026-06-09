package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Color_family_elements {
	WebDriver driver;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Modules'])[1]")
	public WebElement Modules;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Color Family']")
	public WebElement Color_family;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Color Family'])[2]")
	public WebElement Color_family1;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Color Family']")
	public WebElement Add_Color_Fimily_Button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anchelp-icon']")
	public WebElement Help_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtSearch'])[1]")
	public WebElement Search_txt;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_btnSearch'])")
	public WebElement Search_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='go_btn']")
	public WebElement Go_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='menuicon'])[1]")
	public WebElement Toggle_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Color Family(s) available.']")
	public WebElement No_Color_Family;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement Edit_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@value='Delete']")
	public WebElement Delete_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$gvColor$ctl02$chkPublised'])[1]")
	public WebElement Published;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$chkIsPublish']")
	public WebElement publish1;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$chkPublished']")
	public WebElement publish;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvColor_ctl02_lnkbtnTitle'])[1]")
	public WebElement Color_Title;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Created By:'])[1]")
	public WebElement CreatedBy;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Date Created:'])[1]")
	public WebElement Date_Created;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Updated By:'])[1]")
	public WebElement Updated_by;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Date Updated:'])[1]")
	public WebElement DateUpdated;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='link1_arial11'])[1]")
	public WebElement Color_list;
	
	@FindBy(how = How.XPATH,using = "//*[@class='right_content_left1']")
	public WebElement Color_lists;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtColorName'])[1]")
	public WebElement Color_Family;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rbnColorCode'])[1]")
	public WebElement Color_code_Box;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rbnColorImage'])[1]")
	public WebElement Color_Image_box;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_fudCategoryImage']")
	public WebElement Image_field;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Select color image.'])[1]")
	public WebElement Select_Image_field;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$fudCategoryImage'])[1]")
	public WebElement Image_upload;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtColorValue'])[1]")
	public WebElement Color_value;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$imgColorPicker'])[1]")
	public WebElement Color_Picker;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Color deleted successfully.'])[1]")
	public WebElement deleted_Successfull_msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='View Color'])[1]")
	public WebElement Help_txt;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtPage'])[1]")
	public WebElement Text_box;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Invalid color family.'])[1]")
	public WebElement Invalid_Color_name;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Color Family*'])[1]")
	public WebElement Color_Family_mandatory;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='#9933FF'])[1]")
	public WebElement Color_picker1;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Save'])[1]")
	public WebElement Save_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Save & Close']")
	public WebElement SaveAndClose_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement Saveandclose;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Close'])[2]")
	public WebElement Close_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Enter color family.'])[1]")
	public WebElement Enter_color_name;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Invalid color value.'])[1]")
	public WebElement Invalid_color_Value;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Enter color value.'])[1]")
	public WebElement Enter_color_value;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Color Value* '])[1]")
	public WebElement Color_value_mandatory;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='#993366'])[1]")
	public WebElement Color_Picker2;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@name='txtUserName']")
	public WebElement UserName_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@name='txtPassword']")
	public WebElement Password_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='(Image dimensions should be minimum of 90 x 60).']")
	public WebElement Image_Dimension;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please upload the files with extension .jpg, .jpeg, .gif, .png only.']")
	public WebElement File;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtShortDescription']")
	public WebElement description;
	
	@FindBy(how = How.XPATH,using = "//*[text()='0']")
	public WebElement Zero_characters;
	
	@FindBy(how = How.XPATH,using = "//*[@value='Delete']")
	public WebElement Image_Delete;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Color inserted successfully'])[1]")
	public WebElement Inserted_successfully;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Site Mangement']")
	public WebElement site_mangement;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Brand']")
	public WebElement Brand;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Close']")
	public WebElement close;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnAddBrand']")
	public WebElement Add_Brand;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtBrandName']")
	public WebElement Brand_name;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No brand(s) available.']")
	public WebElement No_brands;
	
	@FindBy(how = How.XPATH,using = "//*[text()='of 1 Page']")
	public WebElement Pages;
	
	@FindBy(how = How.XPATH,using = "//*[text()='4 items']")
	public WebElement Items;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Next ']")
	public WebElement Next_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Brand deleted successfully.']")
	public WebElement Brand_Deleted;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Brand  updated successfully']")
	public WebElement Brand_Successfully;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Brand Name*']")
	public WebElement Brand_mandatory;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter brand name.']")
	public WebElement Enter_brandName;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public Color_family_elements(WebDriver driver)

	{

		this.driver = driver;

	}

}
