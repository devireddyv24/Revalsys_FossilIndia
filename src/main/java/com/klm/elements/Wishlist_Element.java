package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Wishlist_Element {
	 @FindBy(how = How.XPATH,using = "//*[text()='Sign In']")
	    public WebElement Sign_in;
	 
	 @FindBy(how = How.XPATH,using = "//*[@class='user_icon user_in']/a/span")
	    public WebElement Mousehover;
	    
	    @FindBy(how = How.XPATH,using = "//*[@id='input-loginEmail']")
	    public WebElement Email;
	    
	    @FindBy(how = How.XPATH,using = "(//*[@name='password'])[1]")
	    public WebElement Password;
	    
	    @FindBy(how = How.XPATH,using = "(//*[text()='Login'])")
	    public WebElement Login;
	    
	    @FindBy(how = How.XPATH,using = "//*[@class='wishlist-btn']")
	    public WebElement Wish_list_Icon;
	    
	    @FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	    public WebElement WishList_Success_msg;
	    
	    @FindBy(how = How.XPATH,using = "//*[text()='Sign Out']")
	    public WebElement Sign_Out;
	    
	    @FindBy(how = How.XPATH,using = "(//*[text()=' Men '])[1]")
	    public WebElement Men;
	    
	    @FindBy(how = How.XPATH,using = "//*[text()='My Wishlist'][1]")
	    public WebElement Wishlist_icon;
	    
	    @FindBy(how = How.XPATH,using = "(//*[text()='T-Shirts'])[1]")
	    public WebElement Men_Sub_Category;
	    
	    @FindBy(how = How.XPATH,using = "(//*[@class='card-img-top'])[1]")
	    public WebElement Product;
	    
	    @FindBy(how = How.XPATH,using = "//*[@class='wishlist-btn']")
	    public WebElement Add_to_Wishlist;
	    
	    @FindBy(how = How.XPATH,using = "(//*[@class='wishlist-price']//select)[1]")
	    public WebElement WishList_Size;
	    
	    @FindBy(how = How.XPATH,using = "(//*[text()='Add to bag'])[1]")
	    public WebElement Add_to_Bag_in_WishList;
	    
	    @FindBy(how = How.XPATH,using = "(//*[@class='product-title'])")
	    public WebElement Product_heading_In_WishList;
	    
	    @FindBy(how = How.XPATH,using = "//*[@alt='close']")
	    public WebElement Remove_Btn_in_WishList;
	    
	    @FindBy(how = How.XPATH,using = "(//*[text()='View All'])[4]")
	    public WebElement View_All;
	    
	    @FindBy(how = How.XPATH,using = "//*[text()=' Are you sure you want to remove the following product from the wishlist? ']")
	    public WebElement Remove_Element_from_wishlist_Msg;
	    
	    @FindBy(how = How.XPATH,using = "//*[text()=' Yes']")
	    public WebElement Yes;
	    

	public Wishlist_Element(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	

}
