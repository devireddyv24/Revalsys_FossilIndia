package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Home_Page_Elements {

	
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Girls '])[1]")
	public WebElement Girls;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Mens ']")
	public WebElement men;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Womens ']")
	public WebElement women;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Brands ']")
	public WebElement Brands;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Boys '])[1]")
	public WebElement Boys;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Watches ']")
	public WebElement Watches;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Smartwatches ']")
	public WebElement smartwatches;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Bags ']")
	public WebElement Bags;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Wallets ']")
	public WebElement wallets;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Jewelry ']")
	public WebElement jewellery;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='filterCategory active'])[6]")
	public WebElement Color_jewellery;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Accessories ']")
	public WebElement accessories;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Footwear '])[1]")
	public WebElement Footwear;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='deskBanner w-100'])[2]")
	public WebElement Explore_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='deskBanner w-100'])[3]")
	public WebElement Explore_Btn1;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Men Categories ']")
	public WebElement Men_Heading;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Girls Categories ']")
	public WebElement Girls_Heading;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Women Categories ']")
	public WebElement Women_Heading;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Boys Categories ']")
	public WebElement Boys_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Know More'])[1]")
	public WebElement Know_more_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='newOfferBanner my-3'])[1]/div/a/img")
	public WebElement ShopNow;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-lg-2'])/a/div/h1//following::span[1]")
	public WebElement ShopNow_By_size;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-lg-2'])[1]/div/div/a/img")
	public WebElement ShopNow_By_category;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Order Status'])[1]")
	public WebElement Order_Status;
	
	@FindBy(how = How.XPATH,using = "//*[@id='cartCount']")
	public WebElement Bag_Icon;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='email']")
	public WebElement Email_Box;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Subscribe']")
	public WebElement Subscribe;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-lg-6 mb-3'])[1]/a/img")
	public WebElement offer_Explore1;
	
	@FindBy(how = How.XPATH,using = "(//*[@role='button'])[6]")
	public WebElement Men_Right_Arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@role='button'])[5]")
	public WebElement Men_left_Arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@role='button'])[4]")
	public WebElement Women_Right_Arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@role='button'])[3]")
	public WebElement Women_left_Arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='button'])[8]")
	public WebElement Kids_Right_Arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='button'])[7]")
	public WebElement Kids_left_Arrow;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='boxDiv'])[1]")
	public WebElement Men_Product;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Shop Now'])[7]")
	public WebElement Women_Product;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='slick-slide slick-cloned'])[37]/div/div/a/picture/img")
	public WebElement Kids_Product;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-lg-12 home-banner'])[2]/a/picture/img")
	public WebElement Offer_365_Days;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Shop By Offers ']")
	public WebElement offer_365_Days_heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Follow Us On '])")
	public WebElement Follow_us_on;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Latest_Product_Wish_List;
	
	@FindBy(how = How.XPATH,using = "//*[@class='col-lg-6 mb-3'][1]/a/img")
	public WebElement Latest_Product;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Trending_Product_Wish_List;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='slick-list draggable'])[6]/div/div[6]/div/div/div/a")
	public WebElement Trending_Product;
	
	//Home Page Footer Elements
	@FindBy(how = How.XPATH,using = "//*[text()='About Us']")
	public WebElement about_us;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement about_us_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Store Locator'])[1]")
	public WebElement Store_Locator;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Store Locator'])[1]")
	public WebElement Store_Locator_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Contact Us'])[1]")
	public WebElement ContactUs;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Contact Us'])[1]")
	public WebElement ContactUs_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Blog'])[1]")
	public WebElement Blog;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Blog_Header;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Help '])[1]")
	public WebElement Help_Center;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement HelpCenter_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='FAQ'])[1]")
	public WebElement Faq;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Faq_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Return Policy'])[1]")
	public WebElement Return_Policy;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Return_Policy_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Shipping Policy'])[1]")
	public WebElement Shipping_Policy;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Shipping_Policy_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Easy Returns '])[1]")
	public WebElement Easy_Return_Policy;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Easy_Return_Policy_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Free Delivery '])[1]")
	public WebElement Free_Deliver;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Free_Deliver_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Secure Payments '])[1]")
	public WebElement Secure_Payment;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Secure_Payment_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[@alt='logoBrand'])[1]")
	public WebElement Helo_love_KLM;
	
	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement Helo_love_KLM_Heading;
	
	@FindBy(how = How.XPATH,using = "(//*[@alt='facebook'])")
	public WebElement facebook;
	
	@FindBy(how = How.XPATH,using = "(//*[@alt='twitter'])")
	public WebElement Twitter;
	
	@FindBy(how = How.XPATH,using = "(//*[@alt='instagram'])[1]")
	public WebElement Instagram;
	
	@FindBy(how = How.XPATH,using = "(//*[@alt='Youtube'])[1]")
	public WebElement Youtube;
	
	@FindBy(how = How.XPATH,using = "(//*[@alt='linkedin'])[1]")
	public WebElement linkedin;
	
	
	
	public Home_Page_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
