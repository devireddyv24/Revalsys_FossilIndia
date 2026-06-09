package Emaillog;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;
import com.klm.elements.Thank_You_Page_Script_Elements;

import Excels.Excels;
import Scenario31.Scenario_31_OrderPlacing;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

import java.awt.AWTException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class EmaollogValidaton_MainClass extends BaseSetup {
	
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
		CommonUtils.Reports("Emails//Emails_Validation_IN_Log.html", "Emails_Validation_IN_Log");
		CommonUtils.ModuleName = "Emails_Validation_IN_Log";

	}
	@Test
	public void Emails() {

	    String excelFilePath = Excels.filepath1 + "EmailLog\\All_EmailSubjects_New1.xlsx";

	    String targetCol1 = "EmailTemplateSubject";
	    String targetCol2 = "EmailTemplateName";

	    int emailSubjectIndex = -1;
	    int statusIndex = -1;

	    try (FileInputStream fis = new FileInputStream(excelFilePath);
	         XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

	        Sheet sheet = workbook.getSheetAt(0);

	        Row headerRow = sheet.getRow(0);

	        if (headerRow == null) {
	            System.out.println("Header row not found.");
	            return;
	        }

	        for (Cell cell : headerRow) {

	            String header = cell.getStringCellValue().trim();

	            if (header.equalsIgnoreCase(targetCol1)) {
	                emailSubjectIndex = cell.getColumnIndex();
	            }

	            if (header.equalsIgnoreCase(targetCol2)) {
	                statusIndex = cell.getColumnIndex();
	            }
	        }

	        if (emailSubjectIndex == -1 || statusIndex == -1) {

	            System.out.println("Required columns not found.");
	            return;
	        }

	        DataFormatter formatter = new DataFormatter();

	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

	            Row row = sheet.getRow(i);

	            if (row == null) {
	                continue;
	            }

	            String emailSubject = formatter.formatCellValue(row.getCell(emailSubjectIndex));

	            String status = formatter.formatCellValue(row.getCell(statusIndex));
	            String text=formatter.formatCellValue(row.getCell(statusIndex+1));

	            System.out.println(emailSubject + " --> " + status);

	            // Main suspected memory issue
	             EmailLogAutomation.verifyEmailLogSearch(emailSubject, status,text, driver);

	            if (i % 10 == 0) {
	                System.gc();
	            }
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	    }
	}
}