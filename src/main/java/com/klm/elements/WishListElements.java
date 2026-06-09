package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class WishListElements {

	@FindBy(how = How.XPATH,using = "//*[@class='header-menuicon-siteactivity']")
	public WebElement siteactivity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='WishList']")
	public WebElement WishList;
	
	@FindBy(how = How.XPATH,using = "//*[@class='headding_text']")
	public WebElement WishListPage;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
	public WebElement SearchWord;

	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")
	public WebElement Pagination;
	
	@FindBy(how = How.XPATH,using = "//*[@class='viewpage-tbl']")
	public WebElement GridTable;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Wish List Data available.']")
	public WebElement NoRecords;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AiteActivityManageInput']")
	public WebElement searchBox;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
	public WebElement HelpButton;
	
	@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_btnSearch")
	public WebElement SearchButton;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")
	public WebElement FromDate;

	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEndDate']")
	public WebElement ToDate;

	@FindBy(how = How.XPATH,using = "//*[text()='Invalid Start date.']")
	public WebElement InvlidStartDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Start date should not be greater than Current date.']")
	public WebElement FutureDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid End date.']")
	public WebElement InvlidEndDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='End date should be greater than or equal to Start date.']")
	public WebElement FutureEndDate;
	
	@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$btnGo")
	public WebElement GoButton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnExtract']")
	public WebElement ExtractButton;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='tbl-alink'])[1]")
	public WebElement NameinRecord;

	@FindBy(how = How.XPATH,using = "(//*[@class='spncreatedby'])[1]")
	public WebElement EmailInRecord;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid search word']")
	public WebElement InvalidSearchWord;
	
	@FindBy(how = How.XPATH,using = "//*[@class='productTitle mb-0']")
	public WebElement Product_Title_In_PDP;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='size-item']/a)[1]")
	public WebElement Size_Link;
	
	@FindBy(how = How.XPATH,using = "//img[contains(@src,'assets/images/product-wishlist.svg')]")
	public WebElement WishListButton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	public WebElement WishListedButton;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-3 delete-wishlist'])[1]")
	public WebElement RemoveProduct;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid End date.']")
	public WebElement InvlidToDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid Start date.']")
	public WebElement InvlidFromDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='End date should not be greater than the Current Date.']")
	public WebElement FutureToDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select Start date.']")
	public WebElement WithoutFromDate;
	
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
}
