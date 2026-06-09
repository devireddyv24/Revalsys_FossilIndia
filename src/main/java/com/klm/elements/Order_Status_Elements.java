package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Order_Status_Elements  {
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")
	public WebElement Site_Activity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Order Management']")
	public WebElement Order_Management;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement Order_No_Box;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlOrderStatus']")
	public WebElement Order_Status_Dropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlOrderStatus']/option[11]")
	public WebElement Order_Status_Dropdown_Ready_To_Scan;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Order_No_Submit_Btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[2]")
	public WebElement Order_Status_Edit;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblStoreOrderNumber']")
	public WebElement Ready_To_Scan_Order_Order_No;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblOrderStatus']")
	public WebElement Ready_To_Scan_Order_Order_Status;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lblAwbNumber']")
	public WebElement Ready_To_Scan_Order_Awb_No;
	
	
	
	
	
	
	
	
	
	
	
	
	public  Order_Status_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
