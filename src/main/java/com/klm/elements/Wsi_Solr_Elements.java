package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Wsi_Solr_Elements {

	@FindBy(how = How.XPATH,using="//*[@name='txtUserName']")
	public WebElement UserName;
	
	@FindBy(how = How.XPATH,using="//*[@name='txtPassword']")
	public WebElement Password;
	
	@FindBy(how = How.XPATH,using="//*[@id='lnkbtnLogin']")
	public WebElement SignIn;
	
	@FindBy(how = How.XPATH,using="//*[@name='ctl00$ContentPlaceHolder1$ddlProcess']")
	public WebElement Select_Process;
	
	@FindBy(how = How.XPATH,using="//*[text()='Solr Addition']")
	public WebElement Solr_Addition;
	
	@FindBy(how = How.XPATH,using="//*[text()='Solr Deletion']")
	public WebElement Solr_Deletion;
	
	@FindBy(how = How.XPATH,using="//*[text()='SOLR Clear']")
	public WebElement Solr_Clear_Module;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_divSiteActivity']")
	public WebElement Site_Activity;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClear']")
	public WebElement Solr_Page_Clear;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
	public WebElement Solr_Page_Close;
	
	@FindBy(how = How.XPATH,using="//*[@id='mid_box']")
	public WebElement Solr_Clear_Page;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lblgridmsg']")
	public WebElement Solr_Addition_Heading;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lblgridmsg']")
	public WebElement Solr_Deletion_Heading;
	
	@FindBy(how = How.XPATH,using="//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")
	public WebElement Solr_Add_or_Del_Selected_Start_Date;
	
	@FindBy(how = How.XPATH,using="//*[@name='ctl00$ContentPlaceHolder1$txtEndDate']")
	public WebElement Solr_Add_or_Del_Selected_End_Date;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Solr_Add_or_Del_Selected_Search_Btn;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_btnGo']")
	public WebElement Solr_Add_or_Del_Selected_Go_Btn;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']")
	public WebElement Solr_Add_or_Del_Selected_Pagination;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lbnPrevious']")
	public WebElement Solr_Add_or_Del_Selected_Pagination_Previous_Arrow;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lbnNext']")
	public WebElement Solr_Add_or_Del_Selected_Pagination_Next_Arrow;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']/div[4]/a[1]")
	public WebElement Solr_Add_or_Del_Selected_Pagination_Up_Arrow;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_hDivPagingTab']/div[4]/a[2]")
	public WebElement Solr_Add_or_Del_Selected_Pagination_Down_Arrow;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lbnFirst']")
	public WebElement Solr_Add_or_Del_Selected_Pagination_First_Arrow;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lbnLast']")
	public WebElement Solr_Add_or_Del_Selected_Pagination_Last_Arrow;
	
	@FindBy(how = How.XPATH,using="//*[@name='ctl00$ContentPlaceHolder1$txtPage']")
	public WebElement Solr_Add_or_Del_Selected_Pagination_First_Page_No_Box;
	
	@FindBy(how = How.XPATH,using="//*[@name='ctl00$ContentPlaceHolder1$txtPageSize']")
	public WebElement Solr_Add_or_Del_Selected_Pagination_First_Page_Size_Box;
	
	@FindBy(how = How.XPATH,using="//*[@class='grid_heading']")
	public WebElement Solr_Add_or_Del_Selected_Table_Header;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_lblSiteDealDataUpdationMsg']")
	public WebElement Solr_Deletion_Header_Added_Or_Deleted_Successfully;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_gvSOLRDateUpdation']")
	public WebElement Solr_Add_or_Del_Selected_Whole_Table;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_img1']")
	public WebElement Solr_Add_or_Del_Selected_Start_Date_Calander;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_img3']")
	public WebElement Solr_Add_or_Del_Selected_End_Date_Calander;
	
	@FindBy(how = How.XPATH,using="/html/body/div[10]/table/thead/tr[2]/td[2]/div")
	public WebElement Solr_Add_or_Del_Selected_Start_Date_Calander_Previous_Month;
	
	@FindBy(how = How.XPATH,using="//*[@class='menuicon']")
	public WebElement Solr_Add_or_Del_Selected_Toggle_Button;
	
	@FindBy(how = How.XPATH,using="//*[@class='left_container']")
	public WebElement Solr_Add_or_Del_Blank_Page_Left;
	
	@FindBy(how = How.XPATH,using="//*[@class='right_content_left1 viewpage-search-block']")
	public WebElement Solr_Add_or_Del_Blank_Page_Right;
	
	@FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_hDisplayLastUpdated']")
	public WebElement Solr_Add_or_Del_Selected_Last_Updated_Date_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='calendar'])[3]/table/tbody/tr//*[@class='day selected today']")
	public WebElement Calendar_StartDate;
	//ALERT
	
	@FindBy(how = How.XPATH,using="//*[text()='Invalid Start date.']")
	public WebElement Solr_Add_or_Del_Selected_Invalid_Start_Date_Alert;
	
	@FindBy(how = How.XPATH,using="//*[text()='Invalid End date.']")
	public WebElement Solr_Add_or_Del_Selected_Invalid_End_Date_Alert;
	
	@FindBy(how = How.XPATH,using="//*[text()='Start date should not be greater than Current date.']")
	public WebElement Solr_Add_or_Del_Selected_Start_date_Should_not_Greater_Than_Current_Date_Alert;
	
	@FindBy(how = How.XPATH,using="//*[text()='End date should not be greater than the Current Date.']")
	public WebElement Solr_Add_or_Del_Selected_End_Date_Should_not_Greater_Than_Current_Date_Alert;
	
	@FindBy(how = How.XPATH,using="//*[text()='End date should be greater than or equal to Start date.']")
	public WebElement Solr_Add_or_Del_Selected_End_date_should_be_greater_than_or_equal_to_Start_date;
	
	@FindBy(how = How.XPATH,using="//*[text()='No Solr Addition Date Updated Versions Available.']")
	public WebElement Validation_msg_Alert_For_Start_Date_End_Date;
	
	public Wsi_Solr_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
