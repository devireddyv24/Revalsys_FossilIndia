package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Register_Elements {
	@FindBy(how = How.XPATH,using = "//*[text()='Register']")
	public WebElement Register;

	
	@FindBy(how = How.XPATH,using = "(//*[@id='floatingSelect'])[1]")
	public WebElement Domaindropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='firstName'])")
	public WebElement First_Name;
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='name'])")
	public WebElement First_NameEdit;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid first name.']")
	public WebElement Invalidfirstname;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid first name.']")
	public WebElement InvalidfirstnameEdit;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please enter first name. ']")
	public WebElement blankfirstname;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid last name.']")
	public WebElement Invalidlastname;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid last name.']")
	public WebElement InvalidlastnamEdit;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please enter last name. ']")
	public WebElement blanklastname;
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid email address.']")
	public WebElement Invalidemail;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid email address.']")
	public WebElement InvalidemailEdit;
	
	

	@FindBy(how = How.XPATH,using = "//*[text()='Please enter email address.']")
	public WebElement blankemail;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Select state. ']")
	public WebElement blankstate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Select city. ']")
	public WebElement blankcity;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please select a role. ']")
	public WebElement blankroleEdit;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid company name.']")
	public WebElement Invalidcompany;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please Select domain. ']")
	public WebElement blankdomain;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid mobile number.']")
	public WebElement Invalidmobile;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid mobile number.']")
	public WebElement InvalidmobileEdit;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please enter valid mobile number. ']")
	public WebElement blankmobilnum;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please enter company name. ']")
	public WebElement blankcompany;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()=' 1 Capital Letter, 1 Small Letter, 1 Number, 1 Special Character, Min 8 and Max 16 Characters Allowed.']")
	public WebElement Invalidpassword;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please enter password. ']")
	public WebElement blankpassword;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Password Doesn't Match.']")
	public WebElement passwordmismatch;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid password']")
	public WebElement InvalidpasswordEdit;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please enter password. '])[2]")
	public WebElement blankrepeatpassword;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid account address.']")
	public WebElement Invalidadsress;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Please enter account address. ']")
	public WebElement blankaddress;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='surName'])")
	public WebElement Last_NameEdit;
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='lastName'])")
	public WebElement Last_Name;
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='companyName'])")
	public WebElement Companyname;
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='email']")
	public WebElement Email;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='floatingSelect'])[2]")
	public WebElement Statedropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='floatingSelect'])[3]")
	public WebElement Citydropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='phoneNumber'])")
	public WebElement PhonenumberEdit;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='mobile']")
	public WebElement Mobile;
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='password'])")
	public WebElement Password;
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='passwordRepeat'])")
	public WebElement ConfirmPassword;
	
	
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='accountAddress'])")
	public WebElement Accountaddress;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Create Account '])")
	public WebElement Createaccountbtn;
	

	@FindBy(how = How.XPATH,using = "(//*[text()=' Save '])")
	public WebElement Savebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Login '])")
	public WebElement Loginbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Login'])")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	public WebElement Success_Message;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-error']")
	public WebElement Error_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='edit'])")
	public WebElement Editbtn;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@placeholder='Search by Name, Email and Mobile number.'])")
	public WebElement Searchtxt;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Submit '])")
	public WebElement Searchbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Add User'])")
	public WebElement Adduserbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Cancel '])")
	public WebElement Cancelbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='role'])")
	public WebElement Roledropdown;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Please enter four or more characters. ']")
	public WebElement blanksearch;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Invalid Search. ']")
	public WebElement invalidsearch;
	
	public Register_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	

	


}
