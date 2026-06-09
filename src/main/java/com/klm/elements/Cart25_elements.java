package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Cart25_elements {
	
	@FindBy(how = How.XPATH,using = "(//*[@class='size-item']/a)[1]")
	public WebElement Size1;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='size-item']/a)[2]")
	public WebElement Size2;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='size-item']/a)[3]")
	public WebElement Size3;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='size-item']/a)[4]")
	public WebElement Size4;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='size-item']/a)[5]")
	public WebElement Size5;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='size-item']/a)[6]")
	public WebElement Size6;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Edit']")
	public WebElement Edit_Button;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='qtyPlus'])[1]")
	public WebElement Qty_Plus_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='qtyPlus'])[2]")
	public WebElement Qty_Plus_btn2;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='qtyPlus'])[3]")
	public WebElement Qty_Plus_btn3;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Add To Cart ']")
	public WebElement Add_To_Cart_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='headerCart imgSprite']")
	public WebElement Cart_Icon;
	
	@FindBy(how = How.XPATH,using = "//a[@class='commonBtn globalCheckOut']")
	public WebElement Check_out;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add New Address']")
	public WebElement Add_Address;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-receiverName']")
    public WebElement Name_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-receiverMobile']")
	public WebElement Mobile_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-receiverPincode']")
	public WebElement Pincode_Txt;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-receiverAddr']")
	public WebElement Address_txt;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='commonBtn'])[1]")
	public WebElement Save_Btn;
	
	@FindBy(how = How.XPATH,using = "//div[@class='ptm-img-box']//label[@class='radio-label']")
	public WebElement Address_Radio_btn;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Payment;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-error']")
	public WebElement Message;
	
	@FindBy(how = How.XPATH,using = "//*[text()='View Cart']")
	public WebElement ViewCart_link;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='remove-icon'])[1]")
	public WebElement Remove_btn;
	
	@FindBy(how = How.XPATH,using = "//img[contains(@src,'assets/images/Bk-Bag.svg')]")
	public WebElement Cart;
	
	@FindBy(how = How.XPATH,using = "//*[@class='form-select form-select-sm ng-pristine ng-valid ng-touched']")
	public WebElement QTY;
	
	@FindBy(how = How.XPATH,using = "//*[@class='form-select form-select-sm ng-pristine ng-valid ng-touched']/option[10]")
	public WebElement Qty_Value;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Yes']")
	public WebElement Yes;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='remove-icon'])")     
	public  List<WebElement> Row_Count;
	
	public Cart25_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}



}
