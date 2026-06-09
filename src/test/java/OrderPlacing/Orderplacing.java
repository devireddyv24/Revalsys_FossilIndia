package OrderPlacing;

import java.awt.AWTException;
import java.io.File;
import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;
import com.wsi.UILogin.WsiUILogin;

import Excels.Excels;
import Preload.PreloadValidation;
import initiate_refund.Insertinexcel;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class Orderplacing extends  BaseSetup{
	public static Thank_You_Page_Script_Elements Elements;
	public static Sheet sheet;
	public static Sheet sheet1;
	public static File fi;
	public static Workbook wb;
	public static Sheet s;
	public static String Ordernumber;
	public JavascriptExecutor JS;
	public static String Multiplestatus = "Multiple Statuses";
	public static String ReturnAWB = "Return AWB Assigned";
	public static String ReturnPicked = "Return Picked";
	public static String ReturnReceived = "Return Received";
	public static String QCok = "Return QC OkReturn QC Ok";
	public static String ReturnAccepted = "Return Accepted";
	public static String OMSStatus = "Refund Initiated";
	public static String RTOinitiated = "RTO Initiated";
	public static String Approved = "Approved";
	String ReasonSelect = "D3-Product quality is not good";
	String ReturnReasonSelect = "E34-Wrong product delivery";
	public String omsurl = "https://wsiuatadmin.watchstationindia.com/ViewOrders";
	public String returnurl = "https://wsiuatadmin.watchstationindia.com/ViewReturnOrders";


	// open browser
	@BeforeTest
	public void setUp() throws BiffException, AWTException, Exception {
		System.out.println(" ____****____Scenario 33 Start______***_____");
		driver = getDriver();
		driver.manage().window().maximize();
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);

		// Login to UI
		driver.get(baseUrll);

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		CommonUtils.Authonitication_Login(driver);
		CommonUtils.Thread_Sleep(6);
		try {
			
			//comment this line vamshi
			//CommonUtils.UIlogin(driver);
			
			// uncoment this line later
			WsiUILogin.login(driver);
		} catch (Exception e) {
		}

		// Elements.Existing_User_Radio_Btn.click();
		CommonUtils.Reports("Scenario_33//Scenario_33_OrderPlacing.html", "Regression_Scenarios");
		CommonUtils.ModuleName = "Scenario_33_OrderPlacing";


	}

	
	
	
	public static void orderpalcingUI1(WebDriver driver, String Productcode) throws Exception {
		//Excel to write 
		
				/*
				 * File fi1 = new File("F:\\Sample\\Revalshop\\Excels\\myexcel.xls");//EXCEL FOR
				 * WRITING Workbook wb1= Workbook.getWorkbook(fi1); WritableWorkbook wbb1 =
				 * Workbook.createWorkbook(fi1, wb1); WritableSheet ws1 = wbb1.getSheet(0);
				 */
		
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
		
				driver.get(baseUrll);
				Thread.sleep(3000);
				PreloadValidation.prload(driver,"Homr page");
				
				
				CommonUtils.Thread_Sleep(5);
		      List<WebElement> search=driver.findElements(By.xpath("//img[contains(@alt,'Search')]"));
		      for (WebElement webElement : search) {
				try {
					webElement.click();
					break;
				}
				catch (Exception e) {
					// TODO: handle exception
				}
			}
				
				//Elements.Search_icon.click();
				CommonUtils.Thread_Sleep(2);
				
				//Elements.Search_txt.sendKeys("ME3260"+Keys.ENTER);
				Elements.Search_txt.sendKeys(Productcode+Keys.ENTER);// search textbox //1st product
				CommonUtils.Thread_Sleep(5);
				PreloadValidation.prload(driver," list page");
				//Elements.Home_Mens_First_Product.click();
				JavascriptExecutor js6 = (JavascriptExecutor) driver;
				js6.executeScript("arguments[0].click();", Elements.Home_Mens_First_Product);
				CommonUtils.Thread_Sleep(5);
				PreloadValidation.prload(driver,"pdp page");
				try {
					if( driver.findElement(By.xpath("(//*[@class='pdpSizeLink'])[1]/span")).isDisplayed()) {
						driver.findElement(By.xpath("(//*[@class='pdpSizeLink'])[1]/span")).click();
						Elements.Add_To_Bag.click();
						PreloadValidation.prload(driver,"pdp page");
					}}
				catch (Exception e) {
					//driver.findElement(By.xpath("(//*[@class='pdpSizeLink pdpfreesizelink'])[1]/span")).click();
					Elements.Add_To_Bag.click();
					PreloadValidation.prload(driver,"pdp page");
				}
				
				
	}
	public static void orderpalcingUI(WebDriver driver, String Productcode) throws Exception {
		//Excel to write 
		
				/*
				 * File fi1 = new File("F:\\Sample\\Revalshop\\Excels\\myexcel.xls");//EXCEL FOR
				 * WRITING Workbook wb1= Workbook.getWorkbook(fi1); WritableWorkbook wbb1 =
				 * Workbook.createWorkbook(fi1, wb1); WritableSheet ws1 = wbb1.getSheet(0);
				 */
		
		Elements = PageFactory.initElements(driver, Thank_You_Page_Script_Elements.class);
		sheet = CommonUtils.readExcelSheet(Excels.filepath1 + "Thank You Page TestData_Sasikanth.xls", 0);
		//sheet1 = CommonUtils.readExcelSheet(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0);
		
				driver.get(baseUrll);
				
				
				
				CommonUtils.Thread_Sleep(5);
		      List<WebElement> search=driver.findElements(By.xpath("//img[contains(@alt,'Search')]"));
		      for (WebElement webElement : search) {
				try {
					webElement.click();
					break;
				}
				catch (Exception e) {
					// TODO: handle exception
				}
			}
				
				//Elements.Search_icon.click();
				CommonUtils.Thread_Sleep(2);
				
				//Elements.Search_txt.sendKeys("ME3260"+Keys.ENTER);
				Elements.Search_txt.sendKeys(Productcode+Keys.ENTER);// search textbox //1st product
				CommonUtils.Thread_Sleep(5);
				//Elements.Home_Mens_First_Product.click();
				JavascriptExecutor js6 = (JavascriptExecutor) driver;
				js6.executeScript("arguments[0].click();", Elements.Home_Mens_First_Product);
				CommonUtils.Thread_Sleep(5);
				try {
					if( driver.findElement(By.xpath("(//*[@class='pdpSizeLink'])[1]/span")).isDisplayed()) {
						driver.findElement(By.xpath("(//*[@class='pdpSizeLink'])[1]/span")).click();
						Elements.Add_To_Bag.click();
					}}
				catch (Exception e) {
					//driver.findElement(By.xpath("(//*[@class='pdpSizeLink pdpfreesizelink'])[1]/span")).click();
					try {
					Elements.Add_To_Bag.click();
					}
					catch (Exception e1) {
						// TODO: handle exception
						try {
					CommonUtils.Click(driver.findElement(By.xpath(Productcode)));
						}
						catch (Exception e2) {
							// TODO: handle exception
						}
					}
				}
				
				
	}
	
	
	public static void Place_COD(WebDriver driver) throws InterruptedException {
				
				
				CommonUtils.Thread_Sleep(5);
				CommonUtils.Thread_Sleep(3);
			//	try {
				//Elements.Go_To_Bag.click();
				JavascriptExecutor js1 = (JavascriptExecutor) driver;
				CommonUtils.Thread_Sleep(3);
				List<WebElement> checkout=driver.findElements(By.xpath("//*[contains(text(),'Checkout')]"));
			
				for (WebElement webElement : checkout) {
					try {
						webElement.click();
						break;
					}
					catch (Exception e) {
						// TODO: handle exception
					}
				}
				
				try {
					Thread.sleep(3000);
					List<WebElement> checkout1=driver.findElements(By.xpath("//*[contains(text(),'Checkout')]"));
					for (WebElement webElement : checkout1) {
						try {
							webElement.click();
							break;
						}
						catch (Exception e) {
							// TODO: handle exception
						}
					}
				} catch (Exception e) {
					// TODO: handle exception
				}
				//js1.executeScript("arguments[0].click();", Elements.Proceed_To_check_Out);
				CommonUtils.Thread_Sleep(5);
				
				
				
				
				
				driver.switchTo().frame(driver.findElement(By.xpath("//iframe")));
				CommonUtils.Thread_Sleep(5);
				
				
				
				Thread.sleep(5000);
				CommonUtils.scrollTOElement(Elements.COD1, driver);
				CommonUtils.Thread_Sleep(5);
				Elements.COD1.click();
				Thread.sleep(3000);
			
				try {
				driver.findElement(By.xpath("//button[text()='Confirm']")).click();
				}
				catch (Exception e) {
					// TODO: handle exception
				}
				Thread.sleep(4000);
				driver.switchTo().defaultContent();
				
				try {
					Thread.sleep(3000);
					driver.findElement(By.xpath("//img[@alt='close']")).click();
				} catch (Exception e) {
					// TODO: handle exception
				}

	
	}
	
	public static void Place_Prepaid(WebDriver driver) throws InterruptedException {
		
		
		CommonUtils.Thread_Sleep(5);
		CommonUtils.Thread_Sleep(3);
	//	try {
		//Elements.Go_To_Bag.click();
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		CommonUtils.Thread_Sleep(3);
		List<WebElement> checkout=driver.findElements(By.xpath("//*[contains(text(),'Checkout')]"));
		for (WebElement webElement : checkout) {
			try {
				webElement.click();
				break;
			}
			catch (Exception e) {
				// TODO: handle exception
			}
		}
		
		try {
			Thread.sleep(3000);
			List<WebElement> checkout1=driver.findElements(By.xpath("//*[contains(text(),'Checkout')]"));
			for (WebElement webElement : checkout1) {
				try {
					webElement.click();
					break;
				}
				catch (Exception e) {
					// TODO: handle exception
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			Thread.sleep(3000);
			List<WebElement> checkout1=driver.findElements(By.xpath("//*[contains(text(),'Checkout')]"));
			for (WebElement webElement : checkout1) {
				try {
					webElement.click();
					break;
				}
				catch (Exception e) {
					// TODO: handle exception
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		//js1.executeScript("arguments[0].click();", Elements.Proceed_To_check_Out);
		CommonUtils.Thread_Sleep(5);
	
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe")));
		CommonUtils.Thread_Sleep(5);
	
		//driver.findElement(By.xpath("//button[text()='Continue']"));
	
		Thread.sleep(5000);
		CommonUtils.scrollTOElement(Elements.Walet, driver);
		CommonUtils.Thread_Sleep(5);
		Elements.Walet.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@class='svelte-8ja8q9']")).click();
		Set<String>Windows=driver.getWindowHandles();
		ArrayList<String> allwindows=new ArrayList<String>(Windows);
		driver.switchTo().window(allwindows.get(1));
		CommonUtils.Thread_Sleep(4);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(40));
		wait.until(ExpectedConditions.visibilityOf(Elements.EntetOTP));
		Elements.EntetOTP.sendKeys("123456");
		CommonUtils.Thread_Sleep(4);
		Elements.Net_Banking_Andra_Bank_login_Btn.click();
		CommonUtils.Thread_Sleep(4);
		Elements.Simulate_Success_Btn.click();
		driver.switchTo().window(allwindows.get(0));
//	  Insertinexcel. writeToExcel(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0, 106, 2, Ordernumber);

}
	
	
	
	

}