package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class My_Account {
	
	 @FindBy(how = How.XPATH,using = "//*[@class='user_icon user_in']")
	    public WebElement MyAccount;
	 
    @FindBy(how = How.XPATH,using = "//*[text()='My Account']")
    public WebElement MyAccount_Icon;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Address'])//following::p/a")
    public WebElement My_Address_Tab;
   
    //My Profile elements
    @FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[2]")
    public WebElement Profile_Edit;
    
    @FindBy(how = How.XPATH,using = "//*[@id='first-name']")
    public WebElement Profile_First_Name;
    
    @FindBy(how = How.XPATH,using = "//*[@id='last-name']")
    public WebElement Profile_Last_Name;
    
    @FindBy(how = How.XPATH,using = "//*[@placeholder='Mobile Number  +91']")
    public WebElement Profile_Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Save']")
    public WebElement Profile_Save;
    
    @FindBy(how = How.XPATH,using = "//*[text()='My Profile']")
    public WebElement MyProfile;
  
    @FindBy(how = How.XPATH,using = "(//*[text()='Add new Address'])")
    public WebElement Add_Address;
    
    @FindBy(how = How.XPATH,using = "//*[@id='pin-code']")
    public WebElement pincode;
    
    
    
    @FindBy(how = How.XPATH,using = "//*[text()='pincodeRequired ']")
    public WebElement Pincode_txt;
    
    @FindBy(how = How.XPATH,using = "(//*[contains(text(),'vizag, TELANGANA, Hyderabad, India-500031')])[1]")
    public WebElement Pincode_Data;
    
    @FindBy(how = How.XPATH,using = "//*[@id='first-name']")
    public WebElement First_Name;
    
    @FindBy(how = How.XPATH,using = "//*[@id='first-Name']")
    public WebElement Address_First_Name;
    
    @FindBy(how = How.XPATH,using = "//*[@id='last-name']")
    public WebElement Last_Name;
    
    @FindBy(how = How.XPATH,using = "//*[@id='phone-number']")
    public WebElement Mobile;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-mobile']")
    public WebElement Mobile_Add_address;
    
    @FindBy(how = How.XPATH,using = "//*[@id='street-address']")
    public WebElement Address_txt;
    
    @FindBy(how = How.XPATH,using = "(//*[text()=' India - 500001 '])")
    public WebElement Customer_Address;
    
    @FindBy(how = How.XPATH,using = "//*[contains(text(),'Save')]")
    public WebElement Address_Save_Btn;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Update']")
    public WebElement Account_Update;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Cancel']")
    public WebElement Address_Cancel;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
    public WebElement Edit_Address;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-receiverState']")
    public WebElement City;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-receiverCity']")
    public WebElement State;
    
    
    
    
    
    
    @FindBy(how = How.XPATH,using = "(//span[contains(text(),'Please fill out this field. ')])[3]")
    public WebElement Pincode_Msg;
    
    @FindBy(how = How.XPATH,using = "(//span[contains(text(),'Please fill out this field. ')])[1]")
    public WebElement First_Name_Msg;
    
    @FindBy(how = How.XPATH,using = "(//span[contains(text(),'Please fill out this field. ')])[2]")
    public WebElement Address_Msg;
    
    @FindBy(how = How.XPATH,using = "(//span[contains(text(),'Please fill out this field. ')])[4]")
    public WebElement Mobile_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Please fill out this field. ']")
    public WebElement Address_Mobile_Msg;
   
    @FindBy(how = How.XPATH,using = "//*[text()=' Invalid Mobile Number.']")
    public WebElement Invalid_Mobile_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Invalid Pincode.']")
    public WebElement Invalid_Pincode;
    
    //My Profile Messages
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field.'])[1]")
    public WebElement Profile_First_Name_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Invalid First Name.'])")
    public WebElement Profile_Invalid_First_name_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Invalid Mobile Number.'])")
    public WebElement Profile_Invalid_Mobile_No_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Please fill out this field.']")
    public WebElement Profile_Mobile_Msg_R;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field.'])")
    public WebElement Profile_Mobile_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[@value='India'])")
    public WebElement Country;
    
    
    
    
    @FindBy(how = How.XPATH,using = "//*[@class='passwrd f-gold text-decoration-underline']")
	public WebElement Forget_Password;
	
	@FindBy(how = How.XPATH,using = "//*[@id='form1Example1']")
    public WebElement recovery_Email;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Send']")
	public WebElement Forget_Submit;
	
	@FindBy(how = How.XPATH,using = "//*[contains(text(),'Reset password link has been sent to your email.')]")
	public WebElement Success_Message;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter Password. ']")
	public WebElement Password_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' emailRequired ']")
	public WebElement Error_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='This EmailId is not registered with us.']")
	public WebElement Invalid_Email_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Forgot Password']")
	public WebElement Forget_Password_h;
	


	public My_Account(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	

}
