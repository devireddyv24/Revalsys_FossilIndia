package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class CurrencyPaymentGatewayElements {
	@FindBy(how = How.XPATH, using = "//*[@id='txtUserName']")
	public WebElement Email;

	@FindBy(how = How.XPATH, using = "//*[@id='txtPassword']")
	public WebElement Password;

	@FindBy(how = How.XPATH, using = "//*[@id='lnkbtnLogin']")
	public WebElement login;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Currency Payment Gateway']")    
	public WebElement CurrencyPaymentGatewayModule;
	
	@FindBy(how = How.XPATH,using = "//*[@class='header-menuicon-modules']")    
	public WebElement currencypaymentgatewayModules;
	
	@FindBy(how = How.XPATH,using = "//*[@class='headding_text']")     
	public WebElement ViewCurrencyPaymentGateway;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anchelp-icon']")     
	public WebElement HelpTab;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblModulePageName']")     
	public WebElement Helpcontent;
	
	@FindBy(how = How.XPATH,using = "//*[@class='leftmenu_link']")     
	public WebElement addcurrencypaymentgatewaybutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='textfield_tfsearch']")     
	public WebElement searchtextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@class='search_btn']")     
	public WebElement searchbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")     
	public WebElement pagenation;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblTitle']")     
	public WebElement addcurrencypaymentgatewaypage;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCurrency']")     
	public WebElement currencydropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlStore']")     
	public WebElement paymentgatewaydropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkPublished']")     
	public WebElement Publishedcheckbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")     
	public WebElement savebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")     
	public WebElement saveandclosebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnCancel']")     
	public WebElement closebutton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Edit']")     
	public WebElement editbutton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Delete']")     
	public WebElement deletebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblTitle']")     
	public WebElement editpage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rfvCurrency']")     
	public WebElement SelectCurrencyErrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_valcblPaymentGateway']")     
	public WebElement SelectPaymentGatewayErrormessage;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Currency*']")     
	public WebElement mandatoryCurrency;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Payment Gateway*']")     
	public WebElement mandatoryPaymentGateway;
	
	@FindBy(how = How.XPATH,using = "//*[text()='-- Select Currency --']")     
	public WebElement defaultSelectCurrency;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select Payment Gateway.']")     
	public WebElement defaultSelectpaymentgateway;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_cblPaymentGateway_0']")     
	public WebElement paymentgatewaycheckbox1;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_cblPaymentGateway_1']")     
	public WebElement paymentgatewaycheckbox2;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_cblPaymentGateway_2']")     
	public WebElement paymentgatewaycheckbox3;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_cblPaymentGateway_4']")     
	public WebElement paymentgatewaycheckbox4;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_cblPaymentGateway_3']")     
	public WebElement paymentgatewaycheckbox5;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Close'])[2]")     
	public WebElement paymentgatewayclosebutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_imgDropDown']")     
	public WebElement paymentgatewaybutton;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='view-pro-details noviewimg'])[1]")     
	public WebElement searchresults;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvCurrencyPG_ctl02_lnkbtnTitle']")     
	public WebElement indiasearchresults;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvCurrencyPG_ctl01_lblRecord1']")     
	public WebElement NORecordserrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Currency Payment Gateway updated successfully']")     
	public WebElement updatesuccessmessage;
	
	@FindBy(how = How.XPATH,using = "//*[@class='grid_heading']")     
	public WebElement versioncreatedsection;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Currency Payment Gateway deleted successfully.']")     
	public WebElement deletesuccessmessage;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Currency:'])[1]")     
	public WebElement currencyheader;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Payment Gateway:'])[1]")     
	public WebElement PaymentGatewayheader;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Created By:'])[1]")     
	public WebElement CreatedByheader;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Date Created:'])[1]")     
	public WebElement DateCreatedheader;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Updated By:'])[1]")     
	public WebElement UpdatedByheader;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Date Updated:'])[1]")     
	public WebElement DateUpdatedheader;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Currency Payment Gateway inserted successfully']")     
	public WebElement currencyinsertedsuccessmessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Currency Payment Gateway Inserted successfully']")     
	public WebElement viewpagecurrencyinsertedsuccessmessage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblCurrency']")     
	public WebElement ErrormessageCurrencyalreadyexists;

	//Ui related
	
	@FindBy(how = How.XPATH,using = "//*[text()='Sign In']")     
	public WebElement signinbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@name='loginEmail']")     
	public WebElement logintextboxbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@name='password']")     
	public WebElement passwordtextboxbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='commonBtn']")     
	public WebElement loginbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='headerCart imgSprite']")     
	public WebElement viewcartbutton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Checkout']")     
	public WebElement checkoutbutton;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Address'])")     
	public WebElement selectaddress;
	
	@FindBy(how = How.XPATH,using = "//span[contains(text(),'Continue')]")     
	public WebElement continuebutton;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='radio-label'])[3]")     
	public WebElement paymentbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anc-addCart']")     
	public WebElement addcartbutton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='M']")     
	public WebElement sizem;
	
	@FindBy(how = How.XPATH,using = "//*[text()='L']")     
	public WebElement sizeL;
	
}
