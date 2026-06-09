package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Thank_you_Page_Elements {
	@FindBy(how = How.XPATH,using = "(//*[@name='contact'])")
	public WebElement Mobile;

	@FindBy(how = How.XPATH,using = "//*[@class='button']")
	public WebElement Agree;

	@FindBy(how = How.XPATH,using = "//*[@class='orderDetailsBox text-end']")
	public WebElement Address;

	@FindBy(how = How.XPATH,using = "//*[text()='Order placed']")
	public WebElement Order_Summary;

	@FindBy(how = How.XPATH,using = "//*[text()='Continue Shopping']")
	public WebElement Continue_shopping;

	@FindBy(how = How.XPATH,using = "//*[@alt='Fossil']")
	public WebElement Home_Page;

	//Messages

	@FindBy(how = How.XPATH,using = "//*[text()='Please enter a valid contact number']")
	public WebElement Mobile_No_Msg;

	@FindBy(how = How.XPATH,using = "//*[text()='Please enter a valid contact number']")
	public WebElement Invalid_Mobile_No;

	@FindBy(how = How.XPATH,using = "//*[text()='Netbanking']")
	public WebElement Select_payment_method;

	@FindBy(how = How.XPATH,using = "//*[text()='Your Order Successfully Completed']")
	public WebElement ThankYou;


}
