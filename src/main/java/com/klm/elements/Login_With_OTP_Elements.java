package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Login_With_OTP_Elements {
	@FindBy(how = How.XPATH,using = "//*[@type='email']")
	public WebElement Email;
	
	@FindBy(how = How.XPATH,using = "//*[text()='SEND OTP']")
	public WebElement Send_Otp_Btn;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='text'])[2]")
	public WebElement OTP_Txt;
	
	@FindBy(how = How.XPATH,using = "//*[text()='LOGIN']")
	public WebElement Sign_in_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Resend OTP']")
	public WebElement Resend_OTP_link;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Change Email']")
	public WebElement Change_link;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtUserName']")
	public WebElement UserName;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtPassword']")
	public WebElement Password;
	
	@FindBy(how = How.XPATH,using = "//*[@id='lnkbtnLogin']")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Site Activity'])[1]")
	public WebElement Site_Activity;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='EmailLog'])[1]")
	public WebElement Email_Log;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
	public WebElement Edit_1;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[2]")
	public WebElement Edit_2;
	
	@FindBy(how = How.XPATH,using = "//*[contains(text(),'Dear')]//following::tr/td/div/p/span[1]")
	public WebElement OTP_Text;
	
	@FindBy(how = How.XPATH,using = "//img[contains(@src,'assets/images/bk-MyAccount.svg')]")
	public WebElement My_Account;
	
	//Message
	@FindBy(how = How.XPATH,using = "//*[text()='Enter Email Address. ']")
	public WebElement EMail_Message;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid Email Address.']")
	public WebElement Invalid_Email_Address;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Email id not registered with us. ']")
	public WebElement Un_Registered_Email;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid OTP ']")
	public WebElement Invalid_OTP_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='OTP expired. Please click on Resend OTP. ']")
	public WebElement Invalid_OTP_MSg2;
	
	@FindBy(how = How.XPATH,using = "//*[text()='OTP Required ']")
	public WebElement OTP_Msg;
	
	

	public Login_With_OTP_Elements(WebDriver driver) {
	PageFactory.initElements(driver, this);	
	}
	
	

}
