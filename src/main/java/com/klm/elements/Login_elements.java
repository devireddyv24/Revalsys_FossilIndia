package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Login_elements {
	@FindBy(how = How.XPATH,using = "(//*[text()=' Sign In'])")
	public WebElement Sign_in;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Continue with Password']")
	public WebElement Login_With_Password;
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='logOutBtn']")
	public WebElement Logout_btn;

	@FindBy(how = How.XPATH,using = "//*[@id='form1Example1']")
	public WebElement Email;

	@FindBy(how = How.XPATH,using = "//*[@id='form1Example2']")
	public WebElement Password;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Login'])[2]")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "//*[text()='My Account']")
	public WebElement MyAccount;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])[1]")
	public WebElement Email_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])[2]")
	public WebElement Password_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])[3]")
	public WebElement Access_Code_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Forgot password?']")
	public WebElement Forgot_Password;

	
	@FindBy(how = How.XPATH,using = "//*[text()=' invalidEmail ']")
	public WebElement Invalid_Email;
	
	@FindBy(how = How.XPATH,using = "//*[@class='error-msg invalid-feedback']")
	public WebElement Error_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' passwordInvalid '])")
	public WebElement Invalid_Username_Password;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	public WebElement Success_Message;
	

	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='email']")
	public WebElement Existing_UserEmail;

	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='password']")
	public WebElement Existing_UserPassword;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='accessCode']")
	public WebElement Existing_UserAccessCode;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Submit']")
	public WebElement Existing_UserLogin;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid Email.']")
	public WebElement Existing_UserInvalidEmail;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Order Status'])[1]")
	public WebElement OrderStatus;
	
	@FindBy(how = How.XPATH,using = "//*[@id='mens/products']")
	public WebElement Mens;
	
	public Login_elements(WebDriver	driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	

}
