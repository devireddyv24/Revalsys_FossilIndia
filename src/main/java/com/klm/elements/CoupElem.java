package com.klm.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class CoupElem {
	
	@FindBy(how = How.XPATH,using="//*[@name='txtUserName']")
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using="//*[@name='txtPassword']")
	public WebElement Password;
	
	@FindBy(how = How.XPATH,using="(//*[text()='Add Coupon '])[1]")
	public WebElement addcoupon;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_trPublish'])[1]/div/input")
	public WebElement publishCheckbox;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_chkWebSiteType_0'])[1]")
	public WebElement Website;
	
	
	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$txtEPCode")
	public WebElement CouponTitle;
	
	@FindBy(how = How.ID,using="ctl00_ContentPlaceHolder1_gvCoupon_ctl02_lnkbtnEdit")
	public WebElement Editbtn;
	
	
	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$txtCodePrefix")
	public WebElement CodePrefix;
	
	
	@FindBy(how = How.XPATH,using="(//*[text()='Coupon'])[1]")
	public WebElement CouponModule;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ModuleManageInput']")    
	public WebElement SiteActivitysearchtextbox;
	

	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$txtTotalCount")
	public WebElement NumberofCoupons;
	
	@FindBy(how = How.XPATH,using="//*[text()='Both']/preceding-sibling::input")
	public WebElement BothRadiobutton;
	
	@FindBy(how = How.XPATH,using="//*[text()='Total Cart']/preceding-sibling::input")
	public WebElement TotalcartRadiobutton;
	
	@FindBy(how = How.XPATH,using="//*[@name='ctl00$ContentPlaceHolder1$ddlApplyOn']")
	public WebElement ApplyOnCart;
	
	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$txtMinCartAmount")
	public WebElement ApplyOnCart_MinCartAmount;
	
	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$txtMinQuantity")
	public WebElement ApplyOnCart_MinCartQuantity;
	
	
	@FindBy(how = How.XPATH,using="//*[@name='ctl00$ContentPlaceHolder1$ddlApplyOnIndividual']")
	public WebElement ApplyOnIndividual;
	
	@FindBy(how = How.XPATH,using="//*[text()='Discount Coupon']/preceding-sibling::input")
	public WebElement DiscountCouponRadiobutton;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_rbtnDiscountInPercentage']")
	public WebElement PercentageRadiobutton;
	
	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$txtEasyPoint")
	public WebElement CouponDiscount;
	
	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$txtDiscountMaxAmount")
	public WebElement DiscountMaxAmount;
	
	@FindBy(how = How.XPATH,using="(//*[@name='ctl00$ContentPlaceHolder1$txtStartDate'])[1]")
	public WebElement startdate;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_ddlStartHours']")
	public WebElement Hour;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_ddlStartMinutes']")
	public WebElement Min;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_ddlStartMeridian']")
	public WebElement Meridian;
	
	@FindBy(how = How.XPATH,using="(//*[@name='ctl00$ContentPlaceHolder1$txtEndDate'])[1]")
	public WebElement enddate;
	
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_ddlEndHours']")
	public WebElement Hourend;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_ddlEndMinutes']")
	public WebElement Minend;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_ddlEndMeridian']")
	public WebElement Meridianend;
	
	@FindBy(how = How.XPATH,using="(//*[@class='headding_text'])[1]")
	public WebElement PageHeading;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave'])[1]")
	public WebElement save;
	
	@FindBy(how = How.ID,using="ctl00_ContentPlaceHolder1_lblMessage")
	public WebElement SuccessMessage;
	
	@FindBy(how = How.XPATH,using="((//*[@id='ctl00_ContentPlaceHolder1_lbtnFilters']))[1]")
	public WebElement filterstab;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_txtCategory']")
	public WebElement searchcategory;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave'])[1]")
	public WebElement Product_Category;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_btnCategorySearch']")
	public WebElement searchbuttonfilters;
	
	@FindBy(how = How.ID,using="ctl00_ContentPlaceHolder1_gvCategories_ctl02_chkCategories")
	public WebElement checkboxfilters;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_btnAddCategoryTop']")
	public WebElement addcategory;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_gvSelectedCategories_ctl02_lblSelectedCategory']")
	public WebElement gridcat;
	
	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$gvSelectedCategories$ctl02$txtAmount")
	public WebElement Category_Min_Filters;
	
	@FindBy(how = How.XPATH,using="//*[text()='View Associated Coupon']")
	public WebElement ViewAssociatedCoupon;
	
	@FindBy(how = How.XPATH,using="//*[text()='Associate Coupon']")
	public WebElement AssociatedCouponTab;
	
	@FindBy(how = How.NAME,using="ctl00$ContentPlaceHolder1$gvSelectedCategories$ctl03$txtAmount")
	public WebElement Category_Min_Filters2;
	
	@FindBy(how = How.ID,using="ctl00_ContentPlaceHolder1_gvCouponResults_ctl02_lnkbtnTitle")
	public WebElement Coupon1_ViewAssociatedCoupon;
	
	@FindBy(how = How.ID,using="ctl00_ContentPlaceHolder1_gvCouponResults_ctl02_lblEasyCodeDetailStatus")
	public WebElement Coupon1_ViewAssociatedCouponStatus;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_rbtnSingleUse'])[1]")
	public WebElement Unique;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_rbtnMultiUse'])[1]")
	public WebElement NonUnique;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_txtCustomerName'])[1]")
	public WebElement Customername;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_txtMobile'])[1]")
	public WebElement Mobile;
	
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_txtEmail'])[1]")
	public WebElement Email;
	
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_btnSubmitSingleCoupon'])[1]")
	public WebElement Submitbtn;
	
	@FindBy(how = How.XPATH,using="(//*[text()='Coupon Associated successfully.'])[1]")
	public WebElement CouponAssociatedsuccessmsg;
	
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_txtCustomerCouponSearch'])[1]")
	public WebElement CouponnameSearch;
	
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_btnCustomerCouponSearch'])[1]")
	public WebElement Customersrchbtn;
	
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_btnGo'])[1]")
	public WebElement Extractbtn;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_fudProductUpload'])[1]")
	public WebElement CouponUpload;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_btnUpload'])[1]")
	public WebElement CouponUploadbtn;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_btnGo'])")
	public WebElement Gobtn;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_lbtnSampleProductUpload'])[1]")
	public WebElement Sampleuploadbtn;
	
	@FindBy(how = How.XPATH,using="(//*[text()='Please select a  file with extension .xls or .xlsx'])[1]")
	public WebElement BlankUploadErrormsg;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvProductGSTUpload_ctl02_lnkOriginalFile'])")    
	public  WebElement Originalfilebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvProductGSTUpload_ctl02_lnkDownloadSuccessDetail'])")    
	public  WebElement Successfilebnt;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvProductGSTUpload_ctl02_lnkDownloadError'])")    
	public  WebElement Errorfilebtn;
	
	@FindBy(how = How.XPATH,using="(//*[text()='Upload the files with extension .xls or .xlsx only.'])[1]")
	public WebElement InvalidUploadErrormsg;
	
	@FindBy(how = How.XPATH,using="(//*[text()='No associated coupons  available.'])[1]")
	public WebElement InvalidCouponmsg;
	
	@FindBy(how = How.XPATH,using="(//*[text()='No coupons available for association.'])[1]")
	public WebElement AlreadyAssociatedCouponmsg;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_gvCouponResults_ctl02_lnkbtnTitle'])[1]")
	public WebElement AssociatedCoupon;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_gvCouponResults_ctl02_lbtnRemove'])[1]")
	public WebElement DeleteAssociatedCoupon;
	
	@FindBy(how = How.XPATH,using="(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose'])[1]")
	public WebElement closebtn;
	
	
	

}
