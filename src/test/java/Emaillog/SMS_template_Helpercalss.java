package Emaillog;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.klm.base.BaseSetup;

import utils.CommonUtils;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SMS_template_Helpercalss extends BaseSetup {

    public static void verifySmsTrigger(WebDriver driver, String testCaseId, String searchText) throws IOException {
    	
    	driver.get(baseUrl+"/ViewSMSLog");
    	
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        System.out.println("--------- Running Test Case: " + testCaseId + " ---------");

        // 1. Locate Search Filter Elements
        WebElement startDateInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ContentPlaceHolder1_txtStartDate"))); // Replace with actual ID
        WebElement searchTextBox = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearch")); // Replace with actual ID/Name
        WebElement searchButton = driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")); // Replace with actual ID

        // 2. Set Dates to Today's Date
        String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")); 
        startDateInput.clear();
        startDateInput.sendKeys(todayDate);

        // 3. Enter Search Keyword (SmsTemplateContent snippet)
        searchTextBox.clear();
        searchTextBox.sendKeys(searchText);

        // 4. Click Search Button
        searchButton.click();

        // 5. Wait until the grid updates/reloads (Waiting for spinner to disappear or grid to be visible)
        // Adjust the locator below to match your table container loader if applicable
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading-spinner"))); 
   
        // 6. Verify if the SMS records exist matching the text block
        // Uses an XPath that dynamically looks for a container containing your unique search text snippet
        String dynamicXpath = "//*[contains(.,'" + searchText + "')]";
        JavascriptExecutor js = (JavascriptExecutor) driver;

	     js.executeScript(
	             "arguments[0].scrollIntoView({block:'center'});",
	             driver.findElement(By.xpath(dynamicXpath)));
        List<WebElement> matchingLogs = driver.findElements(By.xpath(dynamicXpath));

        if (!matchingLogs.isEmpty()) {
            System.out.println("RESULT [PASS]: SMS was successfully triggered for text snippet: \"" + searchText + "\"");
            CommonUtils.captureScreenshot_pass(driver, testCaseId+" SMS trigerd", "RESULT [PASS]: SMS was successfully triggered for t: "+testCaseId );
        } else {
            System.out.println("RESULT [FAIL]: SMS was NOT triggered for text snippet: \"" + searchText + "\"");
            CommonUtils.captureScreenshot_fail(driver, testCaseId+" SMS trigerd", "RESULT [FAIL]: SMS was NOT triggered for: \"" + testCaseId + "\"");
        }
    }
}
