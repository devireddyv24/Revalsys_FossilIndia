package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Store_Locatore_elements {

	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Store_Locator;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Store_Locator_Heading;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement State;
		
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement City;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Search;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement State_Msg;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement City_Msg;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement No_Store_Available;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Search_Result;
	
	
	public Store_Locatore_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	

}
