package com.klm.elements;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Reports_Elements {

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

	@FindBy(how = How.XPATH,using = "(//*[text()='Bale Purchase '])[1]")
	public WebElement Balepurchase;


	@FindBy(how = How.XPATH,using = "(//*[text()='Seed Purchase '])[1]")
	public WebElement Seedpurchase;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr/td[2]")
	public WebElement Purchasedata;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr/td[3]")
	public WebElement Buyingpoint;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr/td[4]")
	public WebElement Cropname;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr/td[8]")
	public WebElement Bales;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr/td[9]")
	public WebElement Weight;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr/td[10]")
	public WebElement Total;


	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])/div[3]/label[2]")
	public WebElement SubTotal;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr/td[11]")
	public WebElement Recovery;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])/div[4]/label[2]")
	public WebElement Subrecovery;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])[1]/div[6]/label[2]")
	public WebElement LPVnumberbale;


	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])[1]/div[7]/label[2]")
	public WebElement AmountBale;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])[1]/div[9]/label[2]")
	public WebElement NetAmountBale;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])[1]/div[8]/label[2]")
	public WebElement RecoveriesBale;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])[1]/div[4]/label[2]")
	public WebElement SubRecoveriesBale;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])[1]/div[3]/label[2]")
	public WebElement SubAmount;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])[1]/div[5]/label[2]")
	public WebElement SubNetAmount;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr/td[12]")
	public WebElement Balance;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])/div[5]/label[2]")
	public WebElement Subbalance;

	@FindBy(how = How.XPATH,using = "(//*[@class='mat-checkbox-layout'])[1]")
	public WebElement Allcheckbox;

	@FindBy(how = How.XPATH,using = "(//*[@class='mat-checkbox-layout'])[2]")
	public WebElement Singlerecordcheckbox;

	@FindBy(how = How.XPATH,using = "(//*[@class='mat-checkbox-layout'])[2]/span[1]")
	public WebElement Allcheckboxbale;

	@FindBy(how = How.XPATH,using = "(//*[@class='mat-checkbox-layout'])[3]/span[1]")
	public WebElement Singlerecordcheckboxbale;

	@FindBy(how = How.XPATH,using = "(//*[text()='Print'])")
	public WebElement Printbtn;


	@FindBy(how = How.XPATH,using = "(//*[text()='Clear'])")
	public WebElement Clearbtn;


	@FindBy(how = How.XPATH,using = "(//*[text()='Submit'])")
	public WebElement Submitbalebtn;


	@FindBy(how = How.XPATH,using = "(//*[text()='Payment Process Added Successfully.'])")
	public WebElement balepaymentsuccessmsg;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])[1]/div[3]")
	public WebElement Paymentstatus;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])[1]/div[6]/button")
	public WebElement Eyeicon;

	@FindBy(how = How.XPATH,using = "(//*[text()='Cheques Excel'])")
	public WebElement Checqueexcelbtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Cheques Print'])")
	public WebElement Checquesprintbtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Download Excel'])")
	public WebElement Downloaodexcelbtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Consolidated Report'])")
	public WebElement Consolidatereportbtn;

	@FindBy(how = How.XPATH,using = "(//*[@class='col-xs-12 vieworder-list-block'])/span[3]")
	public WebElement Paymenttype;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[2]/label[2]")
	public WebElement FarmerIDBale;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[3]/label[2]")
	public WebElement FarmernameBale;


	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])/div[8]/label[2]")
	public WebElement AmountSeed;



	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr[1]/td[3]")
	public WebElement FarmerIDSeed;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr[1]/td[4]")
	public WebElement FarmernameSeed;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr[1]/td[5]")
	public WebElement FarmerfathernameSeed;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-scroll table-responsive pad10'])/table/tbody/tr[1]/td[8]")
	public WebElement TotalRsSeed;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header textheight tbl-white'])/div[3]/label[2]")
	public WebElement SubTotalRsSeed;

	@FindBy(how = How.XPATH,using = "(//*[@class='mat-checkbox-layout'])[2]")
	public WebElement Allcheckboxseed;

	@FindBy(how = How.XPATH,using = "(//*[@class='mat-checkbox-layout'])[3]")
	public WebElement Singlerecordcheckboxseed;

	@FindBy(how = How.XPATH,using = "((//*[text()='Submit']))[1]")
	public WebElement Submitseedbtn;

	//---------------------------------------------------------
	//Elements for seed purchase module


	@FindBy(how = How.XPATH,using = "(//*[text()='Seed Purchase Upload'])[1]")     
	public    WebElement Seedpurchaseuploadmodule;

	@FindBy(how = How.XPATH,using = "(//*[text()='Upload'])[1]")
	public WebElement Uploadbtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Cancel'])[1]")
	public WebElement Cancelbtn;

	@FindBy(how = How.XPATH,using = "(//*[@class='table-header tbl-white'])[1]/div[3]/label[2]")
	public WebElement Fileuploadstatus;

	@FindBy(how = How.XPATH,using = "(//*[@id='selectfile'])[1]")
	public WebElement Uploadingfilebtn;


	@FindBy(how = How.XPATH,using = "(//*[text()='Upload File'])[1]")
	public WebElement Uploadfilebtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Refresh File'])[1]")
	public WebElement Refreshfilebtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Success File'])[1]")
	public WebElement successfilebtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Original File'])[1]")
	public WebElement originalfilebtn;

	@FindBy(how = How.XPATH,using = "(//*[text()='Error'])[1]")
	public WebElement errorfilebtn;

	@FindBy(how = How.XPATH,using = "(//*[@id='selectfile'])")
	public WebElement selectfilebtn;

	//---------------------------------------------
	//Elements for gatepass report


	@FindBy(how = How.XPATH,using = "(//*[text()='Reports'])[2]")
	public WebElement Reports;

	@FindBy(how = How.XPATH,using = "(//*[text()='Gate Pass Report'])[1]")
	public WebElement Gatepassreport;

	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[1]")
	public WebElement Buyingpointdropdowngstreport;

	@FindBy(how = How.XPATH,using = "(//*[text()='Select All'])[1]")
	public WebElement SelectAllcheckbox;

	@FindBy(how = How.XPATH,using = "(//*[@class='multiselect-item-checkbox'])[1]/following::li[2]")
	public WebElement SelectSinglecheckbox;

	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])//following::span[2]/a")
	public WebElement removeditem;

	@FindBy(how = How.XPATH,using = "(//*[text()=' Select BuyingPoint. '])[1]")
	public WebElement Selectbuyingpointerrrormsg;

	@FindBy(how = How.XPATH,using = "//*[@id='viewer']")
	public WebElement pdfviewer;

	@FindBy(how = How.XPATH,using = "//*[@id='SINGLEDATE']")
	public WebElement Date;

	@FindBy(how = How.XPATH,using = "//*[text()='Generate']")
	public WebElement Generatebtn;

	//---------------------------------------------
	//Elements for LPVprintreport

	@FindBy(how = How.XPATH,using = "(//*[text()='LPV Print Report'])[1]")
	public WebElement LPVprintreport;

	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='farmerId']")
	public WebElement Enterlpvtext;

	@FindBy(how = How.XPATH,using = "//*[text()='Please fill the details']")
	public WebElement lpverrormsg;
	
	//---------------------------------------------
	//Elements for Bale Purchase Detailed Grade Wise Report


	@FindBy(how = How.XPATH,using = "(//*[text()='LPV Print ReportBale Purchase Detailed Grade Wise Report'])[1]")
	public WebElement Balepurchasedetailedgradewisereport;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[2]")
	public WebElement cropdropdownbalepurreport;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Select All'])[2]")
	public WebElement SelectAllcheckbox2;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Select All'])[2]/following::li[2]")
	public WebElement SelectSinglecheckbox2;
	
	@FindBy(how = How.XPATH,using = "//*[@id='FROMDATE']")
	public WebElement Fromdate;
	
	@FindBy(how = How.XPATH,using = "//*[@id='TODATE']")
	public WebElement Todate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Specific Date']")
	public WebElement SpecificDate;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Custom Date Range']")
	public WebElement Customdaterange;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Monthly']")
	public WebElement Monthly;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Crop Year']")
	public WebElement CropYear;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Quarterly']")
	public WebElement Quarterly;
	
	@FindBy(how = How.XPATH,using = "//*[@id='year']")
	public WebElement Yeardropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='month']")
	public WebElement monthdropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='Quarterly']")
	public WebElement Quarterlydropdown;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ddlcropYear']")
	public WebElement cropYeardropdown;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Select Crop. '])[1]")
	public WebElement Selectcroperrrormsg;
	
	//---------------------------------------------
	//Elements for dailyleafpurchasevoucherreport

	@FindBy(how = How.XPATH,using = "(//*[text()='Daily Leaf Purchase Voucher Summary'])[1]")
	public WebElement dailyleafpurchasevoucherreport;
	//---------------------------------------------
	//Elements for Farmerwisepurchasereport

	@FindBy(how = How.XPATH,using = "(//*[text()='Farmer Wise Purchase Report'])[1]")
	public WebElement Farmerwisepurchasereport;

	//---------------------------------------------
	//Elements for Village List BP Report

	@FindBy(how = How.XPATH,using = "(//*[text()='Village List BP Report'])[1]")
	public WebElement Villagelistbpreport;

	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[2]")
	public WebElement sectiondropdownreport;
	
	//---------------------------------------------
	//Elements for Balepurchaseprocesscontrolreport

	@FindBy(how = How.XPATH,using = "(//*[text()='Bale Purchase Process Controls Report'])[1]")
	public WebElement Balepurchaseprocesscontrolreport;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='farmerId']")
	public WebElement Enterprocessnumbertext;

	@FindBy(how = How.XPATH,using = "//*[text()='Please fill the details']")
	public WebElement processnumerrormsg;

	//---------------------------------------------
	//Elements for Outwardshipmentreport
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Outward Shipment Report'])[1]")
	public WebElement Outwardshipmentreport;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='farmerId']")
	public WebElement Entershipmentnumbertext;

	@FindBy(how = How.XPATH,using = "//*[text()='Please fill the details']")
	public WebElement shipmentnumerrormsg;
	
	//---------------------------------------------
	//Elements for Duesrecoveryconfirmationletterreport

	@FindBy(how = How.XPATH,using = "(//*[text()='Dues Recovery Confirmation Letter Report'])[1]")
	public WebElement Duesrecoveryconfirmationletterreport;
	
	//---------------------------------------------
	//Elements for Sowingreport

	@FindBy(how = How.XPATH,using = "(//*[text()='Sowing Report'])[1]")
	public WebElement Sowingreport;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[1]")
	public WebElement sectiondropdownSOWINGreport;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[2]")
	public WebElement VILLAGEdropdownSOWINGreport;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[3]")
	public WebElement CROPVARIETYdropdownSOWINGreport;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Select Section. '])[1]")
	public WebElement SelectSECTIONerrrormsg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Select Village. '])[1]")
	public WebElement SelectVILLAGEerrrormsg;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Select Crop Variety. '])[1]")
	public WebElement SelectSCROPVARIETYerrrormsg;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Download Excel']")
	public WebElement DownloaExcelbtn;

	//---------------------------------------------
	//Elements for Plantationreport
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Plantation Report'])[1]")
	public WebElement Plantationreport;
	
	//---------------------------------------------
	//Elements for FarmerIdentityListreport
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Farmer Identity List'])[1]")
	public WebElement FarmerIdentityListreport;
	
	//---------------------------------------------
	//Elements for BalanceStockreport

	@FindBy(how = How.XPATH,using = "(//*[text()='Balance Stock Report'])[1]")
	public WebElement BalanceStockreport;

	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[1]")
	public WebElement buyingpointdropdownBalanceStockreport;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[2]")
	public WebElement CROPYEARdropdownBalanceStockreport;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-btn'])[3]")
	public WebElement CROPVARIETYdropdownBalanceStockreport;
	
	@FindBy(how = How.XPATH,using = "(//*[text()=' Select Crop Year. '])[1]")
	public WebElement SelectSCROPYEARerrrormsg;
	
	//---------------------------------------------
	//Elements for PrizedShippedandBalancesReport

	@FindBy(how = How.XPATH,using = "(//*[text()='PrizedShippedandBalancesReport'])[1]")
	public WebElement PrizedShippedandBalancesReport;
	
	//---------------------------------------------
	//Elements for ReClassificationprizedboxeswiseperiodReport


	@FindBy(how = How.XPATH,using = "(//*[text()='Re Classification prized report boxes wise for the period'])[1]")
	public WebElement ReClassificationprizedboxeswiseperiodReport;

	//---------------------------------------------
	//Elements for ReClassificationshipoutboxeswiseperiodReport

	@FindBy(how = How.XPATH,using = "(//*[text()='Re Classification shipout report boxes wise for the period'])[1]")
	public WebElement ReClassificationshipoutboxeswiseperiodReport;
	
	//---------------------------------------------
	//Elements for AdvanceRecoveredBalanceDetailedReport

	@FindBy(how = How.XPATH,using = "(//*[text()='Advance Recovered Balance Detailed Report'])[1]")
	public WebElement AdvanceRecoveredBalanceDetailedReport;

	//---------------------------------------------
	//Elements for ReClassificationPrizedWeightwiseperiodReport

	@FindBy(how = How.XPATH,using = "(//*[text()='Re Classification Prized Report Weight Wise For the Period'])[1]")
	public WebElement ReClassificationPrizedWeightwiseperiodReport;

	//---------------------------------------------
	//Elements for ReClassificationshipoutWeightwiseperiodReport

	@FindBy(how = How.XPATH,using = "(//*[text()='Re Classification Shipout Report Weight Wise for the Period'])[1]")
	public WebElement ReClassificationshipoutWeightwiseperiodReport;

	//---------------------------------------------
	//Elements for VILLAGEWISEPURCHASESRECONCILIATIONReport

	@FindBy(how = How.XPATH,using = "(//*[text()='VILLAGE-WISE PURCHASES RECONCILIATION'])[1]")
	public WebElement VILLAGEWISEPURCHASESRECONCILIATIONReport;
	
	//---------------------------------------------
	//Elements for SUMMARYOUTWARDSHIPMENTSPERIODReport

	@FindBy(how = How.XPATH,using = "(//*[text()='SUMMARY OUTWARD SHIPMENTS REPORTS FOR THE PERIOD'])[1]")
	public WebElement SUMMARYOUTWARDSHIPMENTSPERIODReport;
	
	//---------------------------------------------
	//Elements for NurseryManCashAdvanceDetailsReport

	@FindBy(how = How.XPATH,using = "(//*[text()='NurseryMan Cash Advance Details'])[1]")
	public WebElement NurseryManCashAdvanceDetailsReport;









}
