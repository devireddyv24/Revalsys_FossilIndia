package com.klm.elements;

import org.openqa.selenium.By;

public  class CouponElements {

	public By ListPagePane;
	public String Product_Url = "Hybrid-Smartwatch-HR-Latitude-Smoke-Stainless-Steel-RJK7022"; // add product of 999 of collection 1
	public String Product_Collection = "Fossil"; // Above Product Code
	public String Product_Code1 = "RJK7022"; // Above Product Collection
	public String Product_Category = "traditional watches"; // Above Product Category
	public String Product_Category_Parent = "Smart Watches"; // Above Product Category parent
	public String Product_Category_Root = "Men"; // Above Product Category root
	public String Other_Category_Product = "hybrid-smartwatch-cameron-rose-gold-tone-stainless-steel-ftw5054"; // add product greater then 2000 of collection 2
	public String Other_Product_Collection = ""; // Above Product Collection
	public String Other_Product_Code1 = "ftw5054"; // Above Product Code
	public String Product_Category2 = "Hybrid Watches"; // Above Product Category 
	public String Product_Category2_Parent = "Smart Watches"; // Above Product Category parent
	public String Product_Category2_Root = "Women"; // Above Product Category root
	public String Third_Category_Product = "Gen 5 Smartwatch The Carlyle HR Black Silicone - WSI4614"; // add product greater then 999 of collection 3
	public String Third_Product_Collection = ""; // Above Product Collection
	public String Third_Product_Code = "ftw6036"; // Above Product Code
	public String Product_Category3 = "Touchscreen Smartwatches"; // Above Product Category
	public String Product_Category3_Parent = "Smart Watches"; // Above Product Category parent
	public String Product_Category3_Root = "Women"; // Above Product Category root
	
	
	
	
	
		public By Username = By.xpath("//*[@name='txtUserName']");
		public By Password = By.xpath("//*[@name='txtPassword']");
		public By Modules = By.xpath("(//*[text()='Modules'])[1]");
		public By  CouponModule = By.xpath("(//*[text()='Coupon'])[1]");
		public By category = By.xpath("//*[text()='Category']");
		public By getcategoryname = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvCategory_ctl02_lnkbtnTitle']");
		public By menuicon = By.xpath("//*[@id='ctl00_hAncLogo']");
		public By addcoupon = By.xpath("(//*[text()='Add Coupon '])[1]");
		public By searchfield = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']");
		public By searchbutton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']");
		public By helpview = By.xpath("//*[@id='anchelp-icon']");
		public By menubuttonview = By.xpath("//*[@class='menuicon']");
		public By result1 = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvOffer_ctl02_lbtnOfferName']");
		public By startdategrid = By.xpath("(//*[@class='spndates'])[1]");
		public By enddategrid = By.xpath("(//*[@class='spndates'])[2]");
		public By createddate = By.xpath("(//*[@class='spncreatedby'])[3]");
		public By updateddate = By.xpath("(//*[@class='spndates'])[4]");
		public By publishview = By.xpath("((//*[@id='ctl00_ContentPlaceHolder1_gvOffer_ctl02_chkPublised']))[1]");
		public By unpublishview = By.xpath("((//*[@id='ctl00_ContentPlaceHolder1_gvOffer_ctl02_chkPublised']))[1]");
		public By offercreatedby = By.xpath("((//*[@class='spncreatedby']))[1]");
		public By edit = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_gvCoupon_ctl02_lnkbtnEdit'])[1]");
		public By filterstab = By.xpath("((//*[@id='ctl00_ContentPlaceHolder1_lbtnFilters']))[1]");
		public By publish = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_trPublish'])[1]/div");
		public By publishCheckbox = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_trPublish'])[1]/div/input");
		public By ApplicableOnCod = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_trCoupon'])[1]/div");
		public By ApplicableOnCodCheckbox = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_trCoupon'])[1]/div/input");
		public By ApplicableOnFirstTransaction = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_Div1'])[1]/div");
		public By ApplicableOnFirstTransactionCheckbox = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_Div1'])[1]/div/input");
		public By Website = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_chkWebSiteType_0'])[1]");
		public By App = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_chkWebSiteType_1'])[1]");
		public By Unique = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_rbtnSingleUse'])[1]");
		public By NonUnique = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_rbtnMultiUse'])[1]");
		public By CodePrefix = By.name("ctl00$ContentPlaceHolder1$txtCodePrefix");
		public By NumberofCoupons = By.name("ctl00$ContentPlaceHolder1$txtTotalCount");
		public By AssociateCoupon = By.xpath("//*[text()='Associate Coupon']");
		public By ViewAssociatedCoupon = By.xpath("//*[text()='View Associated Coupon']");
		public By ApplyOnCart = By.xpath("//*[@name='ctl00$ContentPlaceHolder1$ddlApplyOn']");
		public By ApplyOnCart_MinCartAmount = By.name("ctl00$ContentPlaceHolder1$txtMinCartAmount");
		public By ApplyOnCart_MinCartQuantity = By.name("ctl00$ContentPlaceHolder1$txtMinQuantity");
		public By ApplyOnIndividual = By.xpath("//*[@name='ctl00$ContentPlaceHolder1$ddlApplyOnIndividual']");
		
