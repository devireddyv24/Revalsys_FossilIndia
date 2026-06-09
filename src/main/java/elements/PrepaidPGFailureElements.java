package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class PrepaidPGFailureElements {

	//Login 



	@FindBy(how = How.XPATH,using = "//*[@placeholder='First Name']")
	public WebElement First_Name;

	@FindBy(how = How.XPATH,using = "//*[@placeholder='Last Name']")
	public WebElement Last_Name;


	// category elements


	@FindBy(how = How.XPATH,using = "(//*[text()='Men'])[1]")
	public WebElement Main_category_Men;

	@FindBy(how = How.XPATH,using = "(//*[text()='Mechanical Watches'])[1]")
	public WebElement Sub_category_Mechanicalwatches;

	// filters

	@FindBy(how = How.XPATH,using = "(//*[@class='form-select ng-pristine ng-valid ng-touched'])")
	public WebElement Price_filter;


	@FindBy(how = How.XPATH,using = "(//*[text()=' Price Low to high'])[1]")
	public WebElement Low_to_high_filter;

	// size filters

	@FindBy(how = How.XPATH,using = "(//*[@class='size-variant-block'])/div[1]/a[1]/span[contains(text(),'S')]")
	public WebElement Size_S_filter;


	@FindBy(how = How.XPATH,using = "(//*[@class='size-variant-block'])/div/a/span[contains(text(),'M')]")
	public WebElement Size_M_filter;


	@FindBy(how = How.XPATH,using = "(//*[@class='size-variant-block'])/div[2]/a[1]/span[contains(text(),'L')][1]")
	public WebElement Size_L_filter;


	// pincode 

	@FindBy(how = How.XPATH,using = "(//*[@name='pdppincode'])")
	public WebElement Pincode;

	@FindBy(how = How.XPATH,using = "(//*[@class='btn btn-pinCodeCheck btn-sm'])")
	public WebElement Pincode_check_btn;

	@FindBy(how = How.XPATH,using = "(//*[@class='alert alert-success'])[1]")
	public WebElement Pincode_Success_msg1;

	@FindBy(how = How.XPATH,using = "(//*[@class='alert alert-success'])[2]")
	public WebElement Pincode_Success_msg2;

	@FindBy(how = How.XPATH,using = "//*[@id='anc-addCart']")
	public WebElement Add_To_CartBtn;

	@FindBy(how = How.XPATH,using = "//*[@alt='cart image']")
	public WebElement Cart_Icon;

	@FindBy(how = How.XPATH,using = "//*[text()='Proceed to Checkout']")
	public WebElement Checkout_Btn;

	@FindBy(how = How.XPATH,using = "(//*[@class='formRadio'])[1]/label")
	public WebElement Select_Address;

	@FindBy(how = How.XPATH,using = "//*[text()='Proceed to Payment']")
	public WebElement Continue_to_Payment;

	@FindBy(how = How.XPATH,using = "//*[@class='commonBtn globalCheckOut']")
	public WebElement Check_out;

	@FindBy(how = How.XPATH,using = "//*[@id='netbanking']")
	public WebElement Choose_your_Mode_of_Payment;


	@FindBy(how = How.XPATH,using = "//span[contains(text(),'Continue')]")
	public WebElement Continue;

	@FindBy(how = How.XPATH,using = "xpath")
	public WebElement PaymentOption;

	@FindBy(how = How.XPATH,using = "//*[text()='Make Payment']")
	public WebElement Pay_btn;

	@FindBy(how = How.XPATH,using = "//*[@class='button']")
	public WebElement Proceed_payment_btn;

	@FindBy(how = How.XPATH,using = "(//*[@id='wallet'])")
	public WebElement Select_payment_method;

	@FindBy(how = How.XPATH,using = "//*[text()='Kotak']")
	public WebElement Select_bank;


	@FindBy(how = How.XPATH,using = "//*[text()='Success']")
	public WebElement Success_payment_btn;

	@FindBy(how = How.XPATH,using = "(//*[@class='close'])[2]")
	public WebElement Close_payment_popup;

	@FindBy(how = How.XPATH,using = "(//*[text()='back'])")
	public WebElement Back_btn;

	@FindBy(how = How.XPATH,using = "//*[@id='modal-close']")
	public WebElement Cancel_transaction_btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Freecharge PayLater | UPI | Wallet']")
	public WebElement Freecharge;
	
	@FindBy(how = How.XPATH,using = "//*[text()='PROCEED']")
	public WebElement Proceed_paybtn;


	@FindBy(how = How.XPATH,using = "//*[contains(text(),'PAYMENT FAILURE')]")
	public WebElement Payment_failure_msg;













}
