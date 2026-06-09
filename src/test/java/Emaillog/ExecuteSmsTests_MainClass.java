package Emaillog;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import Excels.Excels;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

import java.awt.AWTException;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.TimeUnit;

public class ExecuteSmsTests_MainClass extends BaseSetup{
	
	// open browser
		@BeforeTest
		public void setUp() throws BiffException, AWTException, Exception {
			
			driver = getDriver();
			driver.get(baseUrl);
			driver.manage().window().maximize();
			

			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			// Login to Admin
			Thread.sleep(4000);
			CommonUtils.AdminLogin(driver);
			System.out.println("Scenario  31 started");

			// Elements.Existing_User_Radio_Btn.click();
			CommonUtils.Reports("Emails//SMS_Validation_IN_Log.html", "SMS_Validation_IN_Log");
			CommonUtils.ModuleName = "SMS_Validation_IN_Log";

		}
		
		
     @Test
    public static void SMSValidation() {
        // Initialize your WebDriver (Update path or use WebDriverManager as needed)
       
        
        // Navigate to your SMS Log Platform URL
      //  driver.get("https://your-fossil-internal-url.com/sms-log"); 

        String excelFilePath = Excels.filepath1 + "EmailLog\\SMSTemplates.xlsx";

        try (FileInputStream fis = new FileInputStream(new File(excelFilePath));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0);

            // Dynamically map column indexes based on headers seen in your screenshot
            int contentIdx = -1;
            int testCaseIdIdx = -1;

            for (Cell cell : headerRow) {
                String headerName = cell.getStringCellValue().trim();
                if (headerName.equalsIgnoreCase("SMSTemplateContent")) {
                    contentIdx = cell.getColumnIndex();
                } else if (headerName.equalsIgnoreCase("SMSTemplateName")) {
                    testCaseIdIdx = cell.getColumnIndex();
                }
            }

            if (contentIdx == -1 || testCaseIdIdx == -1) {
                System.err.println("Could not find correct header columns in Excel sheet.");
                return;
            }

            // Iterate through data rows skipping header row 0
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell contentCell = row.getCell(contentIdx);
                Cell idCell = row.getCell(testCaseIdIdx);

                if (contentCell != null && idCell != null) {
                    String searchText = contentCell.getStringCellValue().trim();
                    String testCaseId = idCell.getStringCellValue().trim();

                    // Skip processing empty rows
                    if (searchText.isEmpty() || testCaseId.isEmpty()) continue;

                    // Execute Automation Test Process
                    try {
                    	SMS_template_Helpercalss.verifySmsTrigger(driver, testCaseId, searchText);
                    } catch (Exception e) {
                        System.err.println("Error executing test row " + i + " due to element exception: " + e.getMessage());
                        CommonUtils.scroll_down(driver);
                        CommonUtils.captureScreenshot_fail(driver, testCaseId+" SMS not trigerd", "RESULT [FAIL]: SMS was NOT triggered for: \"" + testCaseId + "\"");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Cleanup session
            driver.quit();
        }
    }
}