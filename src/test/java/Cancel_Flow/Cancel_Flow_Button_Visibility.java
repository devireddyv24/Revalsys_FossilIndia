package Cancel_Flow;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.wsi.UILogin.WsiUILogin;

import Excels.Excels;
import OrderPlacing.Orderplacing;
import Scenario3.Scenario_3_Delivered;
import initiate_refund.Insertinexcel;
import jxl.Sheet;
import utils.CommonUtils;

@Listeners(Cancel_Flow.Listener.class)

public class Cancel_Flow_Button_Visibility extends BaseSetup {
	
	public Actions act;

	JavascriptExecutor jse;
	
	public Sheet sheet1;
	
	Scenario_3_Delivered s3d;

	@BeforeClass

	public void setUp() throws Exception {

		driver = getDriver();

		driver.manage().window().maximize();

		driver.get(baseUrlUI);

		//CommonUtils.Authonitication_Login();

		CommonUtils.Thread_Sleep(6);

	

		Thread.sleep(3000);

		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		Thread.sleep(3000);

		// WSI Login

		WsiUILogin.login(driver);

	//	CommonUtils.Reports("Cancel_Flow_UI//Cancel_Button_Check_Visbility.html", "Cancel_Flow_UI");

	//	CommonUtils.ModuleName = "Cancel_Flow_UI";

		jse = (JavascriptExecutor) driver;

		act = new Actions(driver);
		
		sheet1 = CommonUtils.readExcelSheet(Excels.filepath2 + "Fossil- Regression Scenarios.xls", 0);
		
		s3d = new Scenario_3_Delivered();

	}

	
	@Test(priority=2)
	public void CancelFromUI_After_RTS() throws Exception {
CommonUtils.Thread_Sleep(5);
		
		for (int i =4; i <=4; i++) {
			String Productcode=CommonUtils.getExcelData(3, i, sheet1);
			//Elements.Search_txt.sendKeys(CommonUtils.getExcelData(3, i, sheet1));// search textbox
			Orderplacing.orderpalcingUI(driver,Productcode);
		}
		//Orderplacing.Place_COD(driver);
		Orderplacing.Place_Prepaid(driver);
		
		driver.switchTo().defaultContent();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@alt='close']")).click();
		Thread.sleep(5000);
		 WebElement order_number=driver.findElement(By.xpath("//span[contains(text(),'Order Number')]/..//span[2]"));
		  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(60));
		  wait.until(ExpectedConditions.visibilityOf(order_number));
		   String ordernumber=order_number.getText();
		  System.out.println(ordernumber);
		  Insertinexcel. writeToExcel(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0, 4, 2, ordernumber);
		  s3d.setUp1(ordernumber);
		  s3d.Ordernumber_SystemVerified();
		  s3d.PendingOrders();
		  s3d.OrderScanforRTS();
		  s3d.Readytoscan();
		check_button_visibility_after_ready_to_scan(ordernumber);
	}
	
//	@Test(priority=1)
	public void CancelFromUI_Before_RTS() throws Exception {
		for (int i =4; i <=4; i++) {
			String Productcode=CommonUtils.getExcelData(3, i, sheet1);
			//Elements.Search_txt.sendKeys(CommonUtils.getExcelData(3, i, sheet1));// search textbox
			Orderplacing.orderpalcingUI(driver,Productcode);
		}
		//Orderplacing.Place_COD(driver);
		Orderplacing.Place_Prepaid(driver);
		
		driver.switchTo().defaultContent();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@alt='close']")).click();
		Thread.sleep(5000);
		 WebElement order_number=driver.findElement(By.xpath("//span[contains(text(),'Order Number')]/..//span[2]"));
		  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(60));
		  wait.until(ExpectedConditions.visibilityOf(order_number));
		   String ordernumber=order_number.getText();
		  System.out.println(ordernumber);
		  Insertinexcel. writeToExcel(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0, 4, 2, ordernumber);
		  s3d.setUp1(ordernumber);
		  s3d.Ordernumber_SystemVerified();
		  s3d.PendingOrders();
	
		check_button_visibility_before_ready_to_scan(ordernumber);
	}
	
	public void check_button_visibility_before_ready_to_scan(String ordernumber) throws InterruptedException, Exception {
		setUp();
		Thread.sleep(3000);
		//ordernumber = "FI3442299215";
		driver.findElement(By.xpath("(//*[@href='/myaccount/order-list'])[1]")).click();
		Thread.sleep(3000);
		WebElement Cancelbutton = driver
				.findElement(By.xpath("//h4[contains(.,'" + ordernumber + "')]/../..//*[text()='Cancel']"));
		Thread.sleep(3000);
		Actions act = new Actions(driver);
		act.moveToElement(Cancelbutton).perform();
		if(Cancelbutton.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "TC0010266_Cancel buttons are visible for all eligible lines and full order.",
	    			"TC0010266_Cancel buttons are visible for all eligible lines and full order.");
		}else {
			CommonUtils.captureScreenshot_fail(driver, "TC0010266_Cancel buttons are not visible for all eligible lines and full order.",
	    			"TC0010266_Cancel buttons are not visible for all eligible lines and full order.");
		}
	}
	
	public void check_button_visibility_after_ready_to_scan(String ordernumber) throws Exception {
		setUp();
		Thread.sleep(3000);
		//ordernumber="FI6865990847";
		driver.findElement(By.xpath("(//*[@href='/myaccount/order-list'])[1]")).click();
		Thread.sleep(3000);
//		WebElement Cancelbutton = driver
//				.findElement(By.xpath("//h4[contains(.,'" + ordernumber + "')]/../..//*[text()='Cancel']"));
//		Thread.sleep(3000);
//		Actions act = new Actions(driver);
//		act.moveToElement(Cancelbutton).perform();
	//	CommonUtils.Click(driver.findElement(By.xpath("//h4[contains(.,'" + ordernumber + "')]")));
		Thread.sleep(30000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript(
	             "arguments[0].scrollIntoView({block:'center'});",
	             driver.findElement(By.xpath("//h4[contains(.,'" + ordernumber + "')]")));
		try {
		if(driver.findElement(By.xpath("//h4[contains(.,'" + ordernumber + "')]/../..//*[text()='Cancel']")).isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "TC0010267_Cancel buttons should be hidden or disabled.",
	    			"TC0010267_Cancel buttons should be hidden or disabled.");
		}else {
			CommonUtils.captureScreenshot_fail(driver, "TC0010267_Cancel buttons should be hidden or disabled.",
	    			"TC0010267_Cancel buttons should be hidden or disabled.");
		}
		}catch (Exception e) {
			// TODO: handle exception
			CommonUtils.captureScreenshot_pass(driver, "TC0010267_Cancel buttons should be hidden or disabled.",
	    			"TC0010267_Cancel buttons should be hidden or disabled.");
		}
	}

}
