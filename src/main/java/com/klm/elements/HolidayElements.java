package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class HolidayElements {
	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "//*[@class='header-menuicon-siteactivity']")
	public WebElement siteactivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Holiday']")
	public WebElement Holiday;
	
	@FindBy(how = How.XPATH,using = "//*[@class='page-heading']")
	public WebElement HolidayPage;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement SearchWord;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement ExtractButton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='viewpage-tbl']")
	public WebElement GridTable;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Holiday(s) available.']")
	public WebElement NoRecords;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")
	public WebElement searchBox;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
	public WebElement HelpButton;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_btnSearch")
	public WebElement SearchButton;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$btnGo")
	public WebElement GoButton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Holiday']")
	public WebElement AddHolidayButton;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkHolidayPublish']")
	public WebElement Publish_Checkbox;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtHolidayname']")
	public WebElement HolidayName;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtHolidayDate']")
	public WebElement HolidayDate;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lbnSave")
	public WebElement SaveButton;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lbnSaveClose")
	public WebElement Save_Close;
	
	@FindBy(how = How.XPATH,using = "//*[@class='close_icon']")
	public WebElement CloseButton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter holiday name.']")
	public WebElement WithoutHolidayName;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid holiday name.']")
	public WebElement InvalidHolidayName;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select holiday date.']")
	public WebElement WithoutHolidatDate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvHoliday_ctl02_lnkbtnEdit']")
	public WebElement EditButton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Holiday date should be greater than or equal to current date.']")
	public WebElement PastDate;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='errorcontent'])[2]")
	public WebElement ErrorRecord;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='calendar'])[5]")
	public WebElement Calendar;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='day selected'])[3]")
	public WebElement CurrentDate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_imgtoCalendar']")
	public WebElement HolidayClenderImage;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='×'])[2]")
	public WebElement CalendarClose;
	
	@FindBy(how = How.XPATH,using = "//*[@class='SuccessMsg focustext']")
	public WebElement SucessMessage;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='UnPublished'])[1]")
	public WebElement UnPublished;
	
	@FindBy(how = How.XPATH,using = "//*[@class='headding_text']")
	public WebElement EditPage;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Published'])[1]")
	public WebElement Published;
	
	@FindBy(how = How.XPATH,using = "//*[@class='errorcontent']")
	public WebElement AlredyExistingHolidy;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid holiday date.']")
	public WebElement InvalidHolidayDate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvHoliday_ctl02_lnkbtnTitle']")
	public WebElement NameInGrid;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPaging']")
	public WebElement Pages;
	
	@FindBy(how = How.XPATH,using = "//*[@class='previousrecordbtnroundedright']")
	public WebElement Next;
	
	@FindBy(how = How.XPATH,using = "//*[@class='previousrecordbtnrounded']")
	public WebElement Previous;
	
	@FindBy(how = How.XPATH,using = "//*[@title='last']")
	public WebElement Last;
	
	@FindBy(how = How.XPATH,using = "//*[@title='First']")
	public WebElement First;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPage']")
	public WebElement Pagenumber;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtPageSize']")
	public WebElement PageSize;
	
	@FindBy(how = How.XPATH,using = "//*[@class='grid_color1']")
	public WebElement ItemSize;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' next ']")
	public WebElement NextButton;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='icon-delete'])[1]")
	public WebElement DeleteButton;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Holiday deleted successfully.']")
	public WebElement DeletedSuccessmessage;
	
}
