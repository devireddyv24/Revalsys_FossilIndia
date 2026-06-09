package initiate_refund;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.klm.base.BaseSetup;

import utils.CommonUtils;

public class RoleModule extends BaseSetup {
	
	WebDriver driver;
	
	RoleModule(WebDriver driver){
		this.driver=driver;
	}
	  By approveBtn = By.id("ctl00_ContentPlaceHolder1_btnRefundApproveAll");
	    By rejectBtn = By.id("ctl00_ContentPlaceHolder1_btnRefundRejectAll");
	    
	    
	    
	    /**
	     * TC0011652 & TC0011655 - Action without selection (Negative Testing)
	     */
	    public void performActionWithoutSelection(String action) throws IOException {
	    	driver.get(baseUrl+"/ViewInitiateRefund");
	    	
	        if(action.equalsIgnoreCase("Approve")) driver.findElement(approveBtn).click();
	        else driver.findElement(rejectBtn).click();
	     //   CommonUtils.captureScreenshot_pass(driver, "AlertMsg_" + action, "TC0011655_1");
	        // Handling the browser alert that should pop up
	        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(40));
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String msg = alert.getText();
	        alert.accept();
	    }
	    
	// 🔹 Search Role and Click Edit
	public void searchAndEditRole(String roleName) throws InterruptedException {
          driver.get(baseUrl+"/ViewRoles");
	    // Search textbox
	    WebElement searchBox = driver.findElement(
	            By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtSearch']"));

	    searchBox.clear();
	    searchBox.sendKeys(roleName);

	    // Search button
	    driver.findElement(
	            By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();

	    Thread.sleep(3000);

	    // Click Edit button for searched role
	    driver.findElement(
	            By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_gvRoles_ctl02_lnkbtnEdit\"]/img"))
	            .click();

	    Thread.sleep(5000);
	}
	// 🔹 Select Create Checkbox
	public void selectCreateCheckbox(String moduleName) throws InterruptedException {

		 WebElement createCheckbox = driver.findElement(
		            By.xpath("(//label[contains(text(),'" + moduleName + "')]/ancestor::tr)[2]//label[contains(text(),'Create')]"));

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    if (!createCheckbox.isSelected()) {

	        js.executeScript("arguments[0].click();", createCheckbox);

	        System.out.println("Create Checkbox Selected for Module : " + moduleName);
	    } 
	    else {

	        System.out.println("Create Checkbox already Selected for Module : " + moduleName);
	    }

	    Thread.sleep(2000);
	}
	  public void performExtract() throws IOException {
		  driver.get(baseUrl+"/ViewInitiateRefund");
        driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnExtract")).click();
        CommonUtils.scroll_down(driver);
        CommonUtils.captureScreenshot_pass(driver, "Extract_Triggered", "TC0011669_TC0011667 + Extract when no records");
        CommonUtils.scroll_up(driver);
        
    }
	public void selectExtractCheckbox(String moduleName) throws InterruptedException {

		 WebElement createCheckbox = driver.findElement(
		            By.xpath("(//label[contains(text(),'" + moduleName + "')]/ancestor::tr)[2]//label[contains(text(),'Extract')]"));

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    if (!createCheckbox.isSelected()) {

	        js.executeScript("arguments[0].click();", createCheckbox);

	        System.out.println("Extract Checkbox Selected for Module : " + moduleName);
	    } 
	    else {

	        System.out.println("Extract Checkbox already Selected for Module : " + moduleName);
	    }

	    Thread.sleep(2000);
	}
	// 🔹 Extract Create Checkbox Status
	public boolean getCreateCheckboxStatus(String moduleName) {

	    WebElement createCheckbox = driver.findElement(
	            By.xpath("//label[contains(text(),'" + moduleName + "')]/ancestor::tr//input[@type='checkbox' and contains(@id,'Create')]"));

	    boolean status = createCheckbox.isSelected();

	    System.out.println("Create Checkbox Status for " + moduleName + " : " + status);

	    return status;
	}
}