		public By couponoffer = By.xpath("((//*[@id='ctl00_ContentPlaceHolder1_chkCouponOffer']))[1]");
		public By offername = By.xpath("((//*[@id='ctl00_ContentPlaceHolder1_txtOfferName']))[1]");
		
		public By imageupload = By.xpath("((//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_fuUploadingImage']))[1]");
		public By alternatetext = By.xpath("((//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_txtAlternateText']))[1]");
		
		public By offercategory = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlOfferCategory']");
		public By offerlevel = By.xpath("//*[@name='ctl00$ContentPlaceHolder1$ddlOfferLevel']");
		public By offertype = By.xpath("//*[@name='ctl00$ContentPlaceHolder1$ddlXOfferType']");
		public By mincartamt = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtAmountStart']");
		public By offertype1 = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlYOfferType1']");
		public By descriptiondetails = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtOfferDescription']");
		public By submit = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSubmit']");
		public By clear = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnClearDetails']");
		public By help = By.xpath("//*[@id='anchelp-icon']");
		public By menuadd = By.xpath("//*[@class='menuicon']");
		public By saveclose = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']");
		public By save = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave'])[1]");
		public By close = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divClose']");
		public By checkboxadd = By.xpath("//*[@class='col-xs-6 formItem minheight-none']/div/label[contains(text(),'Coupon Offer')]");
		public By checkbox2 = By.xpath("(//*[@type='checkbox'])[2]");
		
		public By CouponTitle = By.name("ctl00$ContentPlaceHolder1$txtEPCode");
		public By CouponTitleLabel = By.xpath("//*[@name='ctl00$ContentPlaceHolder1$txtEPCode']/preceding-sibling::label");
		public By CouponName = By.name("ctl00$ContentPlaceHolder1$txtCouponName");
		public By CouponNameLabel = By.xpath("//*[@name='ctl00$ContentPlaceHolder1$txtCouponName']/preceding-sibling::label");
		public By CouponUsePerUser = By.name("ctl00$ContentPlaceHolder1$txtCouponUsePerUser");
		public By TotalCartRadiobutton = By.xpath("//*[text()='Total Cart']/preceding-sibling::input");
		public By IndividualItemRadiobutton = By.xpath("//*[text()='Individual Item']/preceding-sibling::input");
		public By BothRadiobutton = By.xpath("//*[text()='Both']/preceding-sibling::input");
		public By FreebieRadiobutton = By.xpath("//*[text()='Freebie']/preceding-sibling::input");
		public By Freebiedropdown = By.name("ctl00$ContentPlaceHolder1$ddlFreebie");
		public By CouponDiscount = By.name("ctl00$ContentPlaceHolder1$txtEasyPoint");
		public By CouponDiscountError = By.xpath("//*[text()='Enter coupon discount.']");
		
