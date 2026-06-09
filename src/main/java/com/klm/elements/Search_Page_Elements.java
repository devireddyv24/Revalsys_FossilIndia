package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Search_Page_Elements {

	
	@FindBy(how = How.XPATH,using = "//*[@alt='header-search']")
	public WebElement Search_icon;
	
	@FindBy(how = How.XPATH,using = "//*[text()='GO']")
	public WebElement Search_GO;
	
	@FindBy(how = How.XPATH,using = "//*[@id='headerInput']")
	public WebElement Search_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@class='custom-select btn-rounded ng-valid ng-touched ng-dirty']")
	public WebElement Price_Filter;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='float-left font-20'])[8]")
	public List<WebElement> Last_Price;
	
	
	public Search_Page_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
 
}
