package BK_FE_Scripts;

import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Login_elements;
import com.klm.elements.PDP_Elements;
import com.klm.elements.Prepaid_Order_elements;
import com.klm.elements.Thank_you_Page_Elements;
import utils.CommonUtils;

public class Thank_You_Page extends BaseSetup  {
	//public WebDriver driver;
	public Thank_you_Page_Elements Tyelements;
	public Prepaid_Order_elements elements;
	public Login_elements login_elements;

	@BeforeTest
	public void setUp() {
		CommonUtils.ui_login();
		CommonUtils.ModuleName="PrepaidOrder";
		CommonUtils.Reports("PrepaidOrder.html", "PrepaidOrder");
		elements=PageFactory.initElements(driver, Prepaid_Order_elements.class);
		Tyelements=PageFactory.initElements(driver, Thank_you_Page_Elements.class);
		login_elements=PageFactory.initElements(driver, Login_elements.class);

	}
	@Test(priority = 1)
	public void Placing_Order() throws InterruptedException {
		CommonUtils.implicit_Wait(8);
		login_elements.Sign_in.click();//sign in click
		//login_elements.Login_With_Password.click();
		login_elements.Email.sendKeys("sasikanth.v@revalsys.in");//username
		login_elements.Password.sendKeys("password");//password
		login_elements.Login.click();//Sign In
		CommonUtils.implicit_Wait(5);
		driver.get("https://wsi.revalsys.com/womens/watches/stainless-steel-watches");
		CommonUtils.implicit_Wait(4);
		elements.Popular_Filter.click();//price filter
		CommonUtils.implicit_Wait(2);
		CommonUtils.scrolldown(500);
		CommonUtils.implicit_Wait(2);

		elements.Low_to_High.click();
		Thread.sleep(3000);
		elements.Product.click();//click on product
		CommonUtils.implicit_Wait(2);
		driver.navigate().refresh();
		CommonUtils.implicit_Wait(2);
		/*try {
			elements.Product_Size1.click();//select size
		}
		catch(Exception e) {

		}
		CommonUtils.implicit_Wait(2);
		try {
			elements.Product_Size2.click();//select size

		}
		catch(Exception e) {

		}
		CommonUtils.implicit_Wait(2);
		try {
			elements.Product_Size3.click();//select size

		}
		catch(Exception e) {

		}
		CommonUtils.implicit_Wait(2);


		try {
			elements.Product_Size4.click();//select size

		}
		catch(Exception e) {

		}*/
		CommonUtils.implicit_Wait(2);
		CommonUtils.scrolldown(500);

		CommonUtils.implicit_Wait(1);

		elements.Pincode.sendKeys("530001");//Pincode textbox
		CommonUtils.implicit_Wait(2);
		elements.Pincode_Check_Btn.click();//Check button
		CommonUtils.implicit_Wait(4);
		CommonUtils.scroll_up(driver);
		elements.Add_To_CartBtn.click();//add to cart
		CommonUtils.implicit_Wait(1);

		elements.Cart_Icon.click();//cart
		CommonUtils.implicit_Wait(1);
		elements.Checkout_Btn.click();//checkout
		elements.Select_Address.click();
		CommonUtils.scrolldown(15);
		elements.Continue_to_Payment.click();
		CommonUtils.implicit_Wait(5);
		//select payment
		elements.Select_payment_method.click();
		CommonUtils.implicit_Wait(5);
		//click on make payment
		elements.Pay_btn.click();
		CommonUtils.implicit_Wait(5);
		//Should Update after develop the Ui
		driver.switchTo().frame(0);
		

		try {
			elements.Enter_Mobilenumber_payment.isDisplayed();
			CommonUtils.implicit_Wait(2);

		}catch(Exception e) {

		}
	}
	