		public By RupeesRadiobutton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_rbtnDiscountInRupees']");
		public By PercentageRadiobutton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_rbtnDiscountInPercentage']");
		public By DiscountMaxAmount = By.name("ctl00$ContentPlaceHolder1$txtDiscountMaxAmount");
		public By MinCartLessThenCouponDiscountError = By.xpath("//*[text()='Min cart amount  must be greater than Coupon discount.']");
		public By Percentage0to100Error = By.xpath("//*[text()='Enter Percentage range between 0-100.']");
		public By PageHeading = By.xpath("(//*[@class='headding_text'])[1]");
		
		
		
		
		
		
		public By DiscountCouponRadiobutton = By.xpath("//*[text()='Discount Coupon']/preceding-sibling::input");
		public By startdate = By.xpath("(//*[@name='ctl00$ContentPlaceHolder1$txtStartDate'])[1]");
		public By startdateLabel = By.xpath("(//*[@name='ctl00$ContentPlaceHolder1$txtStartDate'])[1]/preceding-sibling::label");
		public By enddate = By.xpath("(//*[@name='ctl00$ContentPlaceHolder1$txtEndDate'])[1]");
		public By enddateLabel = By.xpath("(//*[@name='ctl00$ContentPlaceHolder1$txtEndDate'])[1]/preceding-sibling::label");
		public By Hour = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlStartHours']");
		public By Min = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlStartMinutes']");
		public By Meridian = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlStartMeridian']");
		public By Hourend = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlEndHours']");
		public By Minend = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlEndMinutes']");
		public By Meridianend = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlEndMeridian']");
		public By Coupondescription = By.name("ctl00$ContentPlaceHolder1$txtEasyCodeDescription");
		public By ApplyOnCondition = By.xpath("//*[text()='Apply Condition On*']");
		public By CouponDiscountType = By.xpath("//*[text()='Coupon Discount Type*']");
		public By WebsiteTypeLabel = By.xpath("//*[text()='Website Type*']");
		public By SelectWebsiteError = By.xpath("//*[text()='Select at least one website type.']");
		public By EnterCouponTitleError = By.xpath("//*[text()='Enter coupon title.']");
		public By EnterCouponNameError = By.xpath("//*[text()='Enter coupon name.']");
		public By SelectApplyConditionOnError = By.xpath("//*[text()='Select at least one apply condition on.']");
		public By SelectCouponDiscountTypeError = By.xpath("//*[text()='Select at least one coupon discount type.']");
		public By SelectStartDateError = By.xpath("//*[text()='Select start date.']");
		public By SelectStartTimeError = By.xpath("//*[text()='Select start time.']");
		public By SelectEndDateError = By.xpath("//*[text()='Select end date.']");
		public By SelectEndTimeError = By.xpath("//*[text()='Select end time.']");
		public By searchbuttonfilterscollection = By.name("ctl00$ContentPlaceHolder1$btnCollectionSearch");
		public By collectionerr = By.xpath("//*[text()='Enter collection name.']");
		public By searchcollection = By.name("ctl00$ContentPlaceHolder1$txtCollection");
		public By collectionerr1 = By.xpath("//*[text()='No collection(s) available.']");
		public By collectionerr2 = By.xpath("(//*[text()='Invalid search word.'])[1]");
		public By checkboxfilterscollection = By.id("ctl00_ContentPlaceHolder1_gvCollection_ctl02_chkCollections");
		public By addcollection = By.name("ctl00$ContentPlaceHolder1$btnAddCollectionTop");
		public By gridcatcollection = By.id("ctl00_ContentPlaceHolder1_gvSelectedCollections_ctl02_lblCollectionName");
		public By deletegridcollection = By.id("ctl00_ContentPlaceHolder1_gvSelectedCollections_ctl02_lbtnDelete");
		public By deletesuccessmsgcollection = By.xpath("//*[text()='Coupon collection deleted successfully.']");
		public By ProductModule = By.xpath("//*[text()='Product']");
		public By getproductname = By.id("ctl00_ContentPlaceHolder1_gvDeal_ctl02_lnkbtnTitle");
		public By searchbuttonfiltersproduct = By.name("ctl00$ContentPlaceHolder1$btnProductSearch");
		public By producterr = By.xpath("//*[text()='Enter product name.']");
		public By searchproduct = By.name("ctl00$ContentPlaceHolder1$txtProducts");
		public By producterr1 = By.xpath("//*[text()='No product(s) available.']");
		public By producterr2 = By.xpath("(//*[text()='Invalid search word.'])[3]");
		public By checkboxfiltersproduct = By.id("ctl00_ContentPlaceHolder1_gvProducts_ctl02_chkProducts");
		public By addproduct = By.name("ctl00$ContentPlaceHolder1$btnAddProductsTop");
		public By gridcatproduct = By.id("ctl00_ContentPlaceHolder1_gvSelectedProducts_ctl02_lblProductName");
		public By deletegridproduct = By.id("ctl00_ContentPlaceHolder1_gvSelectedProducts_ctl02_lbtnDelete");
		public By deletesuccessmsgproduct = By.xpath("//*[text()='Coupon product deleted successfully.']");
		public By ErrorMessage = By.xpath("(//*[@class='error-msg'])[1]");
		
		
		
