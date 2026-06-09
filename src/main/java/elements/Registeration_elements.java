package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Registeration_elements {
	@FindBy(how = How.XPATH,using = "//*[text()='Sign In']")
	public WebElement Sign_in;

	
	@FindBy(how = How.XPATH,using = "(//*[text()='SIGN UP'])")
	public WebElement Register_link;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='firstName']")
	public WebElement First_Name_Fossilfnf;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='FirstName']")
	public WebElement First_Name_WSI;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='LastName']")
	public WebElement lAST_Name_WSI;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='email']")
	public WebElement Email_Fossilfnf;
	
	@FindBy(how = How.XPATH,using = "//*[@ID='input-email']")
	public WebElement Email_WSI;
	
	@FindBy(how = How.XPATH,using = "(//*[@ID='input-email'])[2]")
	public WebElement ConfirmEmail_WSI;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='mobile']")
	public WebElement Mobile_Fossilfnf;
	
	@FindBy(how = How.XPATH,using = "//*[@ID='form1Example2']")
	public WebElement Mobile_WSI;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='password']")
	public WebElement Password_Fossilfnf;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='password']")
	public WebElement Password_WSI;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='confirmPassword']")
	public WebElement ConfirmPassword_WSI;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='accessCode']")
	public WebElement AccessCode_Fossilfnf;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Access denied. '])")
	public WebElement InvalidAccessCode_Errmsg;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='submit'])")
	public WebElement SignUp_btn_Fossilfnf;
	
	

	@FindBy(how = How.XPATH,using = "//*[@id='input-firstName']")
	public WebElement First_Name;

	@FindBy(how = How.XPATH,using = "//*[@id='input-lastName']")
	public WebElement Last_Name;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='input-email'])[1]")
	public WebElement Email_Address;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='input-email'])[2]")
	public WebElement ConfirmEmail_Address;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-password']")
	public WebElement Password;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-confirmpwd']")
	public WebElement Confirm_Password;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='submit'])")
	public WebElement SignUp_btn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Logout'])")
	public WebElement Logout_btn;
	
	// Invalid Data
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])")
	public WebElement Please_fill_field_ErrMsg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid Email.'])")
	public WebElement Invalid_Email_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid Name.'])")
	public WebElement Invalid_FirstName_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' lastNameInvalid'])")
	public WebElement Invalid_LastName_Msg;
	

	@FindBy(how = How.XPATH,using = "(//*[text()=' The Password Must Have Atleast 8 Characters.'])")
	public WebElement Invalid_Password_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' The Password Must Have Atleast 8 Characters.'])[2]")
	public WebElement Invalid_ConfirmPassword_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	public WebElement Success_Message;
	// blank data
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' emailRequired '])")
	public WebElement Blank_Email_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='firstNameRequired '])")
	public WebElement Blank_First_Name_Msg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' lastNameRequired '])")
	public WebElement Blank_Last_Name_Msg;
	
	
	

	public Registeration_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	

	


}
