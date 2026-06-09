package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class User_Registration_Page_Elements {
	
	@FindBy(how = How.XPATH,using = "//*[@for = 'newuser']")
	public WebElement newuser;
	
	@FindBy (how = How.XPATH,using = "//*[@for = 'existinguser']")
	public WebElement existinguser;
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname = 'selectType'])[1]")
	public WebElement newuserradiobtn;
	
	@FindBy (how = How.XPATH,using = "(//*[@formcontrolname = 'selectType'])[2]")
	public WebElement existinguserradiobtn;
	
	@FindBy (how = How.XPATH,using = "//*[@formcontrolname='firstName']")
	public WebElement newuser_name;
	
	@FindBy (how = How.XPATH,using = "//*[@formcontrolname='email']")
	public WebElement email;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Email id already registered with us. ']")
	public WebElement email_already_registered;
	
	@FindBy (how = How.XPATH,using = "//*[text()='Email id not registered with us. ']")
	public WebElement email_not_registered;
	
	@FindBy (how = How.XPATH,using = "//*[@formcontrolname='mobile']")
	public WebElement newuser_mobile;
	
	@FindBy (how = How.XPATH,using = "//*[@formcontrolname='password']")
	public WebElement password;
	
	@FindBy (how = How.XPATH,using = "//*[@formcontrolname='accessCode']")
	public WebElement accesscode;
	
	@FindBy (how = How.XPATH,using = "//*[@type = 'submit']")
	public WebElement submit;
	
	@FindBy (how = How.XPATH,using = "//*[@id='notify-success']")
	public WebElement login_success_msg;
	
	

	

}
