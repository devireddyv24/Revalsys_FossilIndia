package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class UI_Elements {

	@FindBy(how = How.XPATH,using = "//*[text()='My account/Login']") public WebElement Homepage_Login;
	
	@FindBy(how = How.XPATH,using = "//*[@type='email']") public WebElement Login_Email;
	
	@FindBy(how = How.XPATH,using = "//*[@type='password']") public WebElement Login_Password;
	
	@FindBy(how = How.XPATH,using = "//*[@class='btnLogin']") public WebElement Login_Login;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='kz-search-space'])[1]") public WebElement Search_Icon;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='headerSearchInner'])[1]/input") public WebElement Search_Field;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='linkHeaderCart'])[1]") public WebElement My_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='removeItemGlobal ng-star-inserted'])[1]") public WebElement Remove1_in_Cart;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' YOUR BAG IS EMPTY '])[1]") public WebElement YourBagisEmpty;
	
	@FindBy(how = How.XPATH,using = "//*[@class='cartGlobalClose']") public WebElement Close_Icon_in_MyBag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='pdpSizeLink'])[1]") public WebElement Size1_in_PDP;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Add to Bag'])[1]") public WebElement Add_To_Bag_in_PDP;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Move to Bag'])[1]") public WebElement Move_To_Bag_in_PDP;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-xs-12 homeCartProDetails'])[1]/h4") public WebElement Product1_Name_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-xs-12 homeCartProDetails'])[1]/span") public WebElement Product1_Price_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='globalCartSizeSelctionDiv'])[1]/div[1]") public WebElement Product1_Size_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='globalCartSizeSelctionDiv cartQtyDropDown'])[1]/div[1]") public WebElement Product1_Qty_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-xs-12 homeCartProDetails'])[2]/h4") public WebElement Product2_Name_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='col-xs-12 homeCartProDetails'])[2]/span") public WebElement Product2_Price_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='globalCartSizeSelctionDiv'])[2]/div[1]") public WebElement Product2_Size_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='globalCartSizeSelctionDiv cartQtyDropDown'])[2]/div[1]") public WebElement Product2_Qty_in_Bag;
	
	@FindBy(how = How.XPATH,using = "((//*[text()='Sub - Total '])/following-sibling::div)[1]") public WebElement SubTotal_in_Bag;
	
	@FindBy(how = How.XPATH,using = "((//*[text()='Shipping Charges '])/following-sibling::div)[1]") public WebElement ShippingCharges_in_Bag;
	
	@FindBy(how = How.XPATH,using = "((//*[text()='Total Amount'])/following-sibling::div)[1]") public WebElement Total_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Place Order'])") public WebElement PlaceOrder_in_Bag;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Proceed to payment '])") public WebElement ProceedToPayment_in_Checkout;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Net Banking'])") public WebElement NetBanking_PaymentMethod;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Pay now'])") public WebElement PayNow_in_Payment;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Wallet - PhonePe'])") public WebElement Phonepe_in_NetBanking_Payment;
	
	@FindBy(how = How.XPATH,using = "(//*[contains(text(),'Pay ₹')])[1]") public WebElement PayButton_in_NetBanking_Payment;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Success']") public WebElement Success_in_NetBanking_Payment;
	
	@FindBy(how = How.XPATH,using = "//*[@class='spnOrderNumber']") public WebElement OrderNumber_in_ThankYou;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Your Order Details']") public WebElement OrderDetails_in_ThankYou;
	
}