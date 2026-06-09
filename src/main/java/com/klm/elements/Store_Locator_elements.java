package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Store_Locator_elements {

	@FindBy(how = How.XPATH,using = "//img[@src='/assets/images/close-circle.svg']")
	public WebElement Homepage_PopupClose;
	
	@FindBy(how = How.XPATH,using = "//*[@id='formControlInput']")
	public WebElement Store_Locator;
	
	@FindBy(how= How.XPATH,using = "(//*[text()='FIND A STORE NEAR YOU'])[1]")             
	public WebElement Store_Locator_Heading;
	
	@FindBy(how = How.XPATH,using = "//*[@id='searchradius'][1]")
	public WebElement SearchRadius;
	
	@FindBy(how = How.XPATH,using = "//*[@id='units'][1]")  
	public WebElement Unit;
		

	@FindBy(how = How.XPATH,using = "(//*[text()='Close'])[2]")  
	public WebElement Close_Popup;
		
	@FindBy(how = How.XPATH,using = "(//*[@id='search_button'])")  
	public WebElement Find_Store;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='watchstation_store']")  
	public WebElement CheckBOX1;
	
	@FindBy(how = How.XPATH,using = "//*[@id='watchstation_outlet']")  
	public WebElement CheckBOX2;
	
	@FindBy(how = How.XPATH,using = "//*[@id='authorized_retailer']")  
	public WebElement CheckBOX3;

	@FindBy(how = How.XPATH,using = "//*[@id='inputaddress']")
	public WebElement SearchAddress;       
	
	@FindBy(how = How.XPATH,using = "//*[@id='search_country']")
	public WebElement SearchCountry;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please enter an address.'])")
	public WebElement Address_msg;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='search_country'])")
	public WebElement Country;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='No locations were found using your search criteria [ Belgium ]. Please try another input address to search for locations.'])")
	public WebElement No_Store_Available;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='store_name'])[4]/a")
	public WebElement Search_Result;
	
	
	public Store_Locator_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	

}
