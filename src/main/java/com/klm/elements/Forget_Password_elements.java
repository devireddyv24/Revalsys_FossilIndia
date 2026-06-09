package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Forget_Password_elements {

	@FindBy(how = How.XPATH,using = "(//*[text()='Forgot Password?'])")
	public WebElement Forget_Password;
	
	@FindBy(how = How.XPATH,using = "//*[@name='recoverEmail']")
    public WebElement recovery_Email;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Submit']")
	public WebElement Forget_Submit;
	
	@FindBy(how = How.XPATH,using = "//*[contains(text(),'Reset password link has been sent to your email.')]")
	public WebElement Success_Message;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter Password. ']")
	public WebElement Password_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' emailRequired ']")
	public WebElement Error_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[contains(text(),'This EmailId is not registered with us.')]")
	public WebElement Invalid_Email_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Forgot Password']")
	public WebElement Forget_Password_h;
	
	public Forget_Password_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}



}
