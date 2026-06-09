package Emaillog;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class EmailLogAutomation extends BaseSetup{

    @Test
    public void emaillog() throws BiffException, InterruptedException, IOException, AWTException, Exception {
    	driver=getDriver();
    	 CommonUtils.AdminLogin(driver);
    	// verifyEmailLogSearch("Ready to dispatch orders","tc02",driver);
    }
    

    /**
     * Searches for a specific text in the Email Log and verifies if results are returned.
     * @param searchText The text to enter in the 'Search Word' box.
     * @param testCaseId The ID for logging/tracking purposes.
     * @throws IOException 
     */
    public static void verifyEmailLogSearch(String searchText, String testCaseId,String text, WebDriver driver) throws IOException {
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
            
         
            // Define the dates you want to filter by
            String targetStartDate = "27 May 2026";
            String targetEndDate = "29 May 2026";

            // --- Handle Start Date ---
            // Locating by placeholder/aria-label or accompanying text structure might vary, 
            // but generally, XPaths target the input box directly.
            WebElement startDateInput = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtStartDate']")
            ));
            
            startDateInput.clear();
            startDateInput.sendKeys(targetStartDate);
            
            // Clear existing text securely (sometimes .clear() doesn't trigger change listeners)
         //   startDateInput.sendKeys(Keys.CONTROL + "a");
         //   startDateInput.sendKeys(Keys.DELETE);
        //    startDateInput.sendKeys(targetStartDate);
          //  startDateInput.sendKeys(Keys.ENTER);

			/*
			 * // --- Handle End Date --- WebElement endDateInput =
			 * wait.until(ExpectedConditions.elementToBeClickable( By.
			 * xpath("//input[contains(@id, 'end') or contains(@name, 'end') or ..//label[contains(text(), 'End Date')]]"
			 * ) ));
			 * 
			 * endDateInput.sendKeys(Keys.CONTROL + "a");
			 * endDateInput.sendKeys(Keys.DELETE); endDateInput.sendKeys(targetEndDate);
			 * endDateInput.sendKeys(Keys.ENTER);
			 */
            // --- Trigger Search / Filter ---
            // Locate and click the Search button if applicable (usually below the fields)
            // WebElement searchButton = driver.findElement(By.id("searchButtonId"));
            // searchButton.click();

            System.out.println("Dates filtered successfully.");
            
            

            // 2. Click the 'SEARCH' button
            WebElement searchButton = driver.findElement(By.xpath("//*[text()='Search']"));
            searchButton.click();
            Thread.sleep(4000);
            try {
            	CommonUtils.scroll_down(driver);
            // 3. Wait for results to load (checking for the presence of result cards)
            // We look for elements containing "SUBJECT:" as seen in image_58434d.png
            By resultLocator = By.xpath("//*[contains(text(), 'Subject:')]");
            
            // Allow time for the DOM to refresh
            Thread.sleep(3000); 
          //  CommonUtils.scroll_down(driver);

            List<WebElement> results = driver.findElements(resultLocator);
            
            // 4. Verification Logic
            if (!results.isEmpty()) {
            	
                // Optional: Verify if the first result actually contains the search text
                String firstResultText = results.get(0).getText();
                System.out.println("First Result Found: " + firstResultText);
                CommonUtils.Click(driver.findElement(By.xpath("//img[@src='Images/edit.gif']")));
                
                String emaillog=driver.findElement(By.xpath("//td[contains(@style,'text-align: center; vertical-align: middle; padding')]")).getText();
                
                if(emaillog.contains(text)) {
                	System.out.println(" static data matched");
                	
                }
               
                System.out.println("PASS: [" + testCaseId + "] Mail found for search term: " + searchText);
                CommonUtils.captureScreenshot_pass(driver,searchText, testCaseId+"PASS: [" + testCaseId + "] Mail found for search term: " + testCaseId);
            } else {
                System.out.println("FAIL: [" + testCaseId + "] No mail records found for: " + searchText);
                CommonUtils.captureScreenshot_fail(driver,testCaseId+" mail not trigerd", testCaseId+" FAIL: [" + testCaseId + "] No mail records found for: " + searchText);
            }
            }
            catch (Exception e) {
				// TODO: handle exception
            	System.out.println("FAIL: [" + testCaseId + "] No mail records found for: " + searchText);
            	 CommonUtils.captureScreenshot_fail(driver,testCaseId+" mail not trigerd", testCaseId+" FAIL: [" + testCaseId + "] No mail records found for: " + testCaseId);
			}

        } catch (Exception e) {
            System.err.println("Error during execution of " + testCaseId + ": " + e.getMessage());
            CommonUtils.captureScreenshot_fail(driver," mail trigerd", testCaseId+" mail trigerd");
        }
    }
}
