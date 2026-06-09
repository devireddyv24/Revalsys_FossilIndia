package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Currency_Converter_Elements {
	public WebElement Logout;

	@FindBy(how = How.XPATH, using = "//*[@id='txtUserName']")
	public WebElement Email;

	@FindBy(how = How.XPATH, using = "//*[@id='txtPassword']")
	public WebElement Password;

	@FindBy(how = How.XPATH, using = "//*[@id='lnkbtnLogin']")
	public WebElement login;
	
	@FindBy(how = How.XPATH, using = "//*[@class='header-menuicon-modules']")
	public WebElement modules;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Currency Converter']")
	public WebElement currencyconverter;
	@FindBy(how = How.XPATH, using = "//*[@class='headding_text']")
	public WebElement viewcurrencyconverter;
	
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement searchtextbox ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement searchbutton ;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Help'])[3]")
	public WebElement help ;
	
	@FindBy(how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$txtCurrencyMultiplier']")
	public WebElement CurrencyMultipler ;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")
	public WebElement pagenation ;
	@FindBy(how = How.XPATH, using = "//*[text()='View Currency Converter']")
	public WebElement helpcontents ;
	//currency module
	@FindBy(how = How.XPATH, using = "//*[@class='dot menudotlightblue']")
	public WebElement dot ;
	@FindBy(how = How.XPATH, using = "(//*[text()='Currency'])[1]")
	public WebElement currencys ;
	@FindBy(how = How.XPATH, using = "//*[@class='leftmenu_link']")
	public WebElement addcurrencys ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_chkPublish']")
	public WebElement publish ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtCurrencyName']")
	public WebElement currencynaame ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtCurrencyCode']")
	public WebElement currencycode ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtCurrencySymbol']")
	public WebElement currencysymbool ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_fuUploadingImage']")
	public WebElement fileupload ;
	
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_txtAlternateText']")
	public WebElement AlternateText ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
	public WebElement save ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvCurrency_ctl02_lnkbtnEdit']")
	public WebElement Editc ;
	@FindBy(how = How.XPATH, using = "(//*[text()='Delete'])[1]")
	public WebElement deletec ;
	
			@FindBy(how = How.XPATH, using = "(//*[text()='Edit'])[1]")
			public WebElement firstedit ;
			
			@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
			public WebElement SaveandClose ;	
			
	//currency module
	
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Currency Name  :'])[1]")
	public WebElement currencyname ;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Created:'])[1]")
	public WebElement Created ;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Updated:'])[1]")
	public WebElement Updated ;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Edit'])[1]")
	public WebElement Edit ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblMode']")
	public WebElement Addcurrencyconverterpage ;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Currency Name : ']")
	public WebElement addpagecurrencyname ;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Last Effective Time :    ']")
	public WebElement LastEffectiveTime ;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblCurrencyName']")
	public WebElement addpagecurrencynamevalue ;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_txtForexSellRate']")
	public WebElement ForexSellRate ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_btnSubmit']")
	public WebElement Submit ;
	
	

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlDay']")
	public WebElement day ;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlMonth']")
	public WebElement Month ;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlYear']")
	public WebElement year ;

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlHours']")
	public WebElement hours ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlMins']")
	public WebElement min;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_ddlMeridian']")
	public WebElement ampm ;


	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_divSave']")
	public WebElement savead ;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement saveclosead ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_divClose']")
	public WebElement closead ;
	@FindBy(how = How.XPATH, using = "(//*[text()='Help'])[3]")
	public WebElement helpad ;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Start Date* ']")
	public WebElement startdatem ;
	@FindBy(how = How.XPATH, using = "//*[text()='   ForexSell Rate *']")
	public WebElement forexsellm ;
	
	
	
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblEffectiveDate']")
	public WebElement lastEffectiveDate ;
	@FindBy(how = How.XPATH, using = "//*[text()='No Currency available.']")
	public WebElement NoCurrencyavailable ;
	@FindBy(how = How.XPATH, using = "//*[text()='Invalid search word.']")
	public WebElement Invalidsearchword ;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Enter forexsell rate.']")
	public WebElement enterforex ;
	@FindBy(how = How.XPATH, using = "//*[text()='Invalid data.']")
	public WebElement Invaliddata ;


	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblError']")
	public WebElement futerrorstartdate ;
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_lblMessage']")
	public WebElement successmsg ;

	@FindBy(how = How.XPATH, using = "//*[text()='Invalid effective date and time.']")
	public WebElement Invalideffectivedateandtime ;
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvViewCurrencyConverter_ctl02_lnkbtnTitle']")
	public WebElement currencynameadded ;
	

	

	@FindBy(how = How.XPATH, using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement currencynamesearch ;
	
	
	
	

	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement currencynamesearchbutton ;
	
	
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvCurrency_ctl02_lnkbtnEdit']")
	public WebElement currencynamesearchedit;
	
	
	
	@FindBy(how = How.XPATH, using = "//*[@id='ctl00_ContentPlaceHolder1_gvCurrency_ctl02_lnkBtnDelete']")
	public WebElement currencynamesearchdelete;


	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtCurrencyMultiplier']")
	public WebElement Currency_Multiplier;
	
	
	
	
	
	
	
	
	
	
	
}
