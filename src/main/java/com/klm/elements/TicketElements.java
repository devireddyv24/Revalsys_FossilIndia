package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class TicketElements {
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")    
	public WebElement SiteActivity;
	
	
	@FindBy(how = How.XPATH, using = "//*[text()='Tickets']")
	public WebElement Ticket;
	
	@FindBy(xpath="//*[text()='View Ticket(s) ']")
	public WebElement ViewTicket;

	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")    
	public WebElement searchbtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnClearAll']")    
	public WebElement clearbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtSearch'])")    
	public  WebElement searchbar;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_ddlTicketStatus'])")    
	public  WebElement Ticketstatus;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_ddlType'])")    
	public  WebElement Tickettype;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_ddlIssueType'])")    
	public  WebElement issuetype;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_divStoresOrderddl'])")    
	public  WebElement store;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_divPartnersOrderddl'])")    
	public  WebElement partner;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtStartDate'])")    
	public  WebElement startdate;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtEndDate'])")    
	public  WebElement enddate;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_btnGo'])")    
	public  WebElement Gobtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='anchelp-icon'])")    
	public  WebElement Helpbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnNext'])")    
	public  WebElement Nextbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnLast'])")    
	public  WebElement DoubleNextbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnPrevious'])")    
	public  WebElement Previousbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='downarrow'])[2]")    
	public  WebElement DownArrowbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='uparrow'])[2]")    
	public  WebElement Uparrowbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lbnFirst'])")    
	public  WebElement DoublePreviousbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtPage'])")    
	public  WebElement PageInputtext;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtPageSize'])")    
	public  WebElement RecordInputtext;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='menuicon'])")    
	public  WebElement Toggle;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Ticket Created '])[1]")    
	public  WebElement ticketstatus;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Ticket Number:'])[1]")    
	public  WebElement ticketnumber;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Ticket Title:'])[1]")    
	public  WebElement tickettitle;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Type:'])[1]")    
	public  WebElement type;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Store Code:'])[1]")    
	public  WebElement storecode;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Created By:'])[1]")    
	public  WebElement createdby;

	
	@FindBy(how = How.XPATH,using = "(//*[text()='Date Created:'])[1]")    
	public  WebElement datecreated;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Updated By'])[1]")    
	public  WebElement updatedby;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_gvTickets_ctl02_lnkbtnEdit'])[1]")    
	public  WebElement Editbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkbtnGenereal'])[1]")    
	public  WebElement Generalbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_lnkAddTicket'])[1]")    
	public  WebElement Raiseticketbtn;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}