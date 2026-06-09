package Produtmodule;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.wsi.UILogin.WsiUILogin;

import CommonMethods.RMP_OrderProcess_Methods;
import EntirCancel.OrderPlacing;
import Excels.Excels;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;
//@Listeners(Listner.TestListener.class) 
public class TC001755_StockDidctfromFossilindia extends BaseSetup {
	public Thank_You_Page_Script_Elements Elements;
	public Sheet sheet;
	public Sheet sheet1;
	public Sheet sheet2;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public OrderPlacing Scenario_2_OrderPlacing;
	public String omsurl = baseUrl + "/ViewOrders"; // Update url as per requirement
	public static String SYSTEMVERIFIED = " SYSTEM VERIFIED";
	public static String RTSPICK = "RTS-PICK";
	public static String RTSINVOICE = " RTS-INVOICE";
	public static String READYTOSCAN = "READY TO SCAN";
	public static String PACKEDANDREADYTOSHIP = "PACKED AND READY TO SHIP";
	public static String MANIFESTGENERATED = "MANIFEST GENERATED";
	public static String MANIFESTFAILURE = "MANIFEST FAILURE";
	public static String SHIPPED = "SHIPPED";
	public static String DELIVERED = "DELIVERED";
	public HashMap<String, String>Before=new HashMap<String, String>();
	public HashMap<String, String>After=new HashMap<String, String>();
	
	
	// When order assigned to ware house 
	
	//@AfterClass
	public void ended() {
		System.out.println("  _______ Scenario 1 ended");
		try {
			driver.close();
			
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}

	// open browser
	@BeforeClass
	public void setUp() throws BiffException, AWTException, Exception {
		
	
		
		driver.get(baseUrl);
	
	CommonUtils.AdminLogin(driver);
	
		System.out.println("Scenario 1 started");
		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("TC001772__ System verify .html", "Regression_Scenarios");
		CommonUtils.ModuleName = "TC001772__ System verify ";

	}
	
	@Test
	public void ProductmoduleEdit() {
		
	}

	
}
