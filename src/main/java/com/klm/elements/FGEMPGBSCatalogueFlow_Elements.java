package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class FGEMPGBSCatalogueFlow_Elements {
    
	@FindBy(how = How.XPATH,using = "//*[@id='img_2']")
    public WebElement Product3;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='img_4']")
    public WebElement Product4;
	
	@FindBy(how = How.XPATH,using = "//*[@id='img_3']")
    public WebElement Product2;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Add To Wishlist']") 
    public WebElement Add_To_Wishlist_btn;
    
    @FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	public WebElement Success_Message;
    
    
    @FindBy(how = How.XPATH,using = "(//*[@class='remove-icon'])[1]")
  	public WebElement Removebtn;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Remove ']")
  	public WebElement Removebtnpopup;
    
    @FindBy(how = How.XPATH,using = "//*[@title='View Cart']")
   	public WebElement ViewCart;
       
    
    @FindBy(how = How.XPATH,using = "//*[@class='pdp-title col-9 ps-2']")
   	public WebElement ProductTitle;
    
    @FindBy(how = How.XPATH,using = "(//*[@id='anc-cartUrl-0'])[1]")
   	public WebElement ProductTitleCart;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='item-title'])[1]")
   	public WebElement ProductTitleCartpopup;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Wishlisted Products']")
   	public WebElement WishlistTitle;
    
    @FindBy(how = How.XPATH,using = "//*[text()='View Wishlisted products']")
   	public WebElement WishlistTitlepopup;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()='MRP']")
   	public WebElement MRP;
    
    
    @FindBy(how = How.XPATH,using = "(//*[@class='cart-pricelist'])/div[1]/p//following::span[2]")
   	public WebElement MRPPrice;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()='Discount']")
   	public WebElement Discount;
    
    
    @FindBy(how = How.XPATH,using = "(//*[@class='cart-pricelist'])/div[2]/p//following::span[2]")
   	public WebElement DiscountPrice;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Selling Price']")
   	public WebElement SellingPrice;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='cart-pricelist'])/div[3]/p//following::span[2]")
   	public WebElement SellingPriceValue;
    
    
    @FindBy(how = How.XPATH,using = "(//*[@class='remove-icon'])[1]")
	public WebElement Remove_btn;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='View More Products'])[1]")
   	public WebElement Viewmoreprod_btn;
    
    
    @FindBy(how = How.XPATH,using = "(//*[text()='View WishListed Products'])[1]")
	public WebElement ViewWishListedProducts_btn;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()='Yes']")
	public WebElement Yes;
	
    
    @FindBy(how = How.XPATH,using = "(//*[@class='btn btn-primary'])[1]")
  	public WebElement Yespopup;
    
    @FindBy(how = How.XPATH,using = "//*[@formcontrolname='mobile']")
  	public WebElement Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Resend OTP']")
  	public WebElement ResendOTPbtn;
    
    @FindBy(how = How.XPATH,using = "//*[@id='form1Example3']")
  	public WebElement Termsandconditions;
    
    @FindBy(how = How.XPATH,using = "//*[@class='alert alert-danger']")
  	public WebElement blankmoberror;
    
    
    @FindBy(how = How.XPATH,using = "//*[@class='alert alert-danger']")
  	public WebElement blankotperror;
    
    @FindBy(how = How.XPATH,using = "//*[@class='alert alert-danger']")
  	public WebElement invalidmoberror;
    
    @FindBy(how = How.XPATH,using = "//*[@class='alert alert-danger']")
  	public WebElement invalidotperror;
    
    @FindBy(how = How.XPATH,using = "//*[text()='This phone number will be used for billing at the point of sale.']")
  	public WebElement Phonenumbertext;
    
    @FindBy(how = How.XPATH,using = "//*[text()='My Account']")
    public WebElement MyAccount_Icon;

    @FindBy(how = How.XPATH,using = "//*[@class='user_icon user_in']")
    public WebElement MyAccount;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='user_icon user_in'])/a")
    public WebElement MyAccountName;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[3]")
    public WebElement Profile_Edit;
    
    @FindBy(how = How.XPATH,using = "//*[@id='phone-number']")
    public WebElement MobileMyprofile;
    
    
    @FindBy(how = How.XPATH, using = "//*[@id='watches/products']")
	public WebElement Watches;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='card-img-top'])[1]")
	public WebElement Home_Mens_First_Product;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary btn-block prime-yellow-btn w-100']")
	public WebElement Add_To_Bag;

	@FindBy(how = How.XPATH, using = "//*[@class='btn btn-primary btn-block prime-yellow-btn w-100']")
	public WebElement Go_To_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='price-tag text-start'])[1]//following::select[1]")
    public WebElement Quantity;

	@FindBy(how = How.XPATH, using = "//*[@id='btn-chkout']")
	public WebElement Proceed_To_check_Out;
	
	
	@FindBy(how = How.XPATH, using = "(//*[@id='btn-chkout'])")
	public WebElement Placeorderbtn;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Thank you for Your order!']")
	public WebElement Thank_You_msg;
    
    
}