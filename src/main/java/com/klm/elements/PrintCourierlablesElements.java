package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
public class PrintCourierlablesElements {
	

		@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")
		public WebElement Username;
		
		@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
		public WebElement Password;	
		
		@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
		public WebElement Login;
		
		@FindBy(how = How.XPATH,using = "//*[@class='header-menuicon-siteactivity']")
		public WebElement siteactivity;
		
		@FindBy(how = How.XPATH,using = "(//*[text()='Print Courier Labels'])")
		public WebElement PrintCourierLabels;
		
		@FindBy(how = How.XPATH,using = "//*[@class='page-heading']")
		public WebElement PrintCourierLabelsPage;
		
		@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")
		public WebElement SearchForOrderNumber;

		@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlPrinted']")
		public WebElement Printedornonprinted;

		@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlCourier']")
		public WebElement Courier;

		@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")
		public WebElement FromDate;

		@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtEndDate']")
		public WebElement ToDate;

		@FindBy(how = How.XPATH,using = "//*[@class='save_icon']")
		public WebElement SaveButton;

		@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_btnClearAll")
		public WebElement ClearAll;
		
		@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_lnkPrintInvoice")
		public WebElement PrintLablesButton;
		
		@FindBy(how = How.XPATH,using = "//*[@class='mobile-helpclose']")
		public WebElement HelpButton;
		
		@FindBy(how = How.ID,using = "ctl00_ContentPlaceHolder1_btnSearch")
		public WebElement SearchButton;
		
		
		@FindBy(how = How.NAME,using = "ctl00$ContentPlaceHolder1$btnGo")
		public WebElement GoButton;
		
		@FindBy(how = How.XPATH,using = "//*[@class='viewpage-tbl']")
		public WebElement GridTable;
		
		@FindBy(how = How.XPATH,using = "(//*[@class='noRecords'])[2]]")
		public WebElement NoRecords;
		
		@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblPaging']")
		public WebElement Pages;
		
		@FindBy(how = How.XPATH,using = "//*[@title='Next ']")
		public WebElement NextButton;
		
		@FindBy(how = How.XPATH,using = "//*[@title='Previous ']")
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
		
		@FindBy(how = How.XPATH,using = "//*[@class='tbl-alink']")
		public WebElement DisplayingOrder;
		
		@FindBy(how = How.XPATH,using = "(//*[@class='viewpro-details']//span[3])[1]")
		public WebElement PrintLable;
		
		@FindBy(how = How.XPATH,using = "//*[text()='Invalid Start date.']")
		public WebElement InvlidFromDate;
		
		@FindBy(how = How.XPATH,using = "//*[text()='Start date should not be greater than Current date.']")
		public WebElement FutureDate;
		
		@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_imgtoCalendar']")
		public WebElement FromDatecalanderImage;
		
		@FindBy(how = How.XPATH,using = "//*[text()='Invalid End date.']")
		public WebElement InvlidToDate;
		
		@FindBy(how = How.XPATH,using = "//*[text()='End date should be greater than or equal to Start date.']")
		public WebElement FutureToDate;
		
		@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_img2']")
		public WebElement ToDatecalanderImage;
		
		@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvInVoiceOrders_ctl02_chkInvoice']")
		public WebElement SelectCheckBox;
		
		@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvInVoiceOrders_ctl02_chkSelectAllCheckboxes']")
		public WebElement AllCheckBox;
		
		
		
		
		
		
	}



