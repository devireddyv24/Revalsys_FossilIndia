package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Forget_Password_elements {
	
	@FindBy(how = How.XPATH,using = "//*[text()='Forgot password?']")
	public WebElement Forget_Password;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='selectType'])[2]")
	public WebElement Existing_User_Radio_Btn;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='Email']")
    public WebElement recovery_Email;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Send']")
	public WebElement Forget_Submit;
	
	@FindBy(how = How.XPATH,using = "//*[contains(text(),'Request to Reset Your Password Received')]")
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
