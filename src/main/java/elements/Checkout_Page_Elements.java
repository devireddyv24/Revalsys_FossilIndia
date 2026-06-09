package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Checkout_Page_Elements {
	
	@FindBy(how = How.XPATH,using = "(//*[@class='w-100'])[1]")
	public WebElement Product;
	
	@FindBy(how = How.XPATH,using = "//*[@id='img_3']")
    public WebElement Product3;
    
    @FindBy(how = How.XPATH,using = "//*[contains(text(),'Add To Bag')]")
    public WebElement Add_To_Cart_btn;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='price-tag text-start'])[1]//following::select[1]")
    public WebElement DRPDWN1;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='price-tag text-start'])[1]//following::select[2]")
    public WebElement DRPDWN2;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='price-tag text-start'])[1]//following::select[3]")
    public WebElement DRPDWN3;
    
    @FindBy(how = How.XPATH,using = "//*[@id='cartCount']")
    public WebElement Cart_Icon;
    
    @FindBy(how = How.XPATH,using = "//*[text()='proceed to checkout']")
    public WebElement Check_out;
    
    @FindBy(how = How.XPATH,using = "//*[@id='notify-error']")
    public WebElement Check_outerr;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Order Summary']")
    public WebElement Order_Summary;
    
    @FindBy(how = How.XPATH,using = "//*[text()='ADD NEW ADDRESS']")
    public WebElement Add_New_Address_Btn;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Add new address']")
    public WebElement Add_new_Address;
    
    @FindBy(how = How.XPATH,using = "//*[@name='mobile']")
    public WebElement Check_out_Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Save & use this address']")
    public WebElement Save_Continue;
    
    @FindBy(how = How.XPATH,using = "//*[@id='shipping-first-name']")
    public WebElement Name_txt;
    
    @FindBy(how = How.XPATH,using = "//*[@id='shipping-phone-number']")
    public WebElement Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[@id='shipping-zip-code']")
    public WebElement Pincode;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-receiverAddr']")
    public WebElement Address;
    
    @FindBy(how = How.XPATH,using = "//*[@class='formRadio']")
    public WebElement Address_btn;
    
    @FindBy(how = How.XPATH,using = "(//*[@id='shipping-address'])[2]")
    public WebElement Shipping_Address;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Continue to Payment']")
    public WebElement Continue_to_Payment;
    
    @FindBy(how = How.XPATH,using = "xpath")
    public WebElement Choose_your_Payment;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='formRadio'])[1]/label")
    public WebElement Select_Address;
    
    
    //Messages
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Invalid Receiver Name.']")
    public WebElement Invalid_Name;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Invalid Mobile Number.']")
    public WebElement Invalid_Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' mobileRequired ']")
    public WebElement Mobile_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])[1]")
    public WebElement Pincode_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Invalid Pincode.']")
    public WebElement Invalid_Pincode;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()=' addressRequired ']")
    public WebElement Address_Msg;
    
    @FindBy(how = How.XPATH,using = "//img[contains(@src,'assets/images/cancel-black.svg')]")
    public WebElement Close_Address;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Submit ']")
    public WebElement Submit;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Save']")
    public WebElement Save;

	public Checkout_Page_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	

}
