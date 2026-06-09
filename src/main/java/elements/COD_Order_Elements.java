package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class COD_Order_Elements {
	
	@FindBy(how = How.XPATH,using = "//*[text()='Sign In']")
	public WebElement Sign_in;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-loginEmail']")
    public WebElement Email;
    
    @FindBy(how = How.XPATH,using = "(//*[@name='password'])[1]")
    public WebElement Password;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Login'])")
    public WebElement Login;
    
	@FindBy(how = How.XPATH,using = "//*[text()=' Men ']")
	public WebElement Men;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='T-Shirts'])[1]")
	public WebElement SubCategory;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='listImageView'])[2]")
	public WebElement Product_1;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='pdp-price'])[1]/h2")
	public WebElement Price_Amount;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='productPrice'])/p")
	public WebElement Price_Amount_Cart;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='size-swatch'])[1]")
	public WebElement PDP_Size;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add to cart']")
	public WebElement Add_To_Cart_btn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='headerCart imgSprite']")
	public WebElement Cart_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@class='commonBtn globalCheckOut']")
	public WebElement Checkout_Btn;;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-5 cart-grid-cell float-right'])[1]/span")
	public WebElement SubTotal;
	
//	@FindBy(how = How.XPATH,using = "xpath")
	//public WebElement delivery_Charges;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-5 cart-grid-cell float-right'])[3]/span")
	public WebElement Total_Cart_Amount;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Continue to payment']")
	public WebElement Check_out;
	
	@FindBy(how = How.XPATH,using = "//*[text()='ADD NEW ADDRESS']")
	public WebElement Add_new_Address;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-receiverName']")
	public WebElement Name;
	
	@FindBy(how = How.XPATH,using = "//*[@name='mobile']")
	public WebElement Mobile;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-receiverPincode']")
	public WebElement Pincode_Txt;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-receiverAddr']")
	public WebElement Address_txt;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Save & Continue']")
	public WebElement Save_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-12 checkoutAdressDivinner'])[1]/a/label")
	public WebElement select_Address;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select Address.']")
	public WebElement Select_Address_Message;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' COD ']")
	public WebElement COD;
	
	@FindBy(how = How.XPATH,using = "//*[@id='captchaInput']")
	public WebElement Captcha;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-4 paymentMode'])/h2[2]//following::span[1]")
	public WebElement Thank_You_SubTotal;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Continue']")
	public WebElement Continue_btn;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Make Payment']")
	public WebElement ProceedPayment_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Place Order']")
	public WebElement MakePayment_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Order placed']")
	public WebElement order_Success_Msg;

	public COD_Order_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	

}
