package NavisonLog;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import jxl.read.biff.BiffException;
import utils.CommonUtils;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class EmailLogAutomation extends BaseSetup{

    @Test
    public void emaillog() throws BiffException, InterruptedException, IOException, AWTException, Exception {
    	driver=getDriver();
    	 CommonUtils.AdminLogin(driver);
    	 verifyEmailLogSearch("Ready to dispatch orders","tc02",driver);
    }
    

    /**
     * Searches for a specific text in the Email Log and verifies if results are returned.
     * @param searchText The text to enter in the 'Search Word' box.
     * @param testCaseId The ID for logging/tracking purposes.
     * @throws IOException 
     */
    public static void verifyEmailLogSearch(String searchText, String testCaseId, WebDriver driver) throws IOException {
    	 driver = driver;
    	 driver.get(baseUrl+"/ViewEmailLog");
        System.out.println("Executing Test Case: " + testCaseId);

        try {
            // 1. Locate the 'Search Word' text box and enter text
            // Based on image_58434d.png, this is the input under the "Search Word" label
        	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[text()='Search Word']/following-sibling::input | //input[@placeholder='Search Word']")));
            
            searchBox.clear();
            searchBox.sendKeys(searchText);

            // 2. Click the 'SEARCH' button
            WebElement searchButton = driver.findElement(By.xpath("//*[text()='Search']"));
            searchButton.click();
            try {
            	CommonUtils.scroll_down(driver);
            // 3. Wait for results to load (checking for the presence of result cards)
            // We look for elements containing "SUBJECT:" as seen in image_58434d.png
            By resultLocator = By.xpath("//*[contains(text(), 'Subject:')]");
            
            // Allow time for the DOM to refresh
            Thread.sleep(2000); 
            CommonUtils.scroll_down(driver);

            List<WebElement> results = driver.findElements(resultLocator);

            // 4. Verification Logic
            if (!results.isEmpty()) {
                System.out.println("PASS: [" + testCaseId + "] Mail found for search term: " + searchText);
                CommonUtils.captureScreenshot_pass(driver,searchText, testCaseId+"PASS: [" + testCaseId + "] Mail found for search term: " + searchText);
                // Optional: Verify if the first result actually contains the search text
                String firstResultText = results.get(0).getText();
                System.out.println("First Result Found: " + firstResultText);
            } else {
                System.out.println("FAIL: [" + testCaseId + "] No mail records found for: " + searchText);
                CommonUtils.captureScreenshot_fail(driver,testCaseId, testCaseId+" FAIL: [" + testCaseId + "] No mail records found for: " + searchText);
            }
            }
            catch (Exception e) {
				// TODO: handle exception
            	System.out.println("FAIL: [" + testCaseId + "] No mail records found for: " + searchText);
            	CommonUtils.captureScreenshot_fail(driver,testCaseId, testCaseId+" FAIL: [" + testCaseId + "] No mail records found for: " + searchText);
			}

        } catch (Exception e) {
            System.err.println("Error during execution of " + testCaseId + ": " + e.getMessage());
            CommonUtils.captureScreenshot_fail(driver,testCaseId, testCaseId+" FAIL: [" + testCaseId + "] No mail records found for: " + searchText);;
        }
    }
}
