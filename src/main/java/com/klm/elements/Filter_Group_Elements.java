package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Filter_Group_Elements {
	@FindBy(how = How.XPATH,using="//*[text()='Filter Group']")
	public static WebElement Filter_group_Module;
	
	@FindBy(how = How.XPATH,using = "//*[text()='View Filters Group ']")
	public static WebElement View_Filter_Group_heading;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvStates']")
	public WebElement Filter_group_list;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public static WebElement Search_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Search_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Help'])[3]")
	public WebElement Help;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='pagingtab'])")
	public WebElement Pagination;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='No Filters Group available.'])")
	public WebElement No_Filter_group_message;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='link1_arial11'])")
	public WebElement Filter_group;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_divAddState'])")
	public WebElement Add_Filter_group_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Add Filter Group'])")
	public WebElement Add_Filter_group_heading;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$ddlUploadTemplate'])")
	public WebElement Upload_templete_drpdwn;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$txtFilterGroupName'])")
	public WebElement Filter_Group_Name;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rbtnFilterBoxALL'])")
	public WebElement Filter_All;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rbtnFilterBoxSelect'])")
	public WebElement Filter_Select;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rbtnContentBoxAll'])")
	public WebElement Content_box_All;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_rbtnContentBoxSelect'])")
	public WebElement Content_box_Select;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='link1_arial11'])[1]")
	public WebElement Save_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='link1_arial11'])[3]")
	public WebElement Save_And_Close_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='link1_arial11'])[4]")
	public WebElement Close_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Enter a Filter name.'])")
	public WebElement Filter_Group_Name_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='select Upload Template Type.'])")
	public WebElement Upload_Template_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$ddlUploadTemplate'])/option[3]")
	public WebElement Upload_Templete_Value1;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='ctl00$ContentPlaceHolder1$ddlUploadTemplate'])/option[4]")
	public WebElement Upload_Template_value2;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_imgDropDownFilter'])")
	public WebElement Select_Filter;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[1]")
	public WebElement Select_All;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[2]")
	public WebElement Filter_Checkbox1;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[3]")
	public WebElement Filter_CheckBox2;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='small-btn'])[1]")
	public WebElement Select_Filter_Close;
	
	@FindBy(how = How.XPATH,using = "(//*[@title='Delete'])[1]")
	public WebElement Delete_Button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_imgDropDownContentBox']")
	public WebElement Select_Context;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[10]")
	public WebElement Select_All_Context;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[11]")
	public WebElement Context_Checkbox1;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Close'])[2]")
	public WebElement Select_Context_Close;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Filter Group inserted successfully']")
	public WebElement Inserted_message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement Edit_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Filter Group updated successfully'])")
	public WebElement Update_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Filter Group Deleted successfully'])")
	public WebElement Deleted_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_divAddState'])")
	public WebElement Add_Context_Btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_txtContentBoxName'])")
	public WebElement Context_Name;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_ddlBoxType'])")
	public WebElement Context_Box_type;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ctl00_ContentPlaceHolder1_ddlBoxType'])/option[2]")
	public WebElement Contect_Box_Type_Value;
	
	public Filter_Group_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
