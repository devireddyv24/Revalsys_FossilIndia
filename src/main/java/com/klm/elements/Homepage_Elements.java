package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Homepage_Elements {

	@FindBy(how = How.XPATH,using = "//*[@name='email']")
	public WebElement Username;

	@FindBy(how = How.XPATH,using = "//*[@name='password']")
	public WebElement Password;

	@FindBy(how = How.XPATH,using = "(//*[text()='Login'])[2]")
	public WebElement Login_btn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Logout'])[1]")
	public WebElement Logout_btn;

	@FindBy(how = How.XPATH,using = "(//*[@class='purchasemiddlebox'])//li[5]")
	public WebElement Employee_Module;

	@FindBy (how = How.XPATH,using = "(//*[@formcontrolname='searchEmployee'])")
	public WebElement Search_bar;

	@FindBy (how = How.XPATH,using = "(//*[@alt='Edit'])[2]")
	public WebElement Edit_Employee;

	@FindBy (how = How.XPATH,using = "(//*[@id='activeId'])")
	public WebElement Active_checkbox;

	@FindBy (how = How.XPATH,using = "(//*[@class='btn-submit action-btn'])")
	public WebElement Update_Btn;

	@FindBy (how = How.XPATH,using = "//*[text()='×']")
	public WebElement Close_btn;

	@FindBy (how = How.XPATH,using = "//*[text()=' Invalid Credentials. ']")
	public WebElement InvalidCrd_Errormsg;

	@FindBy(how = How.XPATH,using = "(//*[text()='Vehicle Log'])[2]")
	public WebElement Vehicle_Log_Page;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Vehicle Log'])[1]")
	public WebElement Vehicle_Log;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Reports'])[1]")
	public WebElement Reports;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Gates'])[1]")
	public WebElement Gates;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Visitor'])[1]")
	public WebElement Visitor;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Employee'])[1]")
	public WebElement Employee;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Company'])[1]")
	public WebElement Company;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Live Camera'])[1]")
	public WebElement LiveCamera;

	@FindBy(how = How.XPATH,using = "(//*[text()='Vehicle Log'])[2]")
	public WebElement Vehicle_Log_title;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Home'])[1]")
	public WebElement Homepage;

	@FindBy (how = How.XPATH,using = "//*[@class='ibox-collapse-link minus-expanded']")
	public WebElement Filter_btn;

	@FindBy (how = How.XPATH,using = "//*[@class='ibox-collapse-link']")
	public WebElement Filter_close_btn;

	@FindBy (how = How.XPATH,using = "(//*[@class='checkmark'])[1]")
	public WebElement All_radio_button;

	@FindBy (how = How.XPATH,using = "(//*[@class='checkmark'])[2]")
	public WebElement Authorized_radio_button;

	@FindBy (how = How.XPATH,using = "(//*[@class='checkmark'])[3]")
	public WebElement Unauthorized_radio_button;

	@FindBy (how = How.XPATH,using = "(//*[@class='checkmark'])[4]")
	public WebElement Manually_Authorized_radio_button;

	@FindBy (how = How.XPATH,using = "//*[@formcontrolname='search']")
	public WebElement Search_textbox;

	@FindBy (how = How.XPATH,using = "//*[@id='fromdate']")
	public WebElement From_date;

	@FindBy (how = How.XPATH,using = "//*[@id='todate']")
	public WebElement To_date;

	@FindBy (how = How.XPATH,using = "//*[text()='Clear']")
	public WebElement Clear_btn;

	@FindBy (how = How.XPATH,using = "//*[@class='btn-submit action-btn']")
	public WebElement Apply_btn;

	@FindBy (how = How.XPATH,using = "//*[@class='backarrowdiv']")
	public WebElement Back_btn;

	@FindBy (how = How.XPATH,using = "//*[@class='floatnone responsive-table']")
	public WebElement Records;

	@FindBy (how = How.XPATH,using = "//*[text()='Invalid search input.']")
	public WebElement Search_error;

	@FindBy (how = How.XPATH,using = "//*[text()='23']")
	public WebElement Present_date;

	@FindBy (how = How.XPATH,using = "//*[text()='23']")
	public WebElement Past_date;

	@FindBy (how = How.XPATH,using = "//*[text()='From Date should not be greater than To Date.']")
	public WebElement From_date_error;

	@FindBy (how = How.XPATH,using = "(//*[@class='topReportsSection'])[1]/div/div[1]/div/div[1]//following::h2[1]")
	public WebElement TodaysEntry;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='topReportsSection'])[1]/div/div[1]/div/div[1]//following::h2[2]")
	public WebElement TodaysExit;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='topReportsSection'])[1]/div/div[1]/div/div[1]//following::h2[3]")
	public WebElement InPremises;
	
	
	@FindBy (how = How.XPATH,using = "(//*[@class='topReportsSection'])[1]/div/div[1]/div/div[1]//following::h2[4]")
	public WebElement TodaysEmployeeEntry;
	
	@FindBy (how = How.XPATH,using = "(//*[@class='topReportsSection'])[1]/div/div[1]/div/div[1]//following::h2[5]")
	public WebElement TodaysVisitorEntry;

	@FindBy (how = How.XPATH,using = "(//*[@class='col-xs-12 col-lg-6 col-12 mt-3 padding-0'])/a")
	public WebElement ResultsFound;
}
