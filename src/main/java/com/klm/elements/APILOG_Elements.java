package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class APILOG_Elements {

	@FindBy(how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")
	public WebElement siteactivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Go To Main Menu']")
	public WebElement MainMenu;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")    
	public WebElement SiteActivitysearchtextbox;
	
	@FindBy(how = How.XPATH,using = "//*[text()='API Log']")    
	public WebElement apimodule;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_sLblSearchMessage']")    
	public WebElement viewapipage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")    
	public WebElement searchwordtextbox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")    
	public WebElement searchbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClear']")    
	public WebElement clearallbutton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")    
	public WebElement helpbutton;
	
	@FindBy(how = How.XPATH,using = "//body[1]/form[1]/div[6]/div[1]/div[1]/div[1]/div[1]/span[2]/div[2]/strong[1]")    
	public WebElement helpcontent;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")    
	public WebElement fromdate;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEndDate']")    
	public WebElement todate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_img1']")    
	public WebElement fromcalendericon;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_img3']")    
	public WebElement tocalendericon;
	
	@FindBy(how = How.XPATH,using = "//*[text()='From Date *']")    
	public WebElement mandatoryfromdate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='To Date *']")    
	public WebElement mandatorytodate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select Start date.']")    
	public WebElement selectstartdateerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select End date.']")    
	public WebElement selectenddateerrormessage;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='day selected today'])[2]")    
	public WebElement fromtodaydate;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='day selected today'])[3]")    
	public WebElement totodaydate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid Start date.']")    
	public WebElement Invailedfromdate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid End date.']")    
	public WebElement Invailedtodate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='From date should not be greater than Current date.']")    
	public WebElement FromdategreatetanCurrentdateerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='To Date should not be greater than the Current Date.']")    
	public WebElement TodategreatetanCurrentdateerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No API Log available.']")    
	public WebElement noapilogerrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid search word.']")    
	public WebElement Invalidsearchworderrormessage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")    
	public WebElement pagenation;
	
	@FindBy(how = How.XPATH,using = "//*[text()='API Log Id:']")    
	public WebElement apilogid;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Method Name:']")    
	public WebElement methodname;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Date Created:']")    
	public WebElement DateCreated;
	
	@FindBy(how = How.XPATH,using = "//*[text()='IP Address:']")    
	public WebElement IPAddress;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvAPILog_ctl02_ancRequestXML']")    
	public WebElement showrequestxmllink;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvAPILog_ctl02_ancResponseXML']")    
	public WebElement showResponsexmllink;
	
	@FindBy(how = How.XPATH,using = "//*[@class='gridveiw-block minheight-none']")    
	public WebElement Resultsdata;
	
	
//	Ui Elements
	
	@FindBy(how = How.XPATH,using = "(//*[@class='navLink'])[1]")    
	public WebElement menlink;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='navLink'])[2]")    
	public WebElement womenlink;
	
//	@FindBy(how = How.XPATH,using = "(//*[text()='Book A Video Call'])[1]")    
//	public WebElement stores;
//	
//	@FindBy(how = How.XPATH,using = "(//*[text()='Stores'])[1]")    
//	public WebElement bookvediocall;
	
	Search()
	
	Edit()
	
	
}