		public By addpageelement2 = By.xpath("(//*[@type='text'])[1]");
		public By addpageelement3 = By.xpath("(//*[@class='input-label-title'])[2]");
		public By addpageelement4 = By.xpath("(//*[@type='text'])[2]");
		public By addpageelement5 = By.xpath("(//*[contains(text(),'Offer Category')])[1]");
		public By addpageelement6 = By.xpath("(//*[@class='input-label-title'])[3]");
		public By addpageelement7 = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_trImageUpload']/label");
		public By addpageelement8 = By.xpath("//*[@type='file']");
		public By addpageelement9 = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_trAlternateText']/label");
		public By addpageelement10 = By.xpath("(//*[@type='text'])[3]");
		public By addpageelement11 = By.xpath("(//*[@class='input-label-title'])[12]");
		public By addpageelement12 = By.xpath("(//*[@class='input-label-title'])[13]");
		public By addpageelement13 = By.xpath("(//*[@type='text'])[10]");
		public By addpageelement14 = By.xpath("//*[@class='col-xs-6 formItem']/label[contains(text(),'Offer Category*')]");
		public By addpageelement15 = By.xpath("//*[@class='col-xs-6 formItem']/label[contains(text(),'Offer Level*')]");
		public By addpageelement16 = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_trXOfferType']/label[contains(text(),'Apply On')]");
		public By addpageelement17 = By.xpath("(//*[@type='text'])[2]");
		public By startdateerror = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_cvStartDate'])");
		public By dateerror = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_cvEndDate']");
		public By InvalidStartTimeError = By.xpath("//*[text()='Invalid start time.']");
		public By StartTimeShouldbegreaterthenCurrentTimeError = By.xpath("//*[text()='Start time should be greater than current time.']");
		public By InvalidEndTimeError = By.xpath("//*[text()='Invalid end time.']");
		public By EndTimeshouldbegreaterthenCurrentTimeError = By.xpath("//*[text()='End time should be greater than start time.']");
		public By SuccessMessage = By.id("ctl00_ContentPlaceHolder1_lblMessage");
		
		
		public By offervalue = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtYValue1']");
		public By offerdes = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtOfferDescription']");
		public By offerpdp = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblPDPText']");
		public By offeramterror = By.xpath("//*[text()='Offer value should be greater then 0 and less then Min Cart amount.']");
		public By offeraddsuccess = By.xpath("//*[text()='Offer inserted successfully.']");
		public By searchcategory = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCategory']");
		public By searchbuttonfilters = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnCategorySearch']");
		public By categoryerr = By.xpath("//*[text()='Enter category name.']");
		public By categoryerr1 = By.xpath("//*[contains(text(),'No categorie(s) available.')]");
		public By categoryerr2 = By.xpath("(//*[text()='Invalid search word.'])[1]");
		public By checkboxfilters = By.id("ctl00_ContentPlaceHolder1_gvCategories_ctl02_chkCategories");
		public By addcategory = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnAddCategoryTop']");
		public By gridcat = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvSelectedCategories_ctl02_lblSelectedCategory']");
		public By gridcoll = By.id("ctl00_ContentPlaceHolder1_gvSelectedCollections_ctl02_lblCollectionName");
		public By gridprod = By.id("ctl00_ContentPlaceHolder1_gvSelectedProducts_ctl02_lblProductName");
		public By deletegridcate = By.xpath("(//*[@alt='Delete'])[1]");
		public By deletesuccessmsg = By.xpath("(//*[text()='Coupon category deleted successfully.'])");
		
		public By Coupon1_ViewAssociatedCoupon = By.id("ctl00_ContentPlaceHolder1_gvCouponResults_ctl02_lnkbtnTitle");
		public By Category_Min_Filters = By.name("ctl00$ContentPlaceHolder1$gvSelectedCategories$ctl02$txtAmount");
		public By Category_MinQty_Filters = By.name("ctl00$ContentPlaceHolder1$gvSelectedCategories$ctl02$txtCategoryQuantity");
		public By Category_Min_Filters2 = By.name("ctl00$ContentPlaceHolder1$gvSelectedCategories$ctl03$txtAmount");
		public By Category_MinQty_Filters2 = By.name("ctl00$ContentPlaceHolder1$gvSelectedCategories$ctl03$txtCategoryQuantity");
		public By Collection_Min_Filters = By.name("ctl00$ContentPlaceHolder1$gvSelectedCollections$ctl02$txtCollectionAmount");
		public By Collection_MinQty_Filters = By.name("ctl00$ContentPlaceHolder1$gvSelectedCollections$ctl02$txtCollectionQuantity");
		public By Collection_Min_Filters2 = By.name("ctl00$ContentPlaceHolder1$gvSelectedCollections$ctl03$txtCollectionAmount");
		public By Collection_MinQty_Filters2 = By.name("ctl00$ContentPlaceHolder1$gvSelectedCollections$ctl03$txtCollectionQuantity");
		public By Product_Min_Filters = By.name("ctl00$ContentPlaceHolder1$gvSelectedProducts$ctl02$txtProductAmount");
		public By Product_MinQty_Filters = By.name("ctl00$ContentPlaceHolder1$gvSelectedProducts$ctl02$txtProductsQuantity");
		public By Product_Min_Filters2 = By.name("ctl00$ContentPlaceHolder1$gvSelectedProducts$ctl03$txtProductAmount");
		public By Product_MinQty_Filters2 = By.name("ctl00$ContentPlaceHolder1$gvSelectedProducts$ctl03$txtProductsQuantity");
		
		
		
	}

