package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Checkout_Page_Elements {
	
	@FindBy(how = How.XPATH,using = "(//*[@class='w-100'])[1]")
	public WebElement Product;
    
    @FindBy(how = How.XPATH,using = "//*[contains(text(),'Add to cart')]")
    public WebElement Add_To_Cart_btn;
    
    @FindBy(how = How.XPATH,using = "//*[@class='headerCart imgSprite']")
    public WebElement Cart_Icon;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Checkout'])")
    public WebElement Check_out;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Order Summary']")
    public WebElement Order_Summary;
    
    @FindBy(how = How.XPATH,using = "//*[text()='ADD NEW ADDRESS']")
    public WebElement Add_New_Address_Btn;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Add New Address']")
    public WebElement Add_new_Address;
    
    @FindBy(how = How.XPATH,using = "//*[@name='mobile']")
    public WebElement Check_out_Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Save & Continue']")
    public WebElement Save_Continue;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-receiverName']")
    public WebElement Name_txt;
    
    @FindBy(how = How.XPATH,using = "//*[@name='mobile']")
    public WebElement Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-receiverPincode']")
    public WebElement Pincode;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-receiverAddr']")
    public WebElement Address;
    
    @FindBy(how = How.XPATH,using = "//*[@class='formRadio']")
    public WebElement Address_btn;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Make Payment']")
    public WebElement Continue_to_Payment;
    
    @FindBy(how = How.XPATH,using = "xpath")
    public WebElement Choose_your_Payment;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='formRadio'])[1]/label")
    public WebElement Select_Address;
    
    
    //Messages
    
    @FindBy(how = How.XPATH,using = "//*[text()=' receiverNameInvalid']")
    public WebElement Invalid_Name;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' mobileInvalid']")
    public WebElement Invalid_Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' mobileRequired ']")
    public WebElement Mobile_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()='pincodeRequired ']")
    public WebElement Pincode_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Invalid Pincode.']")
    public WebElement Invalid_Pincode;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()=' addressRequired ']")
    public WebElement Address_Msg;
    
    @FindBy(how = How.XPATH,using = "//img[contains(@src,'assets/images/cancel-black.svg')]")
    public WebElement Close_Address;

	public Checkout_Page_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	

}