	@Test(priority = 2)
	public void Thank_You_Pages_Without_Enter_mobile_No() throws IOException {
		Tyelements.Mobile.sendKeys("");
		Tyelements.Agree.click();
		CommonUtils.implicit_Wait(2);
		String Message=Tyelements.Mobile_No_Msg.getText();
		System.out.println("Without Enter Mobile No:"+Message);
		Assert.assertEquals(Message, "Please enter a valid contact number");
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Mobile_No_Msg, "TC_001", "Validation message is Displaying", "Validation message is Not Displaying");
	}
	@Test(priority = 3)
	public void Enter_LessThan_10_Digits() throws IOException {
		Tyelements.Mobile.sendKeys("98745");
		Tyelements.Agree.click();
		CommonUtils.implicit_Wait(3);
		String Message=Tyelements.Invalid_Mobile_No.getText();
		System.out.println("Invalid Mobile No:"+Message);
		Assert.assertEquals(Message, "Please enter a valid contact number");
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Invalid_Mobile_No, "TC_002", "Invalid Mobile No Message is Displaying", "Validation message is not Displaying");
	}
	@Test(priority = 4)
	public void enter_MoreThan_10_Digits() throws IOException {
		Tyelements.Mobile.clear();
		Tyelements.Mobile.sendKeys("9874563214569");
		Tyelements.Agree.click();
		CommonUtils.implicit_Wait(3);
		String Message=Tyelements.Invalid_Mobile_No.getText();
		System.out.println("Invalid Mobile No:"+Message);
		Assert.assertEquals(Message, "Please enter a valid contact number");
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Mobile, "TC_003", "Mobile No Field is Not Accepting More than 10 Digits", "Mobile No Field is Accepting more than 10 Digits");
	}
	@Test(priority = 5)
	public void enter_Alphabets_mobileNO() throws IOException {
		Tyelements.Mobile.clear();
		Tyelements.Mobile.sendKeys("ABCD");
		CommonUtils.implicit_Wait(3);
		String Mobile_Data = Tyelements.Mobile.getAttribute("value");
		System.out.println("Mobile :"+Mobile_Data);
		Assert.assertEquals(Mobile_Data, "");
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Mobile, "TC_004", "Mobile No Field is Not Accepting Alphabets", "Mobile No Field is Accepting Alphabets");
	}
	@Test(priority = 6)
	public void enter_SpecialCharacters_InMobileNo() throws IOException {
		Tyelements.Mobile.clear();
		Tyelements.Mobile.sendKeys("@#$%^&");
		CommonUtils.implicit_Wait(3);
		String Mobile_Data = Tyelements.Mobile.getAttribute("value");
		System.out.println("Mobile :"+Mobile_Data);
		Assert.assertEquals(Mobile_Data, "");
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Mobile, "TC_005", "Mobile No Field is Not Accepting Special Characters", "Mobile No Field is Accepting Special Characters");
	}
	@Test(priority = 7)
	public void enter_Mobile_No_Start_With_0_5() throws IOException {
		Tyelements.Mobile.clear();
		Tyelements.Mobile.sendKeys("012345");
		CommonUtils.implicit_Wait(3);
		String Message=Tyelements.Invalid_Mobile_No.getText();
		System.out.println("Invalid Mobile No:"+Message);
		Assert.assertEquals(Message, "Please enter a valid contact number");
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Invalid_Mobile_No, "TC_006", "Invalid Mobile No Message is Displaying", "Validation message is not Displaying");
	}
	@Test(priority = 8)
	public void enter_Mobile_Number_StartWith_6_9() throws IOException {
		Tyelements.Mobile.clear();
		Tyelements.Mobile.sendKeys("6874563214");
		CommonUtils.implicit_Wait(3);
		Tyelements.Agree.click();
		CommonUtils.implicit_Wait(3);
		String Message=elements.Select_Netbanking_payment.getText();
		System.out.println("Success Message:"+Message);
		Assert.assertEquals(Message, "Netbanking");
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, elements.Select_Netbanking_payment, "TC_007", "Success Message is Displaying", "Success Message is Not Dispalying");
	}
	@Test(priority = 9)
	public void Shipping_Address() throws IOException {
		elements.Select_Netbanking_payment.click();
		elements.Select_Kotak_payment.click();
		elements.Pay_btn_payment.click();
		String mainWindowHandle = driver.getWindowHandle();
		for (String childWindowHandle : driver.getWindowHandles()) {
			  //If window handle is not main window handle then close it 
			  if(!childWindowHandle.equals(mainWindowHandle)){
			  driver.switchTo().window(childWindowHandle);
			  // Close child windows
			  elements.Success_payment_btn.click();
			  //driver.close(); 
			  }
			}
	
		

			//switch back to main window
			driver.switchTo().window(mainWindowHandle);
			CommonUtils.implicit_Wait(3);
			CommonUtils.scroll_down(driver);
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Address, "TC_008", "Shipping and Delivery Address is Displaying", "Shipping and Delivery Address is Not Displaying");
	}
	@Test(priority = 10)
	public void Order_Summary() throws IOException {
		CommonUtils.scroll_down(driver);
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Order_Summary, "TC_009", "Order Summary Details is Displaying", "Order Summary Details is Not Dispalying");
	}
	@Test(priority = 11)
	public void check_Continue_Shipping() throws IOException {
		CommonUtils.scrollTOElement(Tyelements.Continue_shopping, driver);
		CommonUtils.scroll_up(driver);
		CommonUtils.implicit_Wait(3);
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Continue_shopping, "TC_010", "Continue Shopping is Displaying", "Continue Shopping is not Displaying");
	}
	@Test(priority = 12)
	public void Continue_Shopping() throws IOException {
		Tyelements.Continue_shopping.click();
		CommonUtils.implicit_Wait(3);
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, Tyelements.Home_Page, "TC_011", "It's Navigating to Home Page", "it's Not Navigating to the Home Page");
	}

}
