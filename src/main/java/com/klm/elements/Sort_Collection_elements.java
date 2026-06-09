package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.How;


public class Sort_Collection_elements {
	public WebDriver driver;
	//public StaticData Data;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Color Family']")
	public WebElement Color_family;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Color Family']")
	public WebElement Add_Color_Fimily_Button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anchelp-icon']")
	public WebElement Help_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtSearch'])[1]")
	public WebElement Search_txt;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$btnSearch'])[1]")
	public WebElement Search_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='go_btn']")
	public WebElement Go_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='menuicon'])[1]")
	public WebElement Toggle_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Color Family(s) available.']")
	public WebElement No_Color_Family;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement Edit_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Delete'])[1]")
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
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Image* '])[1]")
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
	
	//Collection Locators
	
	@FindBy(how = How.XPATH,using = "//*[text()='Collection']")
	public WebElement Collection;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkStoreBoxes']")
	public WebElement Categories;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Add Collection'])")
	public WebElement ADD_Collection;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPublish']")
	public WebElement Publish;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtCollectionName'])[1]")
	public WebElement Collection_Name;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter collection name.']")
	public WebElement CollectionName_Error_MSG;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Collection name already exists.']")
	public WebElement CollectionName_Error_Msg2;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_imgDropDown']")
	public WebElement Catalogues;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select All']")
	public WebElement Select_All;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Men']")
	public WebElement checkbox1;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Ethnic Wear']")
	public WebElement checkbox2;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Close'])[1]")
	public WebElement Catalogue_close;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Select catalogue.'])[1]")
	public WebElement Catalogue_Error_MSG;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ImageUploading$fuUploadingImage']")
	public WebElement Image;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ImageUploading$btnCrop']")
	public WebElement Crop_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='View ']")
	public WebElement View_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='popup-close'])[2]")
	public WebElement Image_close;
	
	@FindBy(how = How.XPATH,using = "(//*[@value='Delete'])")
	public WebElement Image_delete_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtAlternateText'])")
	public WebElement Alternate_txt;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Enter alternate text.'])[2]")
	public WebElement Alternate_txt_ErrorMSG;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtShortDescription'])")
	public WebElement Description_txt;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='0'])")
	public WebElement Description_txt1;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtH1Tag'])")
	public WebElement H1Tag;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='SEO'])")
	public WebElement SEO;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCatalogue']")
	public WebElement Catalogue_seo;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCatalogue']/option[2]")
	public WebElement Catalogue_value;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Select catalogue.'])[2]")
	public WebElement Catalogue_ErrorMSG2;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Submit'])")
	public WebElement submit;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Clear'])")
	public WebElement Clear;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtMetaTitleTab'])")
	public WebElement MetaTitle;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtMetaKeywordsTab'])")
	public WebElement MetaKeyword;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtMetaDescriptionTab'])")
	public WebElement MetaDescription;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Collectin seo inserted successfully.'])")
	public WebElement CollectionSuccess_msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Collectin seo deleted successfully.']")
	public WebElement Seo_deleted;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Edit']")
	public WebElement Seo_Edit;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Delete'])[2]")
	public WebElement Seo_delete;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Sort Collection']")
	public WebElement Sort_collection;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCatelogue']/option[2]")
	public WebElement Catalogue_value1;
	
	@FindBy(how = How.XPATH,using = "//*[@class='dynatree-node dynatree-exp-c dynatree-ico-c']")
	public WebElement From;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Collection Name Reval Test adapted']")
	public WebElement To;
	
	@FindBy(how = How.XPATH,using = "//*[@class='dot menudotlightblue']")
	public WebElement Menu_button;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Product']")
	public WebElement Product;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Product']")
	public WebElement Add_product;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlPartnerBrand']/option[2]")
	public WebElement Brand_drop;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Catalouge seo already exists']")
	public WebElement already_seo;
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlGender']/option[2]")
	public WebElement gender_drop;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlColor']/option[2]")
	public WebElement color_drop;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCategory']/option[6]")
	public WebElement Category_drop;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSubCategory']/option[2]")
	public WebElement SubCategory_drop;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCollection']/option[4]")
	public WebElement Collection_drop;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Existing Collection SEO(s) ']")
	public WebElement Existed_SEO;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvCollection_ctl02_chkPublised']")
	public WebElement Collection_published;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement Collection_Edit;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Collection name already exists.'])[1]")
	public WebElement Already_Exists;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Collection updated successfully.'])[1]")
	public WebElement Collection_name_updated;
	
	@FindBy(how = How.XPATH,using = "(//*[@placeholder='Search'])[1]")
	public WebElement Search_placeholder;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_btnSearch'])[1]")
	public WebElement Collection_Searchbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtPage'])[1]")
	public WebElement Collection_PageText;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='uparrow'])[1]")
	public WebElement Collection_UPArrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='downarrow'])[1]")
	public WebElement Collection_DownArrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnNext'])[1]")
	public WebElement Collection_Next;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnPrevious'])[1]")
	public WebElement Collection_Previous;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnLast'])[1]")
	public WebElement Collection_Last;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnFirst'])[1]")
	public WebElement Collection_First;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Close'])[1]")
	public WebElement Seo_close; 
	
	//Currency
	
	@FindBy(how = How.XPATH,using = "//*[text()='Currency']")
	public WebElement Currency;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Currency']")
	public WebElement ADD_Currency;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkPublish']")
	public WebElement Currency_publish;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkDefault']")
	public WebElement Currency_default;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCurrencyName']")
	public WebElement Currency_Name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCurrencyCode']")
	public WebElement Currency_Code;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCurrencySymbol']")
	public WebElement Currency_Symbol;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ImageUploading$fuUploadingImage']")
	public WebElement Currency_Image_upload;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ImageUploading$txtAlternateText']")
	public WebElement Currency_Alternate_txt;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid alternate text.']")
	public WebElement Invalid_alternate_Text;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
	public WebElement Currency_Save_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement Currency_Save_and_Close_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
	public WebElement Currency_close_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rfvCurrencyName']")
	public WebElement Currency_Name_ErrorMSg1;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_revCurrencyName']")
	public WebElement Invalid_currency_name;
	
	@FindBy(how = How.XPATH,using ="//*[@id='ctl00_ContentPlaceHolder1_rfvCurrencyCode']")
	public WebElement Currency_code_Error1;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_revCurrencyCode']")
	public WebElement Invalid_Currency_code;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_RequiredFieldValidator1']")
	public WebElement CurrencySymbol_Error_msg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_revCurrencySymbol']")
	public WebElement Invalid_CurrencySymbol;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Currency name already exists.']")
	public WebElement Currency_Already_Exists;
	
	@FindBy(how = How.XPATH,using = "//*[@class='menuicon']")
	public WebElement Currency_toggleBtn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Upload the files with extension .jpg, .jpeg, .gif, .bmp, .png only.']")
	public WebElement Upload_Files_error;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anchelp-icon']")
	public WebElement Currency_help;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement Currency_Success_msg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_ImgMediumImage']")
	public WebElement Flag_image;
	
	@FindBy(how = How.XPATH,using = "//*[@value='Delete']")
	public WebElement Currency_Delete;
	
	@FindBy(how = How.XPATH,using = "//*[text()='View ']")
	public WebElement Currency_view;
	
	@FindBy(how = How.XPATH,using = "//*[@class='gridveiw-block']")
	public WebElement Currency_View_page;
	
	@FindBy(how = How.XPATH,using = "//*[@class='right_content_left1']")
	public WebElement Currency_View_page1;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Currency_search_txt;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid search word.']")
	public WebElement Invalid_search_word;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Currency_search_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No currencies available.']")
	public WebElement NO_currencies;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Edit']")
	public WebElement Currency_edit;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Delete']")
	public WebElement Currency_delete;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")
	public WebElement Currency_deleted;
	
	//Filter Group
	@FindBy(how = How.XPATH,using = "//*[text()='Filter Group']")
	public WebElement Filter_group;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Filter Group']")
	public WebElement Add_Filter_Group_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Filter_Search_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$btnSearch']")
	public WebElement Filter_Search_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStates_ctl02_lnkbtnEdit']")
	public WebElement Filter_Edit;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStates_ctl02_lnkBtnDelete']")
	public WebElement Filter_Delete;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStates_ctl01_lblRecord1']")
	public WebElement No_Filters_Available;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")
	public WebElement Filter_inserted_Successfully;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")
	public WebElement Filter_Updated_successfully;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStates_ctl02_lnkBtnDelete']")
	public WebElement Filter_Deleted_Successfully;
	
	//@FindBy(how = How.XPATH,using = "")
	
	
	//Non-Serviceability Pincode
	
	@FindBy(how = How.XPATH,using = "//*[text()='Non Serviceability Pincodes']")
	public WebElement Non_Serviceability_pincode;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearchword']")
	public WebElement NSP_Search_Textbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement NSP_Search_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClearAll']")
	public WebElement NSP_ClearAll_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement NSP_Extract_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='right_content_left1']")
	public WebElement NSP_Existing_Records;
	
	@FindBy(how = How.XPATH,using = "//*[@class='gridveiw-block minheight-none']")
	public WebElement NSP_Records;
	
	@FindBy(how = How.XPATH,using = "//*[@class='menuicon']")
	public WebElement Toggle_BTN;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
	public WebElement Help_BTN;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPage']")
	public WebElement NSP_textbox;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Up'])[1]")
	public WebElement Up_button;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Up'])[2]")
	public WebElement Up_button1;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Down'])[1]")
	public WebElement Down_button;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Down'])[2]")
	public WebElement Down_button1;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnNext'])")
	public WebElement NSP_Next_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnPrevious'])")
	public WebElement NSP_Previous_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnLast'])")
	public WebElement NSP_Last;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnFirst'])")
	public WebElement NSP_First;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtPageSize'])")
	public WebElement Page_Size;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Non Serviceability Pincodes available.']")
	public WebElement NO_Records;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement NO_Data;
	
	//Sms Templete added Maheedhar
	
	@FindBy(how = How.XPATH,using = "//*[text()='Site Activity']")
	public WebElement SiteActivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='SMS Template']")
	public WebElement SMSTemplete;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add SMSTemplate']")
	public WebElement ADD_SMSTemplete;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement SMS_Search_Text;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$btnSearch']")
	public WebElement SMS_Search_Btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvSMSTemplates_ctl02_lnkbtnEdit'])")
	public WebElement SMS_Edit;
	
	@FindBy(how = How.XPATH,using = "//*[@class='menuicon']")
	public WebElement SMS_toggle;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='gridveiw-block'])[1]")
	public WebElement SMS_Records;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvSMSTemplates']")
	public WebElement SMS_Existing_Records;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
	public WebElement SMS_Template_Help;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPublished']")
	public WebElement SMS_Publish;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSMSTemplateName']")
	public WebElement SMS_Template_name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCC']")
	public WebElement SMS_Templete_CC;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtBCC']")
	public WebElement SMS_Template_BCC;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSubject']")
	public WebElement SMS_Subject;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter Subject']")
	public WebElement SMS_Subject_Error;
	
	@FindBy(how = How.XPATH,using = "//*[@style='background: rgb(255, 255, 255); margin: 0px; padding: 0px; color: black; text-align: left;']")
	public WebElement SMS_Content;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_RequiredFieldValidator1']")
	public WebElement SMS_Content_Error_Message;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSave']")
	public WebElement SMS_Save;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement SMS_Save_Close;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Close']")
	public WebElement SMS_close;
	
	@FindBy(how = How.XPATH,using = "//*[text()='ENter Valid Email ID']")
	public WebElement SMS_Email_Error_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement SMS_Template_Inserted;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")
	public WebElement SmS_updated_successfully;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvSMSTemplates_ctl01_lblMessage']")
	public WebElement NoSMS_Template_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[@title='HTML']")
	public WebElement HTML;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Normal']")
	public WebElement Normal;
	
	//Enquiry Contacts by Maheedhar

	//Search Field
	@FindBy(how = How.XPATH,using = "//*[text()='Enquiry Contacts']")
	public WebElement Enquiry_Contact;
	
	@FindBy(how = How.XPATH,using = "//*[@placeholder='Search']")
	public WebElement Search_Placeholder;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement ECSearch_txt;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Enquiry Contacts available.']")
	public WebElement Search_error_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='search_btn'])[1]")
	public WebElement EC_Search_btn;
	
	//List of Contacts
	@FindBy(how = How.XPATH,using = "(//*[@class='gridveiw-block'])[1]")
	public WebElement Enquiry_member;
	
	@FindBy(how = How.XPATH,using = "//*[@class='right_content_left1']")
	public WebElement List_of_contacts;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='search_btn'])[2]")
	public WebElement Extract_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Enquiry Contacts available for Extract.']")
	public WebElement Extract_error_msg;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPage']")
	public WebElement Page_text_box;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='uparrow'])[1]")
	public WebElement Up_Arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='downarrow'])[1]")
	public WebElement Down_arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Previous '])[1]")
	public WebElement Previous_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Next ']")
	public WebElement Next_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@title='last']")
	public WebElement Right_shift;
	
	@FindBy(how = How.XPATH,using = "//*[@title='First']")
	public WebElement Left_shift;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtPageSize']")
	public WebElement item_page_Text_box;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='uparrow'])[2]")
	public WebElement Item_page_Up_arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='downarrow'])[2]")
	public WebElement Item_Page_Down_arrrow;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Go']")
	public WebElement Go_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Edit']")
	public WebElement View_icon;
	
