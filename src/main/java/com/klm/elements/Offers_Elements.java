package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Offers_Elements {
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtAmountStart']")
	public WebElement Buy_x;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlYOfferType1']")
	public WebElement Buy_y_Type;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtYValue1']")
	public WebElement Buy_y;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ddlApplyOn']")
	public WebElement Apply_on;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_btnSubmit']")
	public WebElement Submit_button;
	
	
	//Message
	@FindBy(how = How.XPATH,using = "//*[text()='Offer value should be greater then 0 and less then Min Cart amount.']")
	public WebElement Buy_min_Msg;
	
	
	
	
	public Offers_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
