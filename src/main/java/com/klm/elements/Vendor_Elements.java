package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Vendor_Elements {

	//---------------------------------------------
	//Elements for Input materials master 

	@FindBy(how = How.XPATH,using = "(//*[@title='VST'])[2]")
	public WebElement VSTLOGO;

	@FindBy(how = How.XPATH,using = "(//*[text()='Masters'])[2]")
	public WebElement Masters;

	@FindBy(how = How.XPATH,using = "(//*[text()='Input Materials'])[1]")
	public WebElement Input_Materials;

	@FindBy(how = How.XPATH,using = "(//*[text()='Input Material'])[1]")
	public WebElement View_Input_Materials;

	@FindBy(how = How.XPATH,using = "(//*[text()='Add Input Material'])[1]")
	public WebElement AddInputMaterial;

	@FindBy(how = How.XPATH,using = "(//*[@type='text'])[1]")
	public WebElement SearchInputmaterial;

	@FindBy(how = How.XPATH,using = "(//*[@class='floatnone responsive-table'])[1]")
	public WebElement Griviewrecords;

	@FindBy(how = How.XPATH,using = "(//*[text()='Submit'])[1]")
	public WebElement Searchsubmitbtn;

	@FindBy(how = How.XPATH,using = "(//*[@id='btnEdit'])[1]")
	public WebElement Editbtn;

	@FindBy(how = How.XPATH,using = "(//*[@id='btnView'])[1]")
	public WebElement viewbtn;

	@FindBy(how = How.XPATH,using = "(//img[@src='/assets/images/icon-checked.svg'])[1]")
	public WebElement Publishviewcheckbox;


	@FindBy(how = How.XPATH,using = "(//img[@src='/assets/images/icon-check01.png'])[1]")
	public WebElement UnPublishviewcheckbox;


	@FindBy(how = How.XPATH,using = "//*[@id='chckPublish']")
	public WebElement publishcheckbox;

	@FindBy(how = How.XPATH,using = "(//*[@class='fstselected'])")
	public WebElement Vendordropdown;

	@FindBy(how = How.XPATH,using = "//*[@id='Input-Materials']")
	public WebElement Inputmaterialstext;

	@FindBy(how = How.XPATH,using = "(//*[@class='ibox-collapse-link minus-expanded'])")
	public WebElement minusicon;

	@FindBy(how = How.XPATH,using = "(//*[@class='ibox-collapse-link'])")
	public WebElement Plusicon;
	

	@FindBy(how = How.XPATH,using = "//*[text()='Input Material Added Succesfully.']")
	public WebElement Inputmatsucsmsg;

	@FindBy(how = How.XPATH,using = "(//*[@class='close'])[2]")
	public WebElement closebtn;

	//---------------------------------------------
	//Elements for vendor master 


	@FindBy(how = How.XPATH,using = "(//*[text()='Vendors'])[1]")
	public WebElement Vendors;

	@FindBy(how = How.XPATH,using = "(//*[text()='Vendor '])[1]")
	public WebElement View_Vendor ;

	@FindBy(how = How.XPATH,using = "(//*[text()='Add Vendor'])[1]")
	public WebElement AddVendor;

	@FindBy(how = How.XPATH,using = "(//*[@id='txtLoanCode'])")
	public WebElement loadcode;

	@FindBy(how = How.XPATH,using = "//*[@id='txtVendorName']")
	public WebElement vendornametext;

	@FindBy(how = How.XPATH,using = "(//*[text()='Invalid Search Input.'])")
	public WebElement invalidsearcherromsg;


	@FindBy(how = How.XPATH,using = "(//*[text()='No records found'])")
	public WebElement norecordserromsg;

	@FindBy(how = How.XPATH,using = "(//*[@id='ddlVendor'])")
	public WebElement VendordropdownInputmat;


	@FindBy(how = How.XPATH,using = "(//*[text()='Submit'])[1]")
	public WebElement Searchbtn;

	@FindBy(how = How.XPATH,using = "//*[@id='input-PlantedAcreage']")
	public WebElement pricetext;

	@FindBy(how = How.XPATH,using = "(//*[@type='number'])[2]")
	public WebElement priceInadvance;


	@FindBy(how = How.XPATH,using = "//*[@id='comments']")
	public WebElement commentstext;

	@FindBy(how = How.XPATH,using = "//*[text()='Save']")
	public WebElement savebtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Update'])[1]")
	public WebElement Updatebtn;

	@FindBy(how = How.XPATH,using = "//*[text()='Cancel']")
	public WebElement cancelbtn;

	@FindBy(how = How.XPATH,using = "//*[text()='Vendor Added Succesfully.']")
	public WebElement vendorsucsmsg;



	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid Loan Code. '])[1]")
	public WebElement Invalidloancodeerromsg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Invalid Vendor Name. '])[1]")
	public WebElement Invalidvendornameerromsg;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Enter Vendor Name. '])[1]")
	public WebElement SelectVendorerromsg;

	@FindBy(how = How.XPATH,using = "(//*[text()=' Enter Loan Code. '])[1]")
	public WebElement Selectloadncodeerromsg;


	@FindBy(how = How.XPATH,using = "(//*[text()=' Minlength Should Be 3. '])[1]")
	public WebElement Minlengtherromsg;


	//----------------------------------------------------------
	//Elements for farmer module


	@FindBy(how = How.XPATH,using = "(//*[text()='Farmer'])[2]")     
	public    WebElement Farmermodule;


	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='farmer']")     
	public    WebElement SearchfarmerInfamrermodule;

	@FindBy(how = How.XPATH,using = "(//*[@alt='Edit'])[1]")
	public WebElement FarmerEditbtn;


	@FindBy(how = How.XPATH,using = "(//*[text()='Advances'])[2]")
	public WebElement Advancesbtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Add Advance'])[1]")
	public WebElement AddAdvancesbtn;

	@FindBy(how = How.XPATH,using = "(//*[@id='advanceType'])")
	public WebElement Advncetypedropdown;


	@FindBy(how = How.XPATH,using = "(//*[@id='vendorType'])")
	public WebElement vendordropdown;

	@FindBy(how = How.XPATH,using = "(//*[@id='advanceType'])[2]")
	public WebElement Inputmaterialdropdown;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white height150'])/div[3]/label[2]")
	public WebElement IDNumber;


	@FindBy(how = How.XPATH,using = "(//*[text()='Farmer Bank'])[1]")
	public WebElement Farmerbankbtn;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[4]/label[2]")
	public WebElement Accountnumber;

	














}
