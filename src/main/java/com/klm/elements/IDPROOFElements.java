package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class IDPROOFElements {
	
	//---------------------------------------------
	//Elements for gatepass 
	
	@FindBy(how = How.XPATH,using = "(//*[@title='VST'])[2]")
	public WebElement VSTLOGO;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='gatepass-farmer']")
	public WebElement SearchfarmerGatepass;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Gate Pass']")
	public WebElement Gatepassmodule;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Submit'])[1]")
	public WebElement Searchbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[2]/label[2]")
	public WebElement Farmerresult;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Select']")
	public WebElement Selectfarmerbtn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Gate Pass']")
	public WebElement Addgatepassbtn;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='month']")
	public WebElement Auctionmonthdropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='date']")
	public WebElement Auctiondatedropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ddlBuyingPoint']")
	public WebElement Buyingpointdropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ddlcropVariety']")
	public WebElement cropdropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ddlcrop']")
	public WebElement cropvarietydropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='input-bales']")
	public WebElement Inputbales;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Farmer Id:'])//following::b[1]")
	public WebElement FarmerID;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='GatePass Number '])//following::b[1]")
	public WebElement Gatepassnumber;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='floatnone responsive-table'])/li[2]/div[2]/label[2]")
	public WebElement Gatepassnumber2;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@class='close'])[2]")
	public WebElement closepdfpopup;
	
	//----------------------------------------------------------
	//Elements for bale purchase module
	
	@FindBy(how = How.XPATH,using = "//*[text()='Bale Purchase']")
	public WebElement Balepurchasemodule;
	
	@FindBy(how = How.XPATH,using = "//*[@id='textBox']")
	public WebElement SearchfarmerBale;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='vieworderno-label'])[2]/span[1]/b[1]")
	public WebElement GatepassView;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Add Bale + Grade'])[1]")
	public WebElement Addbalebtn;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='WRST'])[1]")
	public WebElement ReclassificationSelect;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='LSB05'])[1]")
	public WebElement Gradeselect1;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='LSB06'])[1]")
	public WebElement Gradeselect2;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='50'])[1]")
	public WebElement PriceSelect;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Save & Preview'])[1]")
	public WebElement Saveandpreviewbutton;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Yes'])[1]")
	public WebElement Yesbutton;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='floatnone responsive-table maintable-txtsmall'])[1]/li[2]/div[2]/label[2]")
	public WebElement Tempbale1;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='floatnone responsive-table maintable-txtsmall'])[1]/li[3]/div[2]/label[2]")
	public WebElement Tempbale2;
	
	
	//----------------------------------------------------------
	//Elements for weighment module
	
	@FindBy(how = How.XPATH,using = "//*[text()='Weighment']")
	public WebElement Weighmentmodule;
	
	@FindBy(how = How.XPATH,using = "//*[@id='textBox']")
	public WebElement Searchtempbale;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Weighment'])[2]")
	public WebElement Searchtempbalebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white textcenter'])/div[2]/label[2]")
	public WebElement GatepassviewInWeighment;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[1]/label[2]")
	public WebElement TempBaleInWeighment;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='txtWeight'])[1]")
	public WebElement AddWEIGHT;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='submit'])[1]")
	public WebElement Submitweight;
	
	
	//----------------------------------------------------------
	//Elements for LPV module
		
	@FindBy(how = How.XPATH,using = "//*[text()='LPV']")
	public WebElement LPVmodule;
		
	@FindBy(how = How.XPATH,using = "//*[@id='textBox']")
	public WebElement Searchlpv;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[2]/label[2]")
	public WebElement TempBaleInlpv;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[3]/label[2]")
	public WebElement StoragenoInlpv;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[6]/label[2]")
	public WebElement priceperkgInlpv;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[7]/label[2]")
	public WebElement weightInlpv;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[8]/label[2]")
	public WebElement Valuelpv;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])[1]/div[3]/label[1]")
	public WebElement TotalValuelpv;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])[2]/div[3]/label[1]")
	public WebElement AdvancetopayInlpv;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])[3]/div[3]/label[1]")
	public WebElement Vsttopaylpv;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='LPV Number:'])//following::b[1]")
	public WebElement LPVnumber;
		
	@FindBy(how = How.XPATH,using = "(//*[text()=' Yes'])[2]")
	public WebElement YesbuttonLPV;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='close'])[4]")
	public WebElement closepdfLPVpopup;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='close'])[3]")
	public WebElement closepdfLPVpopup2;
	
	//----------------------------------------------------------
	//Elements for ID PROOF module
			
	@FindBy(how = How.XPATH,using = "(//*[text()='Id Proof / Bank Verification'])[2]")
	public WebElement IDproodmodule;
		
	@FindBy(how = How.XPATH,using = "//*[text()='Bank']")
	public WebElement Bankradiobtn;

	@FindBy(how = How.XPATH,using = "//*[text()='ID Proof']")
	public WebElement IDProofradiobtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Search'])[1]")
	public WebElement SearchbtnIDPROOF;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='accordion']/div/div/h5/ul/li/div[7])[last()]/div")
	public WebElement Plusbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='padding-0 responsive-table'])[1]/li/div[3]/label[2]")
	public WebElement IDProoffarmername;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='padding-0 responsive-table'])[1]/li/div[4]/label[2]")
	public WebElement IDProoffathername;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='padding-0 responsive-table'])[1]/li/div[6]/label[2]")
	public WebElement IDProofnumber;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='padding-0 responsive-table'])[1]/li/div[6]/label[2]")
	public WebElement BankProofAccountnumber;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Update']")
	public WebElement Updatebtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Updated Succesfully.'])")
	public WebElement idproofsuccessmsg;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='close'])[2]")
	public WebElement closepopup;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Verified']")
	public WebElement Verifiedradiobtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='accordion']/div/div/h5/ul/li/div[2])")     
	public    List<WebElement> Farmernameslistcount;
	
	//----------------------------------------------------------
	//Elements for farmer module
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Farmer'])[2]")     
	public    WebElement Farmermodule;
	
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='farmer']")     
	public    WebElement SearchfarmerInfamrermodule;
	
	@FindBy(how = How.XPATH,using = "(//*[@alt='Edit'])[1]")
	public WebElement Editbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Agreement'])[2]")
	public WebElement Agreementbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='General'])[1]")
	public WebElement Generaltbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@name='farmerfirstName'])")
	public WebElement farmernname;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@formcontrolname='forhfirstName'])")
	public WebElement fathername;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='ID Proof'])[1]")
	public WebElement IDPROOFtbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white height150'])/div[3]/label[2]")
	public WebElement IDNumber;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Farmer Bank'])[1]")
	public WebElement Farmerbankbtn;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[4]/label[2]")
	public WebElement Accountnumber;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[3]/label[2]")
	public WebElement Accountholdername;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Leaf Tobacco '])")
	public WebElement Leaftobaccoradiobtn;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ddlCropName']")
	public WebElement cropnamedrop;
	
	@FindBy(how = How.XPATH,using = "//*[@name='publish']")
	public WebElement Publishcheckbox;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='ddlCropYear']")
	public WebElement cropyeardrop;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ddlcropVariety']")
	public WebElement cropvarietydrop;
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtNoOfAcres']")
	public WebElement noofacres;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='txtEstimatedQuantity']")
	public WebElement estimatedquantity;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@id='txtAgreementNo'])[1]")
	public WebElement agreementnoadd;

	
	@FindBy(how = How.XPATH,using = "(//*[@id='familyLabour'])[1]")
	public WebElement familymembers;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='ddlCropName'])[1]")
	public WebElement previouscropdrop;
	
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Add Agreement'])[1]")
	public WebElement AddAgreementbtn;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Save']")
	public WebElement savebtn;
	
	
	
	//---------------------------------------------------------
	//Elements for BalePurchase_SeedPurchasePayment module
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Bale Purchase / Seed Purchase Payment Process']")     
	public    WebElement BaleandSeedpurchasemodule;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
