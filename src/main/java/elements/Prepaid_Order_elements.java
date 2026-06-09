package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Prepaid_Order_elements {
 
    
    @FindBy(how = How.XPATH,using = "//*[@class='globalCartSizeSelctionDiv globalCartSizeSelctionDivActive']")
    public WebElement Popular_Filter;
    
    @FindBy(how = How.XPATH,using = "//*[@class='globalCartSizeSelctionDiv globalCartSizeSelctionDivActive']/div[2]")
    public WebElement Low_to_High;
    
    @FindBy(how = How.XPATH,using = "//*[@class='form-select ng-untouched ng-pristine ng-valid']/option[3]")
    public WebElement High_To_Low;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='listImageView'])[2]")
    public WebElement Product;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='size-swatch'])[1]")
    public WebElement Product_Size1;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='size-swatch'])[2]")
    public WebElement Product_Size2;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='size-swatch'])[3]")
    public WebElement Product_Size3;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='size-swatch'])[4]")
    public WebElement Product_Size4;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='size-swatch'])[5]")
    public WebElement Product_Size5;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-pincode']")
    public WebElement Pincode;
    
    @FindBy(how = How.XPATH,using = "//*[text()='go']")
    public WebElement Pincode_Check_Btn;
    
    @FindBy(how = How.XPATH,using = "//*[@id='anc-addCart']")
    public WebElement Add_To_CartBtn;
    
    @FindBy(how = How.XPATH,using = "//*[@class='headerCart imgSprite']")
    public WebElement Cart_Icon;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Checkout']")
    public WebElement Checkout_Btn;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='col-12 col-md-12 col-lg-12 smooth-slider-inner'])[1]/div/div/div/input")
    public WebElement Select_Address;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Continue to Payment']")
    public WebElement Continue_to_Payment;
    
    @FindBy(how = How.XPATH,using = "//*[@class='commonBtn globalCheckOut']")
    public WebElement Check_out;
    
    @FindBy(how = How.XPATH,using = "//*[@id='netbanking']")
    public WebElement Choose_your_Mode_of_Payment;

    
    @FindBy(how = How.XPATH,using = "//span[contains(text(),'Continue')]")
    public WebElement Continue;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()=' COD ']")
    public WebElement PaymentOption;
    
    @FindBy(how = How.XPATH,using = "//*[@id='anc-payNow']")
    public WebElement Pay_btn;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Place Order']")
    public WebElement Pay_btn_cod;
    
    
    @FindBy(how = How.XPATH,using = "//*[@class='button']")
    public WebElement Proceed_payment_btn;
    
    @FindBy(how = How.XPATH,using = "(//*[@id='codBox'])")
    public WebElement Select_payment_method;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Kotak']")
    public WebElement Select_bank;
    
    @FindBy(how = How.XPATH,using = "//*[@id='contact']")
    public WebElement Enter_Mobilenumber_payment;
    
    @FindBy(how = How.XPATH,using = "//*[@class='button']")
    public WebElement Proceed_btn_payment;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Netbanking']")
    public WebElement Select_Netbanking_payment;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Kotak']")
    public WebElement Select_Kotak_payment;
    
    @FindBy(how = How.XPATH,using = "//*[@class='button']")
    public WebElement Pay_btn_payment;
    
    @FindBy(how = How.XPATH,using = "//*[@class='success']")
    public WebElement Success_btn_payment;
    
    
    @FindBy(how = How.XPATH,using = "//*[text()='Success']")
    public WebElement Success_payment_btn;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='svelte-19i4kj7'])[1]")
    public WebElement Click_User;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='close'])[2]")
    public WebElement Close_payment_popup;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Thank you for Your order!']")
    public WebElement ThankYou;
    
	public Prepaid_Order_elements(WebDriver driver) {
       PageFactory.initElements(driver, this);
	}
	
	

}
