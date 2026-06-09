package com.klm.elements;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
public class PrintInvoiceUIElements {
		//---------Homepage
		
		@FindBy(how = How.XPATH, using = "//*[@class='menuIcon']")
		public WebElement Menu;
		
		@FindBy(how = How.XPATH, using = "//*[@class='navBrand router-link-active']")
		public WebElement Homelogo;
		
		@FindBy(how = How.XPATH, using = "//*[@class='headerCart']")
		public WebElement CartIcon;
		
		@FindBy(how = How.XPATH, using = "//*[@class='headerCart']/span")
		public WebElement CartCount;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='mobileBanner'])[1]")
		public WebElement HomeBanner;
		
		@FindBy(how = How.XPATH, using = "//*[@class='form-control ng-untouched ng-pristine ng-invalid']")
		public WebElement NewLetterEmail;
		
		@FindBy(how = How.XPATH, using = "//*[@class='form-control ng-invalid ng-dirty ng-touched']")
		public WebElement NewLetterEmail2;
		
		@FindBy(how = How.XPATH, using = "//*[@class='btn btn-default']")
		public WebElement NewLetterSubmit;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Email Address. ']")
		public WebElement EnterNewLetterEmail;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Email Address. ']")
		public WebElement InvalidNewLetterEmail;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Successfully subscribed for newsletter.']")
		public WebElement NewsLetterSuccess;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' You have been already activated for newsletter subscription.']")
		public WebElement AlreadySubscribed;
		
		@FindBy(how = How.ID, using = "h4-title-0-company")
		public WebElement FooterCompany;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='anc-page-0'])[1]")
		public WebElement AboutUs;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='anc-page-1'])[1]")
		public WebElement ContactUs;
		
		@FindBy(how = How.XPATH, using = "//*[@id='h4-title-1-support']")
		public WebElement FooterSupport;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='anc-page-0'])[2]")
		public WebElement Privacypolicy;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='anc-page-1'])[2]")
		public WebElement TermsandConditions;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='anc-page-2'])[1]")
		public WebElement FAQs;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='anc-page-3'])[1]")
		public WebElement AffliateProgram;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='anc-page-4'])[1]")
		public WebElement ShippingandReturn;
		
		@FindBy(how = How.XPATH, using = "//*[text()='MVR']")
		public WebElement MVR;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='anc-page-0'])[3]")
		public WebElement Programming;
		
		@FindBy(how = How.XPATH, using = "//*[@class='revallogo']")
		public WebElement RevalLogo;
		
		@FindBy(how = How.XPATH, using = "//*[@title='Site Map']")
		public WebElement SiteMap;
		
		@FindBy(how = How.XPATH, using = "(//*[@title='Terms and Conditions'])[2]")
		public WebElement TermsAndConditions;
		
		//--------Menu
		
		@FindBy(how = How.XPATH, using = "(//*[@class='menuArrow wel-back-menu'])[1]")
		public WebElement Back;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='heading02'])[1]")
		public WebElement WelcomeHeading;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Sign in'])[1]")
		public WebElement SignIn;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Sign in'])[1]")
		public WebElement Register;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='headerFreeDeliveryMsg'])[1]")
		public WebElement FrreeDeliveryMessage;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='subMenuArrow'])[1]")
		public WebElement Category1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[1]")
		public WebElement Category1Sub1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[1]")
		public WebElement Category1Sub1Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[2]")
		public WebElement Category1Sub1Child2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[2]/h4")
		public WebElement Category1Sub2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[3]")
		public WebElement Category1Sub2Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[4]")
		public WebElement Category1Sub2Child2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='mobileSubHeading'])[1]")
		public WebElement CategoryMenuback;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='subMenuArrow'])[2]")
		public WebElement Category2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[3]/h4")
		public WebElement Category2Sub1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[5]")
		public WebElement Category2Sub1Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[6]")
		public WebElement Category2Sub1Child2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[7]")
		public WebElement Category2Sub1Child3;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[4]/h4")
		public WebElement Category2Sub2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[8]")
		public WebElement Category2Sub2Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[9]")
		public WebElement Category2Sub2Child2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[10]")
		public WebElement Category2Sub2Child3;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[5]/h4")
		public WebElement Category2Sub3;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[11]")
		public WebElement Category2Sub3Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[12]")
		public WebElement Category2Sub3Child2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='subMenuArrow'])[3]")
		public WebElement Category3;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[6]/h4")
		public WebElement Category3Sub1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[13]")
		public WebElement Category3Sub1Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[7]/h4")
		public WebElement Category3Sub2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[14]")
		public WebElement Category3Sub2Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[8]/h4")
		public WebElement Category3Sub3;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[15]")
		public WebElement Category3Sub3Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[16]")
		public WebElement Category3Sub3Child2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='subMenuArrow'])[4]")
		public WebElement Category4;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[9]/h4")
		public WebElement Category4Sub1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[17]")
		public WebElement Category4Sub1Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[18]")
		public WebElement Category4Sub1Child2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[19]")
		public WebElement Category4Sub1Child3;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[20]")
		public WebElement Category4Sub1Child4;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[21]")
		public WebElement Category4Sub1Child5;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[22]")
		public WebElement Category4Sub1Child6;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[10]/h4")
		public WebElement Category4Sub2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[23]")
		public WebElement Category4Sub2Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[24]")
		public WebElement Category4Sub2Child2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[25]")
		public WebElement Category4Sub2Child3;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[26]")
		public WebElement Category4Sub2Child4;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[27]")
		public WebElement Category4Sub2Child5;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='megamenu-column'])[11]/h4")
		public WebElement Category4Sub3;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='meganav-item'])[28]")
		public WebElement Category4Sub3Child1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='subMenuArrow'])[5]")
		public WebElement GoldPlan;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='navLink Book-Appointment'])[1]")
		public WebElement BookAppointmentinMenu;
		
		//---------Login page
		
		@FindBy(how = How.XPATH, using = "//*[text()='Continue with Password']")
		public WebElement LoginwithPassword;
		
		@FindBy(how = How.ID, using = "input-Email")
		public WebElement Email;

		@FindBy(how = How.XPATH, using = "//*[@placeholder='Password']")
		public WebElement Password;
		
		@FindBy(how = How.XPATH, using = "//*[text()='LOGIN']")
		public WebElement Submit;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Login with OTP']")
		public WebElement LoginwithOTP;
		
		@FindBy(how = How.ID, using = "input-appointmentMobile")
		public WebElement MobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()='request OTP']")
		public WebElement RequestOTP;
		
		@FindBy(how = How.XPATH, using = "//*[@class='forgot-password']")
		public WebElement ForgotPassword;
		
		@FindBy(how = How.XPATH, using = "//*[@class='loginFb']")
		public WebElement LoginWithFaceBook;
		
		@FindBy(how = How.XPATH, using = "//*[@class='loginFb gooPlus']")
		public WebElement LoginWithGoogle;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Register Now']")
		public WebElement RegisterNow;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Mobile Number. ']")
		public WebElement EnterMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Mobile Number. ']")
		public WebElement InvalidMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' OTP sending failed. ']")
		public WebElement OTPSendingFailed;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Member not available. ']")
		public WebElement MemberNotAvailable;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Your Email or Mobile Number ']")
		public WebElement EnterYourEmail;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Password. ']")
		public WebElement EnterPassword;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Correct Email or Mobile Number! ']")
		public WebElement EnterCorrectEmail;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' The Password Must Have Atleast 8 Characters. ']")
		public WebElement PasswordMustbe8;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid user name or password. ']")
		public WebElement InvalidUserNameorPassword;
		
		//Forgot Password page
		
		@FindBy(how = How.ID, using = "anc-recoverEmail")
		public WebElement EnterEmail;
		
		@FindBy(how = How.ID, using = "anc-forgotPwd")
		public WebElement Submitbutton;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Email Address. ']")
		public WebElement EnterEmailAddress;

		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Email Address.']")
		public WebElement InvalidEmailAddress;
		
		@FindBy(how = How.XPATH, using = "//*[@class='error-msg']")
		public WebElement EmailNotRegistered;
		
		@FindBy(how = How.XPATH, using = "//*[@class='error-msg']")
		public WebElement MailSendingFailed;
		
		@FindBy(how = How.XPATH, using = "//*[@class='heading03']")
		public WebElement Titletext;
		
		//Registration page
		
		@FindBy(how = How.ID, using = "input-firstName")
		public WebElement FirstName;
		
		@FindBy(how = How.ID, using = "input-lastName")
		public WebElement LastName;
		
		@FindBy(how = How.ID, using = "input-appointmentMobile")
		public WebElement RegisterMobileNumber;
		
		@FindBy(how = How.ID, using = "input-signUpEmail")
		public WebElement RegisterEmail;
		
		@FindBy(how = How.ID, using = "input-signUpPassword")
		public WebElement RegisterPassword;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter First Name. ']")
		public WebElement EnterFirstName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Last Name. ']")
		public WebElement EnterLastName;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Mobile Number. ']")
		public WebElement EnterRegisterMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Email Address. ']")
		public WebElement RegisterEmailAddress;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Password.']")
		public WebElement EnterRegisterPassword;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid First Name.']")
		public WebElement InvalidFirstName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Last Name.']")
		public WebElement InvalidLastName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Mobile Number.']")
		public WebElement RegisterInvalidMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Email Address.']")
		public WebElement RegisterInvalidEmailAddress;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' The Password Must Have Atleast 8 Characters.']")
		public WebElement RegisterPasswordMustbe8;
		
		@FindBy(how = How.XPATH, using = "//*[text()='SIGNUP']")
		public WebElement SignUp;
		
		@FindBy(how = How.XPATH, using = "//*[@class='loginFb']")
		public WebElement SignUpwithFacebook;

		@FindBy(how = How.XPATH, using = "//*[@class='loginFb gooPlus']")
		public WebElement SignUpwithGoogle;
		
		@FindBy(how = How.XPATH, using = "//*[text()='LOGIN']")
		public WebElement Login;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Email id already registered with us. ']")
		public WebElement EmailIDAlreadyRegistered;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Mobile number already registered with us. ']")
		public WebElement MobileNumberAlreadyRegistered;
		
		
		//--------My Account
		
		@FindBy(how = How.XPATH, using = "(//*[@class='profile-box']/p)[1]")
		public WebElement UserFirstName;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='profile-box']/p)[2]")
		public WebElement UserLastName;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='profile-box']/p)[3]")
		public WebElement UserEmail;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='profile-box']/p)[4]")
		public WebElement UserMobile;
				
		@FindBy(how = How.XPATH, using = "//*[text()=' Edit ']")
		public WebElement Edit;		
			
		@FindBy(how = How.ID, using = "first_name")
		public WebElement EditFirstName;
		
		@FindBy(how = How.ID, using = "last_name")
		public WebElement EditLastName;
		
		@FindBy(how = How.XPATH, using = "//*[@id='email']")
		public WebElement EditEmail;
		
		@FindBy(how = How.XPATH, using = "//*[@id='mobile']")
		public WebElement EditMobileNumber;
			
		@FindBy(how = How.XPATH, using = "//*[text()='save']")
		public WebElement Save;	
				
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter First Name. ']")
		public WebElement ProfileEnterFirstName;	
			
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Last Name. ']")
		public WebElement ProfileEnterLastName;	
				
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Mobile Number. ']")
		public WebElement ProfileEnterMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid First Name.']")
		public WebElement ProfileInvalidFirstName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Last Name.']")
		public WebElement ProfileInvalidLastName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Mobile Number.']")
		public WebElement ProfileInvalidMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()='First Name*']")
		public WebElement EditProfile;
		
		//-----------------------------Change Password
		
		@FindBy(how = How.ID, using = "input-oldPwd")
		public WebElement OldPassword;
		
		@FindBy(how = How.XPATH, using = "//*[@id='password']")
		public WebElement NewPassword;
		
		@FindBy(how = How.ID, using = "password_confirmation")
		public WebElement ConfirmPassword;
		
		@FindBy(how = How.ID, using = "anc-submit")
		public WebElement Update;
		
		@FindBy(how = How.XPATH, using = "(//*[text()=' Enter Password.'])[1]")
		public WebElement EnterOldPassword;
		
		@FindBy(how = How.XPATH, using = "(//*[text()=' Enter Password.'])[2]")
		public WebElement EnterNewPassword;
		
		@FindBy(how = How.XPATH, using = "(//*[text()=' Enter Password.'])[3]")
		public WebElement EnterConfirmPassword;
		
		@FindBy(how = How.XPATH, using = "(//*[text()=' The Password Must Have Atleast 8 Characters.'])[1]")
		public WebElement OldPasswordmustbe8;
		
		@FindBy(how = How.XPATH, using = "(//*[text()=' The Password Must Have Atleast 8 Characters.'])[2]")
		public WebElement NewPasswordmustbe8;
		
		@FindBy(how = How.XPATH, using = "(//*[text()=' The Password Must Have Atleast 8 Characters.'])[3]")
		public WebElement ConfirmPasswordmustbe8;
		
		@FindBy(how = How.XPATH, using = "(//*[text()=\"Password Doesn't Match.\"])[1]")
		public WebElement Passworddoesnotmatch;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='New password must be different with current password.'])[1]")
		public WebElement NewPasswordshouldbedifferent;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Invalid current password.'])[1]")
		public WebElement Invalidcurrentpassword;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' CHANGE PASSWORD ']")
		public WebElement ChangepasswordTitle;
		
		//--------Search
		
		@FindBy(how = How.XPATH, using = "//*[@class='headerSearchMobile']")
		public WebElement SearchIcon;
		
		@FindBy(how = How.ID, using = "input-searchText")
		public WebElement Searchbox;
		
		@FindBy(how = How.XPATH, using = "//*[@class='headerbtnSearch']")
		public WebElement Searchbutton;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Your search returns �0� results. ']")
		public WebElement NoResults;
		
		@FindBy(how = How.XPATH, using = "//*[@class='product-cnt']")
		public WebElement SearchName;
		
		//---------My Address
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Add New ']")
		public WebElement AddNew;
		
		@FindBy(how = How.ID, using = "input-firstName")
		public WebElement AddressFirstName;
		
		@FindBy(how = How.ID, using = "input-signUpEmail")
		public WebElement AddressEmail;
		
		@FindBy(how = How.ID, using = "input-mobile")
		public WebElement AddressMobile;
		
		@FindBy(how = How.ID, using = "textarea-address")
		public WebElement AddressAddress;
		
		@FindBy(how = How.ID, using = "input-pinCode")
		public WebElement AddressPincode;
		
		@FindBy(how = How.XPATH, using = "//*[@class='form-control']")
		public WebElement AddressCountry;
		
		@FindBy(how = How.ID, using = "input-receiverState")
		public WebElement AddressState;
		
		@FindBy(how = How.ID, using = "input-chkwork1")
		public WebElement AddressDefault;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Save']")
		public WebElement AddressSave;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Name Required. ']")
		public WebElement AddressNameRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Mobile Number. ']")
		public WebElement AddressNumberRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Address. ']")
		public WebElement AddressRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Pincode. ']")
		public WebElement AddressPincodeRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Name.']")
		public WebElement AddressInvalidName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Mobile Number.']")
		public WebElement AddressInvalidNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Address.']")
		public WebElement AddressInvalidAddress;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Invalid Pincode.']")
		public WebElement AddressInvalidPincode;
		
		@FindBy(how = How.ID, using = "dataDismiss")
		public WebElement AddressDataDismiss;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='cust-name'])[1]")
		public WebElement AddedAddressName;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='customer-address'])[1]/p")
		public WebElement AddedAddress;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='edit-my-address'])[1]")
		public WebElement EditAddress;
		
		@FindBy(how = How.XPATH, using = "(//*[@title='Delete Address'])[1]")
		public WebElement RemoveAddress;
		
		//----------My Wishlist
		
		@FindBy(how = How.XPATH, using = "//*[text()=' My Wishlist ']")
		public WebElement WishlistText;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='fa fa-heart-o'])[1]")
		public WebElement WishlistIcon;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='fa fa-heart-o'])[2]")
		public WebElement Wishlist1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='heading'])[1]/a")
		public WebElement WishlistItemName;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='sprite3 close-wishlist'])[1]")
		public WebElement WishlistItemRemove;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Select Size'])[1]")
		public WebElement WishlistSize;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='FreeSize '])[1]")
		public WebElement WishlistSize1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[1]")
		public WebElement WishlistMove;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Select Size'])[1]")
		public WebElement WishlistSelectSize;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='image-loaded'])[1]")
		public WebElement WishlistProductImage;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='wishlist-price']/p)[1]")
		public WebElement WishlistProductPrice;
		
		//------Cart
		
		@FindBy(how = How.XPATH, using = "//*[@id='anc-cartUrl-0']")
		public WebElement CartProductTitle;
		
		@FindBy(how = How.XPATH, using = "//*[@id='anc-cartUrl-1']")
		public WebElement CartProductTitle2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='form-control cartSelect ng-untouched ng-pristine ng-valid'])[1]")
		public WebElement CartProductSize;
		
		@FindBy(how = How.XPATH, using = "(//*[text()=' Remove '])[1]")
		public WebElement CartRemove1;
		
		@FindBy(how = How.ID, using = "anc-wishList-0")
		public WebElement CartMovetoWishlist;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='DiscPrice-0'])/div[1]")
		public WebElement CartProductPrice;
		
		@FindBy(how = How.XPATH, using = "(//*[@id='DiscPrice-1'])/div[1]")
		public WebElement CartProductPrice2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='skuCodecolor'])[1]")
		public WebElement ProductCodeinCart;
		
		@FindBy(how = How.XPATH,using = "(//*[@class='formRadio'])[1]/label")
		public WebElement select_Address;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Proceed to Checkout']")
		public WebElement CheckoutinCart;
		
		@FindBy(how = How.XPATH, using = "//*[@class='notify-error']")
		public WebElement Cart25Error;
		
		@FindBy(how = How.XPATH, using = "//*[text()='You cannot order more than 25 products (total quantity) for prepaid order.']")
		public WebElement Cart25ErrorinCheckout;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='d-flex justify-content-between align-items-center py-2'])/div[2]/span")
		public WebElement SubtotalinCart;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='col-5 cart-grid-cell float-right'])[2]/span")
		public WebElement DiscountinCart;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='col-5 cart-grid-cell float-right'])[3]/span")
		public WebElement ShippinginCart;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='f-bold d-flex justify-content-between align-items-center py-2'])/div[2]/span")
		public WebElement OrderTotalinCart;
		
		@FindBy(how = How.XPATH, using = "//img[contains(@src,'assets/images/Bk-Bag.svg')]")
		public WebElement CartHeader;
		
		@FindBy(how = How.XPATH, using = "//*[@class='headerCart']/span")
		public WebElement CartHeaderCount;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Your Cart is empty.']")
		public WebElement YourCartisEmpty;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
		public WebElement CartQtySection;
		
		@FindBy(how = How.XPATH, using = "//*[@class='kz-plus']")
		public WebElement CartQtyPlus;
		
		@FindBy(how = How.XPATH, using = "//*[@class='qtyPlus pointerNone']")
		public WebElement CartQtyPlusNone;
		
		@FindBy(how = How.XPATH, using = "//*[@class='kz-minus']")
		public WebElement CartQtyMinus;
		
		@FindBy(how = How.XPATH, using = "//*[@class='qtyMinus pointerNone']")
		public WebElement CartQtyMinusNone;
		
		@FindBy(xpath="//img[contains(@src,'assets/images/Bk-Bag.svg')]")
		public WebElement ViewCart;
		//-------Listpage
		
		@FindBy(how = How.XPATH, using = "(//*[@class='proListLink'])[1]")
		public WebElement Product1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='proListLink'])[2]")
		public WebElement Product2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='proListLink'])")
		public List<WebElement> Products;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='productSmallDetails'])[1]/h4")
		public WebElement ProductName;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='mainPrice'])[1]")
		public WebElement ProductPrice;
		
		@FindBy(how = How.XPATH, using = "//*[text()='SORT -']")
		public WebElement Sortby;
		
		@FindBy(xpath="//*[@class='filterDatarowrightSelect']")
		public WebElement sortbyDropdown;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Low to high'])[2]")
		public WebElement LowToHigh;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='proListLink'])[10]")
		public WebElement Product10;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='High to low'])[2]")
		public WebElement HighToLow;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='mainPrice'])[10]")
		public WebElement ProductPrice10;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Filters'])[1]")
		public WebElement Filters;
		
		@FindBy(how = How.XPATH, using = "//*[@class='btn-clear']")
		public WebElement Clear;
		
		@FindBy(how = How.ID, using = "anc-applyFilter")
		public WebElement Apply;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Price ']")
		public WebElement PriceFilter;
		
		@FindBy(how = How.XPATH, using = "//*[@class='ng5-slider-span ng5-slider-pointer ng5-slider-pointer-min']")
		public WebElement MiniumPointer;
		
		@FindBy(how = How.XPATH, using = "//*[@class='ng5-slider-span ng5-slider-pointer ng5-slider-pointer-max']")
		public WebElement MaximumPointer;
		
		@FindBy(how = How.XPATH, using = "//*[@class='ng5-slider-span ng5-slider-bubble ng5-slider-model-value']")
		public WebElement MiniumAmount;
		
		@FindBy(how = How.XPATH, using = "//*[@class='ng5-slider-span ng5-slider-bubble ng5-slider-model-high']")
		public WebElement MaximumAmount;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Color ']")
		public WebElement ColorFilter;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='fill-control-description'])[3]")
		public WebElement Color;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='filter-close'])[1]")
		public WebElement FilterClose;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='mainPrice discountPercentage'])[1]")
		public WebElement DiscountedPrice;
		
		
		//-------PDP
		
		@FindBy(how = How.XPATH, using = "(//*[@class='fa fa-heart-o wishlist-heart'])[1]")
		public WebElement WishlistIconinPDP;
		
		@FindBy(how = How.XPATH, using = "//*[@class='fa fa-heart listAddedtoCart']")
		public WebElement WishlistedIconinPDP;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='pdp-proname'])[1]")
		public WebElement ProductNameinPDP;
		
		@FindBy(how = How.XPATH, using = "((//*[@class='pdp-price'])[1]/h2)[1]")
		public WebElement ProductPriceinPDP;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='proCode'])[1]/span")
		public WebElement ProductCodeinPDP;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Add To Basket ']")
		public WebElement AddtoCartinPDP;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn greyButton buyNow'])[1]")
		public WebElement BuyNowinPDP;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='pdpSizeLink pdpfreesizelink'])[1]")
		public WebElement SizeinPDP;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='pdpSizeLink pdpSinleSizeSelected pdpSizeLinkSelected pdpfreesizelink'])[1]")
		public WebElement SizeinPDP1;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='size-swatch'])[1]")
		public WebElement SizeinPDP2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='pdpSizeLink pdpSizeLinkSelected pdpfreesizelink'])[1]")
		public WebElement SelectedSizeinPDP2;
		
		@FindBy(how = How.XPATH, using = "((//*[@id='anc-pdpDetails'])[1]/following-sibling::div/ul/li)[1]")
		public WebElement ColorofProduct;
		
		@FindBy(how = How.XPATH, using = "//*[@class='proCode']")
		public WebElement ProductCode;
		
		@FindBy(how = How.XPATH, using = "//*[@class='error-msg']")
		public WebElement CODnotAvailable;
		
		@FindBy(how = How.XPATH, using = "//*[@class='error-msg is-invalid']")
		public WebElement EnterPincode;
		
		@FindBy(how = How.ID, using = "input-pincode")
		public WebElement Pincode;
		
		@FindBy(how = How.ID, using = "anc-pinCodeCheck")
		public WebElement Check;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='pdptQty'])[1]")
		public WebElement QtySection;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Please select the size']")
		public WebElement SelectsizeError;
		
		@FindBy(how = How.XPATH, using = "//*[@class='kz-plus']")
		public WebElement PlusIcon;
		
		@FindBy(how = How.XPATH, using = "//*[@class='qtyMinus pointerNone']")
		public WebElement MinusIconNone;
		
		@FindBy(how = How.XPATH, using = "//*[@class='error-msg1']")
		public WebElement ItemsLeftError;
		
		@FindBy(how = How.XPATH, using = "//*[@class='kz-minus']")
		public WebElement MinusIcon;
		
		@FindBy(how = How.XPATH, using = "//*[@class='qtyPlus pointerNone']")
		public WebElement PlusIconNone;
		
		@FindBy(how = How.XPATH, using = "//*[@class='error-msg is-invalid']")
		public WebElement InvalidPincode;
		
		@FindBy(how = How.XPATH, using = "//*[@class='error-msg pdp-msg']")
		public WebElement WeDonotServicethisPincode;
		
		@FindBy(how = How.XPATH, using = "//*[@class='success-msg pdp-msg']")
		public WebElement PincodeSuccess;
		
		@FindBy(how = How.XPATH, using = "//*[@class='pdpSizeLink pdpSizeLinkSelected']")
		public WebElement SelectedSize;
		
		@FindBy(how = How.XPATH, using = "//*[@class='pdpSizeLink pdpSizeLinkSelected pdpfreesizelink']")
		public WebElement SelectedFreeSize;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='listImageViewPopular'])[1]")
		public WebElement SimilarProducts;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[1]")
		public WebElement BookAppointment;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[2]")
		public WebElement ConnectToStore;
		
		@FindBy(how = How.ID, using = "input-appointmentName")
		public WebElement BookAppointmentName;
		
		@FindBy(how = How.ID, using = "input-appointmentEmail")
		public WebElement BookAppointmentEmail;
		
		@FindBy(how = How.ID, using = "input-appointmentMobile")
		public WebElement BookAppointmentMobile;
		
		@FindBy(how = How.XPATH, using = "//*[@id='occasion']")
		public WebElement BookAppointmentOccasion;
		
		@FindBy(how = How.XPATH, using = "//*[text()='I am Groom']")
		public WebElement OccasionIamGroom;
		
		@FindBy(how = How.XPATH, using = "//*[@id='city']")
		public WebElement BookAppointmentCity;
		
		@FindBy(how = How.XPATH, using = "//*[text()='AMARAVATHI']")
		public WebElement CityAmaravathi;
		
		@FindBy(how = How.ID, using = "nearStore")
		public WebElement BookAppointmentNearStore;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Dwaraka East']")
		public WebElement StoreAmaravathi;
		
		@FindBy(how = How.ID, using = "input-appointmentDate")
		public WebElement BookAppointmentDate;
		
		@FindBy(how = How.XPATH, using = "//*[@id='time']")
		public WebElement BookAppointmentTime;
		
		@FindBy(how = How.XPATH, using = "//*[text()='4PM - 5PM']")
		public WebElement Time;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[3]")
		public WebElement BookAppointmentSubmit;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='popupClose'])[1]")
		public WebElement BookAppointmentClose;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Name Required. ']")
		public WebElement BookAppointmentNameRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Email Address. ']")
		public WebElement BookAppointmentEnterEmail;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Mobile Number. ']")
		public WebElement BookAppointmentEnterMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Occasion Required. ']")
		public WebElement BookAppointmentOccasionRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Select City']")
		public WebElement BookAppointmentSelectCity;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Select Nearest Store. ']")
		public WebElement BookAppointmentSelectNearestStore;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Date Required. ']")
		public WebElement BookAppointmentDateRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Time Required. ']")
		public WebElement BookAppointmentTimeRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Name. ']")
		public WebElement BookAppointmentInvalidName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Email Address.']")
		public WebElement BookAppointmentInvalidEmail;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Mobile Number. ']")
		public WebElement BookAppointmentInvallidMobileNumber;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='ng-star-inserted']/span)[1]")
		public WebElement BookAppointmentDateinDatepicker;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Thank You for booking appointment with us.']")
		public WebElement BookAppointmentThankyou;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Close']")
		public WebElement Close;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Your appointment already booked, please try for another slot.']")
		public WebElement AlreadyBooked;
		
		@FindBy(how = How.ID, using = "input-storeName")
		public WebElement ConnectTOStoreName;
		
		@FindBy(how = How.ID, using = "input-storeEmail")
		public WebElement ConnectTOStoreEmail;
		
		@FindBy(how = How.ID, using = "input-storeMobile")
		public WebElement ConnectTOStoreMobile;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Select City']")
		public WebElement ConnectTOStoreCity;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Select Nearest Store']")
		public WebElement ConnectTOStoreNearStore;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Name Required. ']")
		public WebElement ConnectTOStoreNameRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Email Address. ']")
		public WebElement ConnectTOStoreEnterEmail;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Mobile Number. ']")
		public WebElement ConnectTOStoreEnterMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Occasion Required. ']")
		public WebElement ConnectTOStoreOccasionRequired;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Select City. ']")
		public WebElement ConnectTOStoreSelectCity;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Select Nearest Store. ']")
		public WebElement ConnectTOStoreSelectNearestStore;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[3]")
		public WebElement ConnectTOStoreSubmit;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='popupClose'])[1]")
		public WebElement ConnectTOStoreClose;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Name. ']")
		public WebElement ConnectTOStoreInvalidName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Email Address. ']")
		public WebElement ConnectTOStoreInvalidEmail;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Mobile Number. ']")
		public WebElement ConnectTOStoreInvallidMobileNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Get Direction']")
		public WebElement ConnectTOStoreGetDirection;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Close']")
		public WebElement ConnectTOStoreClose2;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Go to Cart']")
		public WebElement GotoCart;
		
		@FindBy(how = How.XPATH, using = "//*[@alt='brand-shop']")
		public WebElement StoreImage;
		
		@FindBy(how = How.XPATH, using = "//*[@class='next']")
		public WebElement Next;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Connect to Store']")
		public WebElement ConnectToStoreText;
		
		//----------Checkout
		
		@FindBy(how = How.XPATH, using = "(//*[@class='btnOrderSummaryMobile'])[1]")
		public WebElement OrderSummarybuttoninCheckout;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='productHead'])[1]/h2")
		public WebElement ProductNameinCheckout;
		
		@FindBy(how = How.XPATH, using = "((//*[@class='productHead'])[1]/p)[3]")
		public WebElement ProductCodeinCheckout;
		
		@FindBy(how = How.XPATH, using = "//*[@class='productPrice']/p")
		public WebElement ProductPriceinCheckout;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='col-5 cart-grid-cell float-right']/span)[1]")
		public WebElement SubtotalinCheckout;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='col-5 cart-grid-cell float-right']/span)[2]")
		public WebElement DiscountinCheckout;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='col-5 cart-grid-cell float-right']/span)[3]")
		public WebElement ShippinginCheckout;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='col-5 cart-grid-cell float-right']/span)[4]")
		public WebElement OrderTotalinCheckout;
		
		@FindBy(how = How.XPATH, using = "//*[@class='btnOrderSummaryMobile btnOrderSummaryMobileActive']")
		public WebElement OrderSummarybuttoninCheckout2;
		
		@FindBy(how = How.XPATH, using = "//*[@alt='Profile Edit']")
		public WebElement EditbuttoninOrderSummary;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Add an address'])")
		public WebElement AddNewAddress;
		
		@FindBy(how = How.XPATH, using = "//*[@id='input-FullName']")
		public WebElement FirstnamefieldinCheckout;
		
		@FindBy(how = How.XPATH,using = "//*[text()=' COD ']")
		public WebElement COD;
		
		
		@FindBy(how = How.ID, using = "//*[@id='input-Address']")
		public WebElement AddressfieldinCheckout;
		
		@FindBy(how = How.XPATH,using = "//*[text()='Proceed to Payment']")
		public WebElement ProceedPayment_btn;
		
		
		@FindBy(how = How.XPATH, using = "//*[@id='input-Pincode']")
		public WebElement PincodefieldinCheckout;
		
		@FindBy(how = How.XPATH, using = "//*[@placeholder='Mobile No *']")
		public WebElement MobileNumberfieldinCheckout;
		

		
		@FindBy(how = How.XPATH, using = "//*[contains(text(),'Save ')]")
		public WebElement SaveandContinuebuttoninCheckout;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn btnSaveCheckout'])[2]")
		public WebElement ContinuebuttoninCheckout;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='error-msg'])[1]")
		public WebElement SelectAddressError;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='close-addressMobile'])[1]")
		public WebElement AddressPopupClose;
		
		@FindBy(how = How.ID, using = "input-receiverName")
		public WebElement ReceiverName;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='form-control'])[1]")
		public WebElement ReceiverEmail;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='form-control'])[2]")
		public WebElement ReceiverCountry;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='form-control ng-untouched ng-pristine ng-valid'])[3]")
		public WebElement ReceiverState;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='form-control ng-untouched ng-pristine ng-invalid'])[2]")
		public WebElement ReceiverStateBefore;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='form-control ng-untouched ng-pristine ng-valid'])[4]")
		public WebElement ReceiverCity;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Receiver Name. ']")
		public WebElement EnterReceiverName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Mobile Number. ']")
		public WebElement EnterReceiverNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Enter Address. ']")
		public WebElement EnterReceiverAddress;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Enter Pincode. ']")
		public WebElement EnterReceiverPincode;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Receiver Name.']")
		public WebElement InvalidReceiverName;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Mobile Number.']")
		public WebElement InvalidReceiverNumber;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Invalid Address.']")
		public WebElement InvalidReceiverAddress;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Invalid Pincode.']")
		public WebElement InvalidReceiverPincode;
		
		@FindBy(how = How.XPATH, using = "//*[@class='col-12 checkoutAdressDivinner']/a/label")
		public WebElement SelectedRadiobutton;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='checkoutPersonName'])[1]")
		public WebElement AddedReceiverName;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='col-12 checkoutAdressDivinner'])[1]/address")
		public WebElement AddedReceiverAddress;
		
		@FindBy(how = How.ID, using = "anc-addrEdit-0")
		public WebElement Editbutton;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='col-12 checkoutAdressDivinner'])[1]/address")
		public WebElement Deletebutton;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Update and continue']")
		public WebElement UpdateandContinue;
		
		@FindBy(how = How.XPATH, using = "//*[@name='makeDefault']")
		public WebElement DefaultCheckboxinCheckout;
		
		@FindBy(how = How.XPATH, using = "//*[@class='close-addressMobile']")
		public WebElement ClosebuttoninAddresspopup;
		
		//---------Payment page
		
		@FindBy(how = How.XPATH, using = "//*[@alt='CCAvenue']")
		public WebElement PaymentOption2;
		
		@FindBy(id = "anc-payNow")
		public WebElement MakePaymentbutton;
		
		@FindBy(how = How.XPATH, using = "//*[@id='netBankingBank']")
		public WebElement Paymentgatewaydropdown;
		
		@FindBy(how = How.XPATH, using = "//*[@alt='PAYTM']")
		public WebElement Paymentgatewaydropdown1;
		
		@FindBy(how = How.XPATH,using = "//*[text()='Place Order']")
		public WebElement MakePayment_btn;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Make Payment']")
		public WebElement MakepaymentbuttoninPaymentgateway;
		
		@FindBy(how = How.XPATH,using = "//*[@class=' _3mmZ w100 border-global input-color']")
		public WebElement Paytm_Number;
		
		@FindBy(how = How.XPATH,using = "//*[text()='Proceed']")
		public WebElement Proceed_btn;
		
		@FindBy(how = How.XPATH,using = "//*[@id='otp_0']")
		public WebElement OTP1;
		
		@FindBy(how = How.XPATH,using = "//*[@id='otp_1']")
		public WebElement OTP2;
		
		@FindBy(how = How.XPATH,using = "//*[@id='otp_2']")
		public WebElement OTP3;
		
		@FindBy(how = How.XPATH,using = "//*[@id='otp_3']")
		public WebElement OTP4;
		
		@FindBy(how = How.XPATH,using = "//*[@id='otp_4']")
		public WebElement OTP5;
		
		@FindBy(how = How.XPATH,using = "//*[@id='otp_5']")
		public WebElement OTP6;
		
		@FindBy(how = How.XPATH,using = "//*[text()='Verify']")
		public WebElement Verify_Button;
		
		@FindBy(how = How.XPATH,using = "//*[@class='ib vm _1rtn']")
		public WebElement Pay_btn;
		
		@FindBy(how = How.XPATH, using = "//*[@value='Return To the Merchant Site']")
		public WebElement ReturntoMerchantSitebuttoninPaymentgateway;
		
	
		
		@FindBy(how = How.XPATH, using = "//*[@class='canvaText']")
		public WebElement Captcha;
		
		@FindBy(how = How.XPATH, using = "//*[@title='refresh']")
		public WebElement CaptchaRefresh;
		
		@FindBy(how = How.ID, using = "captchaID")
		public WebElement CaptchaTextbox;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Shipping Address']")
		public WebElement ShippingAddressTab;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Choose payment mode from the options']")
		public WebElement ChoosePaymentMethodError;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Please enter the code shown']")
		public WebElement EntertheCodeshownError;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Please enter the code shown']")
		public WebElement InvalidCaptchaCodeError;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='primary-button primary-button-bg primary-button-border cancel'])")
		public WebElement CancelinPayment;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='primary-button-text primary-button-inside-border primary-button-inside-border-hover radius3'])")
		public WebElement CancelTransactioninPayment;
		
		@FindBy(how = How.XPATH, using = "//*[@class='payment-failure']")
		public WebElement PaymentFailure;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Cart']")
		public WebElement Cartlink;
		
		//--------Thank you
		
		@FindBy(how = How.XPATH, using = "(//*[@class='text-secondary font-bold'])")
		public WebElement OrderNumberinThankyou;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Prepaid']")
		public WebElement PrepaidText;
		
		@FindBy(how = How.XPATH, using = "//*[text()='COD']")
		public WebElement CODText;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='summaryBold d-flex justify-content-between align-items-center py-2'])/div/span[1]")
		public WebElement OrderTotalinThankyou;
		
		@FindBy(how = How.XPATH, using = "//*[@class='col-4 shippingAddress']/p")
		public WebElement AddressinThankyou;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Order Details']")
		public WebElement OrderDetailsbuttoninThankyou;
		
		//---------My Orders

		@FindBy(how = How.XPATH, using = "(//*[@class='order-place']/p/span)[1]")
		public WebElement OrderplacedDateinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-place']/p/span)[2]")
		public WebElement OrderNumberinMyOrders;

		@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt w-33 shipping-box']/h3)[1]")
		public WebElement ProductTitleinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt w-33 shipping-box']/h3)[2]")
		public WebElement ProductTitleinMyOrders2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt w-33 shipping-box']/p/span)[2]")
		public WebElement ProductCodeinMyOrders;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' Prepaid ']")
		public WebElement PrepaidTextinMyOrders;
		
		@FindBy(how = How.XPATH, using = "//*[text()=' COD ']")
		public WebElement CODTextinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt order-price w-33 shipping-box']/p)[1]")
		public WebElement PriceinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-product-dlt order-price w-33 shipping-box']/p)[2]")
		public WebElement PriceinMyOrders2;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-total-box']/ul/li/span)[1]")
		public WebElement SubTotalinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-total-box']/ul/li/span)[2]")
		public WebElement CouponDiscountinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-total-box']/ul/li/span)[3]")
		public WebElement CartDiscountinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-total-box']/ul/li/span)[4]")
		public WebElement ShippingchargesinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-total-box']/ul/li/span)[5]")
		public WebElement CODchargesinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-total-box']/ul/li/span)[6]")
		public WebElement OrderTotalinMyOrders;
		
		@FindBy(how = How.XPATH, using = "//*[@class='w-33 shipping-box billdetails']/p[2]")
		public WebElement ShippingAddressinMyOrders;
		
		@FindBy(how = How.XPATH, using = "//*[@class='order-product-dlt w-33 shipping-box']/p[3]/span[2]")
		public WebElement QuantityinMyOrders;
		
		@FindBy(how = How.XPATH, using = "//*[@class='order-product-dlt w-33 shipping-box']/p[2]/span[2]")
		public WebElement SizeinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='returnitem'])[1]")
		public WebElement CancelItem1MyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[1]")
		public WebElement ReOrderinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[2]")
		public WebElement CancelinMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='form-control ng-untouched ng-pristine ng-invalid'])[1]")
		public WebElement ReasonforCanceldropdown;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='error-msg invalid-feedback'])[1]")
		public WebElement ReasonRequired;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='E7-Cancellation-Wrong Address & Mobile Number'])[1]")
		public WebElement ReasonforCancel;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[3]")
		public WebElement Confirmbutton;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn grayBtn'])[1]")
		public WebElement Cancelbutton;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='close'])[1]")
		public WebElement ClosebuttoninOrdercancelpopup;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Your Order cancel is successfully initiated'])[1]")
		public WebElement CancelSuccessfullmessage;
		
		//---------Cancel Orders
		
		@FindBy(how = How.XPATH, using = "//*[text()=' My Cancelled Orders ']")
		public WebElement CancelOrderTitle;
		
		@FindBy(how = How.XPATH, using = "//*[@class='ac-back']")
		public WebElement Arrowback;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='Shipments'])[1]")
		public WebElement OrderDateandTime;
		
		@FindBy(how = How.ID, using = "OrderNumber-0")
		public WebElement OrderID;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-info']/p/span)[1]")
		public WebElement Items;
		
		@FindBy(how = How.ID, using = "anc-viewDetails-0")
		public WebElement CancelledDropdown;
		
		@FindBy(how = How.XPATH, using = "//*[text()='Cancelled']")
		public WebElement OrderStatusCancelled;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-place']/p/span)[1]")
		public WebElement OrderPlacedDate;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-place']/p/span)[2]")
		public WebElement OrderIDinCancelledpage;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='order-total-box']/ul/li/span)[2]")
		public WebElement RefundAmount;
		
		@FindBy(how = How.XPATH, using = "//*[@class='goback']")
		public WebElement GoBack;
		
		
		//----Return Orders
		
		@FindBy(how = How.XPATH, using = "//*[text()=' My Returned Orders ']")
		public WebElement ReturnOrderTitle;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[1]")
		public WebElement ReturninMyOrders;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='E13-Color Mismatch'])[1]")
		public WebElement ReasonforReturn;
		
		@FindBy(how = How.XPATH, using = "(//*[text()='Your Order return is successfully initiated'])[1]")
		public WebElement ReturnSuccessfullmessage;
		
		@FindBy(how = How.XPATH, using = "//*[text()='RTO Initiated']")
		public WebElement OrderStatusRTOinitated;
		
		@FindBy(how = How.XPATH, using = "(//*[@class='commonBtn'])[2]")
		public WebElement ReOrderinReturnOrders;
		
		@FindBy(xpath="//*[@title='Kids']")
		public WebElement KidsWear;
		
		@FindBy(xpath="//*[text()='New Arrival Collection']")
		public WebElement kids_NewArrivalCollection;
		
		

}