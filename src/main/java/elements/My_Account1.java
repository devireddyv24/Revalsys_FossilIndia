package elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class My_Account1 {
	
	@FindBy(how = How.XPATH,using = "//*[@type='checkbox']")
    public WebElement Default_Address_CheckBox;
	
	@FindBy(how = How.XPATH,using = "//*[@class='btn btn-outline-primary w-100 router-link-active']")
    public WebElement Address_Cancel;
	
	 @FindBy(how = How.XPATH,using = "(//span[contains(text(),'Please fill out this field.')])[1]")
	  public WebElement First_Name_Msg; //updated by sachin
    
    @FindBy(how = How.XPATH,using = "//*[text()='My Account']")
    public WebElement MyAccount_Icon;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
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
    
    @FindBy(how = How.XPATH,using = "//*[text()='Update']")
    public WebElement Profile_Update;
    
    @FindBy(how = How.XPATH,using = "//*[text()='My Profile']")
    public WebElement MyProfile;
  
    @FindBy(how = How.XPATH,using = "(//*[text()='Add new Address'])")
    public WebElement Add_Address;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='account-link text-decoration-underline'])[2]")
    public WebElement edit_Address;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
    public WebElement edit_Address1;
    
    @FindBy(how = How.XPATH,using = "//*[@id='pin-code']")
    public WebElement pincode;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Please fill out this field. ']")
    public WebElement Pincode_txt;
    
    @FindBy(how = How.XPATH,using = "(//*[contains(text(),'INDIA - 500034 ')])[1]")
    public WebElement Pincode_Data;
    
    @FindBy(how = How.XPATH,using = "//*[@id='first-Name']")
    public WebElement First_Name;
    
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
    
    @FindBy(how = How.XPATH,using = "//*[text()='My Order List']")
    public WebElement Order_List;
    
    @FindBy(how = How.XPATH,using = "//*[@class='btn btn-primary w-100']")//updated by sachin
    public WebElement Address_Save_Btn;
    
    @FindBy(how = How.XPATH,using = "//*[@id='dataDismiss']")
    public WebElement Address_Close_icon;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Edit'])")
    public WebElement Edit_Address;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Edit'])[1]")
    public WebElement Edit_Existing_Address;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-receiverState']")
    public WebElement City;
    
    @FindBy(how = How.XPATH,using = "//*[@id='input-receiverCity']")
    public WebElement State;
    
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Updated Successfully'])")
    public WebElement Update_Sucessfully;
    
    
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])")
    public WebElement Pincode_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])")
    public WebElement Full_Name_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()=' Please fill out this field. '])")
    public WebElement Address_Msg;
    
    @FindBy(how = How.XPATH,using = "(//span[contains(text(),'Please fill out this field.')])[3]")
    public WebElement Mobile_Msg;
    
    @FindBy(how = How.XPATH,using = "(//span[contains(text(),'Please fill out this field.')])[2]")
    public WebElement lastname_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Invalid Mobile Number.']")
    public WebElement Invalid_Mobile_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[text()=' Invalid Pincode.']")
    public WebElement Invalid_Pincode;
    
    //My Profile Messages
    @FindBy(how = How.XPATH,using = "//*[text()='Please fill out this field.']")
    public WebElement Profile_First_Name_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Invalid First Name.'])")
    public WebElement Profile_Invalid_First_name_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Invalid Mobile Number.'])")
    public WebElement Profile_Invalid_Mobile_No_Msg;
    
    @FindBy(how = How.XPATH,using = "//*[@id='email']")
    public WebElement Email_Text;
    
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field.'])")
    public WebElement Profile_Mobile_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[@value='India'])")
    public WebElement Country;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Welcome! sailee']")
    public WebElement Welcome_text;
    
    //Add Address 
    
    @FindBy(how = How.XPATH,using = "//*[@title='Full Name']")
    public WebElement Address_Full_name;
    
    @FindBy(how = How.XPATH,using = "//*[@id='street-address']")
    public WebElement Address_street;
    
    
    @FindBy(how = How.XPATH,using = "//*[@id='phone-number']")
    public WebElement Address_PhoneNo;
    
    @FindBy(how = How.XPATH,using = "//*[text()='Please fill out this field.']")
    public WebElement Address_PhoneNo_msg;
    
    // Change Password
    
    @FindBy(how = How.XPATH,using = "//*[@id='current-password']")
    public WebElement Current_Password;
    
    @FindBy(how = How.XPATH,using = "//*[@id='new-password']")
    public WebElement New_Password;
    
    @FindBy(how = How.XPATH,using = "//*[@id='confirm-new-password']")
    public WebElement Confirm_Password;
    
    @FindBy(how = How.XPATH,using = "(//*[text()=' Please fill out this field.'])[1]")
    public WebElement Current_Password_Error_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()=' Please fill out this field.'])[2]")
    public WebElement New_Password_Error_Msg;
    
    @FindBy(how = How.XPATH,using = "(//*[@class='alert alert-danger']/span)[1]")
    public WebElement Confirm_Password_Error_msg;
   
    @FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
    public WebElement Password_Update_Sucessfully;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='My Account'])[1]")
    public WebElement My_Account;
    
    
    
    /////////////////////////
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])")
    public WebElement Pincode_Msgg;
    
 
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])[2]")
    public WebElement Address_Msgg;
    
    @FindBy(how = How.XPATH,using = "(//*[text()='Please fill out this field. '])")
    public WebElement Mobile_Msgg;
    
    
	public My_Account1(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	

}
