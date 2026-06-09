package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public  class UI_Elements {
	
	@FindBy(how = How.ID,using="input-loginEmail")
	public WebElement Username;
	
	@FindBy(how = How.XPATH,using="//*[@name='password']")
	public WebElement Password;
	
	@FindBy(how = How.XPATH,using="//*[text()='Login']")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using="//*[text()='Add To Bag']")
	public WebElement AddToCart;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Go To Cart']")
	public WebElement Go_To_Bag;
	
	@FindBy(how = How.XPATH,using="//*[@class='form-select custom-select ng-untouched ng-pristine ng-valid']")
	public WebElement QtyPlus;
	
	@FindBy(how = How.XPATH,using="//*[@id='promo']")
	public WebElement PromoCode;
	
	@FindBy(how = How.XPATH,using="//*[text()='Submit']")
	public WebElement Submit;
	
	@FindBy(how = How.XPATH, using = "//*[@id='anc-cartUrl-0']")
	public WebElement CartProductTitle;
	
	@FindBy(how = How.XPATH, using = "(//*[@id='UnitPrice-0'])[2]")
	public WebElement CartProductPrice;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='skuCodecolor'])[1]")
	public WebElement ProductCodeinCart;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='btn redBtn'])[1]")
	public WebElement CheckoutinCart;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Subtotal']/following::div[1]/span[1]/span[1]")
	public WebElement SubtotalinCart;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Shipping ']/following::div[1]/span")
	public WebElement ShippinginCart;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Coupon Discount ']/following::div[1]/span/label")
	public WebElement CouponDiscountinCart;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Order Total ']/following::div[1]/span")
	public WebElement OrderTotalinCart;
	
	@FindBy(how = How.XPATH, using = "//*[@class='qtyMinus']")
	public WebElement CartQtyMinus;
	
	@FindBy(how = How.XPATH, using = "(//*[text()=' Remove '])[1]")
	public WebElement CartRemove1;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Remove Coupon']")
	public WebElement RemoveCoupon;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Invalid coupon code.']")
	public WebElement InvalidCoupon;
	
	@FindBy(how = How.XPATH, using = "//*[@class='alert alert-danger']")
	public WebElement NotSatisfied;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Continue']")
	public WebElement ContinuebuttoninCheckout;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Address'])[1]")
	public WebElement Address1inCheckout;
	
	@FindBy(how = How.XPATH, using = "//*[@alt='PAYU']")
	public WebElement PayU;
	
	@FindBy(how = How.XPATH, using = "//*[@class='commonBtn']")
	public WebElement MakePaymentbutton;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='pymtns-type-accordian']/li)[1]")
	public WebElement Creditcardoption;
	
	@FindBy(how = How.XPATH, using = "//*[@id='cardNumber']")
	public WebElement CardNumber;
	
	@FindBy(how = How.XPATH, using = "//*[@name='cardExpiry']")
	public WebElement CardExpiry;
	
	@FindBy(how = How.XPATH, using = "//*[@name='cardCvv']")
	public WebElement cardcvv;
	
	@FindBy(how = How.XPATH, using = "//*[@id='cardOwnerName']")
	public WebElement cardname;
	
	@FindBy(how = How.XPATH, using = "//*[@id='password']")
	public WebElement cardpassword;
	
	@FindBy(how = How.XPATH, using = "//*[text()='PROCEED']")
	public WebElement Proceedbutton;
	
	@FindBy(how = How.XPATH, using = "//*[@id='submitBtn']")
	public WebElement CardSubmitbutton;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' COD ']")
	public WebElement COD;
	
	@FindBy(how = How.XPATH, using = "//*[@class='canText']")
	public WebElement Captcha;
	
	@FindBy(how = How.XPATH, using = "//*[@title='refresh']")
	public WebElement CaptchaRefresh;
	
	@FindBy(how = How.ID, using = "captchaID")
	public WebElement CaptchaTextbox;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='col-12 orderplaced']/p)[1]")
	public WebElement OrderNumberinThankyou;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Prepaid']")
	public WebElement PrepaidText;
	
	@FindBy(how = How.XPATH, using = "//*[text()='COD']")
	public WebElement CODText;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='col-4 paymentMode']/span)[2]")
	public WebElement OrderTotalinThankyou;
	
	@FindBy(how = How.XPATH, using = "//*[@class='col-4 shippingAddress']/p")
	public WebElement AddressinThankyou;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Order Details']")
	public WebElement OrderDetailsbuttoninThankyou;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='order-place']/p/span)[1]")
	public WebElement OrderplacedDateinMyOrders;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='order-place']/p/span)")
	public WebElement OrderNumberinMyOrders;

	@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt shipping-box']/h3)[1]")
	public WebElement ProductTitleinMyOrders;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt w-33 shipping-box']/h3)[2]")
	public WebElement ProductTitleinMyOrders2;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt w-33 shipping-box']/p/span)[2]")
	public WebElement ProductCodeinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' Prepaid ']")
	public WebElement PrepaidTextinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[text()=' COD ']")
	public WebElement CODTextinMyOrders;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt order-price shipping-box orderDetailsPrice']/p)[1]")
	public WebElement PriceinMyOrders;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt order-price shipping-box orderDetailsPrice']/p)[2]")
	public WebElement PriceinMyOrders2;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Subtotal']/following::span[1]")
	public WebElement SubTotalinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Coupon Discount']/following::span[1]")
	public WebElement CouponDiscountinMyOrders;
	
	@FindBy(how = How.XPATH, using = "(//*[@class='order-total-box']/ul/li/span)[3]")
	public WebElement CartDiscountinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Shipping & Handling']/following::span[1]")
	public WebElement ShippingchargesinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[text()='COD Charges']/following::span[1]")
	public WebElement CODchargesinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[text()='Total']/following::span[1]")
	public WebElement OrderTotalinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[@class='w-33 shipping-box billdetails']/p[1]")
	public WebElement ShippingAddressinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[@class='order-product-dlt w-33 shipping-box']/p[3]/span[2]")
	public WebElement QuantityinMyOrders;
	
	@FindBy(how = How.XPATH, using = "//*[@class='order-product-dlt w-33 shipping-box']/p[2]/span[2]")
	public WebElement SizeinMyOrders;
	
	@FindBy(how = How.ID, using = "input-firstName")
	public WebElement FirstName;
	
	@FindBy(how = How.ID, using = "input-lastName")
	public WebElement LastName;
	
	@FindBy(how = How.ID, using = "input-appointmentMobile")
	public WebElement RegisterMobileNumber;
	
	@FindBy(how = How.ID, using = "input-signUpEmail")
	public WebElement RegisterEmail;
	
	@FindBy(how = How.ID, using = "input-signUpPassword")
	public WebElement RegisterPassword;
	
	@FindBy(how = How.XPATH, using = "//*[text()='SIGNUP']")
	public WebElement SignUp;
	
	@FindBy(how = How.XPATH, using = "(//*[text()='Sign Out'])[1]")
	public WebElement SignOut;
	
	
	@FindBy(how = How.XPATH, using = "//*[@id='mens/products']")
	public WebElement Home_Mens;
	


	@FindBy(how = How.XPATH, using = "(//*[@class='card-img-top'])[1]")
	public WebElement Home_Mens_First_Product;
	
	
	
}
