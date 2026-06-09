package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Login_elements {
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Login'])[2]")
	public WebElement Log_In;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Sign In'])")
	public WebElement Sign_In;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Continue with Password']")
	public WebElement Login_With_Password;
	
	@FindBy(how = How.XPATH,using = "//*[text()='No Thanks']")
	public WebElement No_Thanks;
	
	@FindBy(how = How.XPATH,using = "//*[@id='logOutBtn']")
	public WebElement Logout_btn;

	@FindBy(how = How.XPATH,using = "//*[@name='email']")
	public WebElement Email;

	@FindBy(how = How.XPATH,using = "//*[@name='password']")
	public WebElement Password;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Login'])[2]")
	public WebElement Login;
	
	@FindBy(how = How.XPATH,using = "//*[text()='My Account']")
	public WebElement MyAccount;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid login or password. Remember that password is case-sensitive. Please try again.']")
	public WebElement Email_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid login or password. Remember that password is case-sensitive. Please try again.']")
	public WebElement Password_Msg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid login or password. Remember that password is case-sensitive. Please try again.']")
	public WebElement Invalid_Email;
	
	@FindBy(how = How.XPATH,using = "//*[@class='error-msg invalid-feedback']")
	public WebElement Error_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid login or password. Remember that password is case-sensitive. Please try again. '])")
	public WebElement Invalid_Username_Password;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='notify-success'])")
	public WebElement Success_Message;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Login'])[1]")
	public WebElement Login_Heading;
	
	@FindBy(how = How.XPATH,using = "//*[text()='CREATE AN ACCOUNT']")
	public WebElement Careate_Acoount;

	public Login_elements(WebDriver	driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	

}
