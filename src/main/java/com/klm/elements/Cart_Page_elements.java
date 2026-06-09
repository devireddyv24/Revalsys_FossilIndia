package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Cart_Page_elements {
	@FindBy(how = How.XPATH,using = "(//*[@class='icon-logo'])[2]")
	public WebElement Logo;
	
	@FindBy(how = How.XPATH,using = "//*[@class='minicart-quantity']")
	public WebElement Cart_Icon;
	
	@FindBy(how = How.XPATH,using = "//*[@class='col-8 pdp-title']")
	public WebElement PDP_Header;
	
	@FindBy(how = How.XPATH,using = "//*[@id='anc-cartUrl-0']")
	public WebElement Cart_Page_Header;
	
	@FindBy(how = How.XPATH,using = "//*[@class='item-div']")
	public WebElement Cart_SKU_Code;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='topInnerSection']/div[2]/div[1]/div[2]/div/select/option[1])[1]")
	public WebElement Size;
	
	@FindBy(how = How.XPATH,using = "//*[@class='cart-pricelist']/div[2]/div")
	public WebElement Qty;
	
	@FindBy(how = How.XPATH,using = "//*[@class='price-tag text-start']/span")
	public WebElement Price;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='remove-icon'])[1]")
	public WebElement Remove;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Yes']")
	public WebElement Pop_UP_yes;
	
	@FindBy(how = How.XPATH,using = "//*[@id='logOutBtn']")
	public WebElement Logout_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='button'])[4]")
	public WebElement Move_To_WishList;
	
	@FindBy(how = How.XPATH,using = "//*[@class='minicart-link']/span")
	public WebElement Cart_Count;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='SubPrice-0'])[1]")
	public WebElement SubTotal1;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='SubPrice-1'])[1]")
	public WebElement SubTotal2;
	
	@FindBy(how = How.XPATH,using = "//*[@class='summaryDetails']/div/div[2]/span")
	public WebElement Total;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-4 text-end'])[2]")
	public WebElement Order_Total;
	
	public Cart_Page_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