//	@FindBy(how = How.XPATH,using = "Dummy Xpath")
//	public WebElement View_Icon_text;
	
	@FindBy(how = How.XPATH,using = "//*[text()='View Enquiry Contact Details']")
	public WebElement Enquiry_Contact_Title;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Cancel']")
	public WebElement Cancel_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Delete'])[1]")
	public WebElement ECDelete_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anchelp-icon']")
	public WebElement EC_help_btn;
	
	//Gift card Api Log
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Gift Card API Log'])[2]")
	public WebElement GC_ApI_Log;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement GC_Search;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlGroupType']")
	public WebElement GC_Group_Type;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlPartner']")
	public WebElement GC_Payment_Partner;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlGCProcess']")
	public WebElement GC_Process;
	
	@FindBy(how = How.XPATH,using = "ctl00$ContentPlaceHolder1$txtStartDate")
	public WebElement GC_StartDate;
	
	@FindBy(how = How.XPATH,using = "ctl00_ContentPlaceHolder1_btnSearch")
	public WebElement GC_Search_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='right_content_left1']")
	public WebElement API_Records;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlGroupType']/option[2]")
	public WebElement GiftCard;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlGroupType']/option[3]")
	public WebElement GiftCoupon;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlPartner']/option[2]")
	public WebElement Payment_partner1;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlGCProcess']/option[2]")
	public WebElement Process1;
	
	//@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlGCProcess']/option[3]")
	
	//Mega Menu started by maheedhar
	
	@FindBy(how = How.XPATH,using = "//*[text()='Mega Menu']")
	public WebElement Mega_menu;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Mega Menu ']")
	public WebElement AddMega_menu;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement MM_Search_Textbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement MM_Search_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement MM_Edit_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Delete'])[1]")
	public WebElement MM_Delete_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='right_content_left1'])")
	public WebElement MM_AllRecords;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='gridveiw-block'])[1]")
	public WebElement MM_Record;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_chkIsPublish'])")
	public WebElement MM_Publish;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtMenuName'])")
	public WebElement MenuName;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtMenuURL'])")
	public WebElement MenuURL;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Preview'])")
	public WebElement Menu_Preview1;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Preview '])")
	public WebElement Menu_Preview2;
	
	@FindBy(how = How.XPATH,using = "//*[@style='background: rgb(255, 255, 255); margin: 0px; padding: 0px; color: black; text-align: left;']")
	public WebElement Desktop_Menu;
	
	@FindBy(how = How.XPATH,using = "//*[@id='CE_ctl00_ContentPlaceHolder1_ceMobileContent_ID_Frame']")
	public WebElement Mobile_Menu;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rfvMobileContent']")
	public WebElement Mobile_Menu_Error;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnMenuVesrion']")
	public WebElement Menu_version;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSave']")
	public WebElement MM_Save;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement MM_saveClose;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_divClose']")
	public WebElement MM_close;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Help'])[3]")
	public WebElement MM_help;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_valSearch'])")
	public WebElement MM_Invalid_Search_Word;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lblNoRecords'])")
	public WebElement MM_No_Records;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement MM_Inserted_Successfully;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Enter Mega Menu name.']")
	public WebElement MenuName_Error;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMenuNameExists']")
	public WebElement MenuName_Error1;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='HTML'])[1]")
	public WebElement MM_HTML1;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='HTML'])[2]")
	public WebElement MM_HTML2;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Normal'])[2]")
	public WebElement MM_normal;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='popup-close '])[2]")
	public WebElement MM_PreviewClose;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Desktop Menu Preview'])[1]")
	public WebElement Desktop_preview;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Mobile Menu Preview'])[1]")
	public WebElement Mobile_preview;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='popup-close '])[1]")
	public WebElement Desktop_close;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Rollback'])[1]")
	public WebElement Version_Rollback;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Delete'])[1]")
	public WebElement Version_Delete;
	
	@FindBy(how = How.TAG_NAME,using = "iframe")
	public WebElement Total_frames;
	
	//Sort Collection- Updated by Maheedhar
	@FindBy(how = How.XPATH,using = "//*[text()='Sort Collection']")
	public WebElement Sort_Collection;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCatelogue']")
	public WebElement Catalogue;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCatelogue']/option[2]")
	public WebElement Catalogue1;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCatelogue']/option[3]")
	public WebElement Catalogue2;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblError']")
	public WebElement NO_collections;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnClose']")
	public WebElement SC_Close;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
	public WebElement SC_Help;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Catalogue*']")
	public WebElement Catalogue_mandatory;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Revalsys']")
	public WebElement Catalogue_value_1;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Dresses']")
	public WebElement Catalogue_value_2;
	
	@FindBy(how = How.XPATH,using = "//*[@class='right_content_left1']")
	public WebElement CollectionRecords;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Collections sorted successfully.']")
	public WebElement Sort_successfully;
	
	//Sort Facets- added by Maheedhar
	@FindBy(how = How.XPATH,using = "//*[text()='Sort Facets']")
	public WebElement Sort_Facets;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCategory']")
	public WebElement Parent_Catageory;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCategory']/option[4]")
	public WebElement Parent_Catageory1;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSubCategory']")
	public WebElement Sub_catageory;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSubCategory']/option[2]")
	public WebElement Sub_catageory1;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlChildCategory']")
	public WebElement Child_catageory;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlChildCategory']/option[2]")
	public WebElement Child_catageory1;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-node dynatree-exp-c dynatree-ico-c'])[1]")
	public WebElement Facets1;
	
	@FindBy(how = How.XPATH,using = "(//ul/li)[6]")
	public WebElement Facet2;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-node dynatree-exp-c dynatree-ico-c'])[2]")
	public WebElement Facets2;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dynatree-node dynatree-lastsib dynatree-exp-cl dynatree-ico-c'])[1]")
	public WebElement Facets3;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anchelp-icon']")
	public WebElement SortFacets_help;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Close']")
	public WebElement SortFacets_close;
	
	//Site Configuration Option-Updated by Maheedhar
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Administration'])[1]")
	public WebElement Administraton;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Configuration Option'])[1]")
	public WebElement Site_configuration_option;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Add Site Configuration Option'])")
	public WebElement ADD_Site_Configuration;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Site_Search;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$btnSearch']")
	public WebElement Site_Search_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSiteConfigName']")
	public WebElement Site_Config_name;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
	public WebElement Site_Save;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement Site_Save_and_Close;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
	public WebElement Site_Close;
	
