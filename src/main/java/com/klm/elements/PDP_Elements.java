package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class PDP_Elements {
    
    @FindBy(how = How.XPATH,using = "(//*[@id='img_3'])")
    public WebElement Product;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-pincode']")
    public WebElement Pincode_txt;
    
    @FindBy(how = How.XPATH,using = "//*[text()='go']")
    public WebElement Check_btn;
    
    @FindBy(how = How.XPATH,using = "(//*[@type='button'])[1]")
    public WebElement Previous;
    
    @FindBy(how = How.XPATH,using = "//*[@class='pro-price']")
    public WebElement Price;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='my-3'])[1]")
	public WebElement SKU_Code;
    
    @FindBy(how = How.XPATH,using = "//*[@class='pdpSizeLink pdpfreesizelink']")
    public WebElement PDP_Size;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Wishlist']")
    public WebElement Wish_List;
    
    @FindBy(how = How.XPATH,using = "//*[text()='S ']")
    public WebElement Size_Wishlist;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Wishlist']")
    public WebElement Product_Wish_List;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Other Details ']")
    public WebElement Order_Details_Tab;
    
    @FindBy(how = How.XPATH,using = "//*[@id='pdpDescriptionInner']")
    public WebElement Order_Details_Description;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Similar Products']")
    public WebElement Similar_Products;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Add To Bag']")
    public WebElement Add_to_Cart;
    
    @FindBy(how = How.XPATH,using = "//*[@id='cartCount']")
    public WebElement Cart_Icon;
    
    @FindBy(how = How.XPATH,using = "//*[text()='My Wishlist'][1]")
    public WebElement Wishlist_icon;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()='Add to Basket']")
    public WebElement Add_to_Cart_wishlist;
    
    @FindBy(how = How.XPATH,using = "//*[@id='moveCartBtn']")
    public WebElement Move_to_Cart;
    
    @FindBy(how = How.XPATH,using = "//img[contains(@src,'assets/images/Bk-Bag.svg')]")
    public WebElement Cart;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='heading'])[1]/a")
    public WebElement Product_Title;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='globalCartProtitle'])[1]")
    public WebElement Cart_Product_Title;
       
    //Validation Messages
    @FindBy(how = How.XPATH,using = "//*[text()='Please select the size']")
    public WebElement Size_Message;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Please fill out this field. ']")
    public WebElement Pincode_Msg1;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Invalid Pincode.']")
    public WebElement Pincode_Msg2;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='attr-detail'])[2]")
    public WebElement Product_SKU_Gender;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='attr-detail'])[3]")
    public WebElement Product_SKU_Product_Details;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='alert alert-success pb-0'])")
    public WebElement Pincode_Success_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
    public WebElement Success_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' This pincode is currently unserviceable.']")
    public WebElement Invalid_Pincode;
    
	@FindBy(how = How.XPATH,using = "(//*[text()=' Popular'])")
	public WebElement Popular_filter;
	
	@FindBy(how = How.XPATH,using = "//*[@class='wishlist-btn']")
	public WebElement wishlist_icon;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' View More ']")
	public WebElement productdetails;
	
	@FindBy(how = How.XPATH,using = "//*[@class='pro-care']")
	public WebElement productinfo;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Recently Viewed']")
	public WebElement Recentlyviewed;
	
	 @FindBy(how = How.XPATH,using = "//*[@class='cart-pricelist']/div[2]/div/select")
	 public WebElement Quantity;
	 
	 @FindBy(how = How.XPATH,using = "//*[@class='cart-pricelist']/div[2]/div/select/option[10]")
	 public WebElement Select_Quantity;

	 // MOre than Items Message
	    @FindBy(how = How.XPATH,using = "//*[@class='notify-error']")
	    public WebElement More_than_10_Items;
	 

	public PDP_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


}