//	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lnkbtnSave")
//	public WebElement Save;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSiteConfigName']/option[2]")
	public WebElement Site_Mail_Details;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSiteConfigName']/option[3]")
	public WebElement Site_SEO_Management;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSiteConfigName']/option[4]")
	public WebElement Site_Site_management;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlSiteConfigName']/option[5]")
	public WebElement Site_Regular_Expression;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select SiteConfig Name.']")
	public WebElement SiteConfig_Name_Error;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSiteConfigOption']")
	public WebElement Site_siteConfig_option;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter SiteConfig Option.']")
	public WebElement SiteConfigOption_Error_Message;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid siteconfig option.']")
	public WebElement SiteConfigOption_Error_Message1;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select Control Type.']")
	public WebElement ControlType_error;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlControlType']")
	public WebElement Control_type;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlControlType']/option[2]")
	public WebElement ControlType_Textbox;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtMaxLength'])")
	public WebElement MAX_Length;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlControlType']/option[3]")
	public WebElement Control_CheckBox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlControlType']/option[4]")
	public WebElement Control_RadioButton;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlControlType']/option[5]")
	public WebElement Control_Textbox_multiline;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlControlType']/option[6]")
	public WebElement Control_Textbox_Password;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlControlType']/option[7]")
	public WebElement Control_DropdownList;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$chkIsRequired']")
	public WebElement IsRequired;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtReqErrorMessage']")
	public WebElement Required_Field_error_message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Invalid Error Message.'])[1]")
	public WebElement Required_Field_Error;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtRegularExpression'])[1]")
	public WebElement Regular_Expressions;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtReErrorMessage'])[1]")
	public WebElement Regular_Expression_Error_msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Invalid Error Message.'])[2]")
	public WebElement Regular_Expression_Error;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement Site_Success_message;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repSiteConfigOptions_ctl07_lblSiteConfigOption']")
	public WebElement Added_Field;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement Site_Edit;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Delete'])[1]")
	public WebElement Site_Delete;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
	public WebElement SiteSave1;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement SiteSaveandClose;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkClose']")
	public WebElement SiteClose;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please Enter the Email'])[2]")
	public WebElement Email_errormsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Enter valid Email']")
	public WebElement Email_errormsg2;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repSiteConfig_ctl01_lbnSiteConfigName']")
	public WebElement SEO_management;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repSiteConfig_ctl02_lbnSiteConfigName']")
	public WebElement Site_management;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_repSiteConfig_ctl03_lbnSiteConfigName']")
	public WebElement Regular_Expression;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Account']")
	public WebElement Account_Checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Check The Account Checkbox']")
	public WebElement Site_ErrorMsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Gender']")
	public WebElement Radio_button;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Select the Radio Button']")
	public WebElement Gender_errorMsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Description']")
	public WebElement Description;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Enter the Description']")
	public WebElement Description_errormsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Enter the Valid Descripton']")
	public WebElement Description_errormsg1;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Password']")
	public WebElement Password;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Enter the Password']")
	public WebElement Password_errormsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Languages']")
	public WebElement Languages;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvSiteConfigOption_ctl01_lblRecordsAvailable']")
	public WebElement NO_configuration_Option;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblError']")
	public WebElement Site_already_exists;
	
	
	//Complete the Look -updated by Maheedhar
	@FindBy(how = How.XPATH,using = "//*[text()='Complete The Look']")
	public WebElement Complete_the_look;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Add Complete The Look']")
	public WebElement Add_complete_theLook;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement Complete_Search_text;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Complete_search_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement Complete_Extract_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvShopTheLook_ctl02_lnkbtnEdit']")
	public WebElement Complete_Edit_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvShopTheLook_ctl02_lnkBtnDelete']")
	public WebElement Complete_Delete_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkShopTheLookPublish']")
	public WebElement Complete_publish;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtShopTheLookTitle']")
	public WebElement Complete_title_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rfvShopTheLookTitle']")
	public WebElement Complete_title_error;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_revDealTitle']")
	public WebElement Complete_title_error_2;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearchProduct']")
	public WebElement Complete_searchProduct;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rfvSearchProduct']")
	public WebElement Complete_SearchProductError;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_revSearchProduct']")
	public WebElement Complete_SearchProductError1;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$btnSearchProducts']")
	public WebElement Complete_Searchbtn1;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$btnSaveProductsTop']")
	public WebElement Complete_Add_Products;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvProducts_ctl02_ChkAddProducts']")
	public WebElement Product_Checkbox1;
	//*[@id='ctl00_ContentPlaceHolder1_gvProducts_ctl02_ChkAddProducts']
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvShopTheLookProducts_ctl02_lbtnDelete']")
	public WebElement Product_delete;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblAddProduct']")
	public WebElement ProductErrorMesaage1;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblDeleteMessage']")
	public WebElement Delete_message;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement Success_message;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSave']")
	public WebElement CompleteSave;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement CompleteSaveandClose;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Close'])[1]")
	public WebElement Complete_close;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='No product(s) available.'])[1]")
	public WebElement No_productsAvailable;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnImages']")
	public WebElement Images_tab;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_MenuImageUpload_ddlImageContainerType']")
	public WebElement Container_Type;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblNoRecords']")
	public WebElement No_Records;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anchelp-icon']")
	public WebElement Complete_Help_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Modules'])[1]")
	public WebElement Modules;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public Sort_Collection_elements(WebDriver driver){
		this.driver = driver;

	}

}
