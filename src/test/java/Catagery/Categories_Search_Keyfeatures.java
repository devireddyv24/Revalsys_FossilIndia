package Catagery;

import java.awt.AWTException;
import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import utils.CommonUtils;




public class Categories_Search_Keyfeatures extends BaseSetup {

    private WebDriverWait wait;

    @Test
    public void CategorySearch() throws AWTException, Exception {

        driver = getDriver();
        driver.manage().window().maximize();
        CommonUtils.WSI_AdminLogin(driver);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get(baseUrl + "/ViewCategory");

        // ✅ Excel File
        File fi = new File(System.getProperty("user.dir") + "//src//resources//FI Live Categ MasterAttri.xls");
        FileInputStream fis = new FileInputStream(fi);
        HSSFWorkbook workbook = new HSSFWorkbook(fis);

        DataFormatter formatter = new DataFormatter();

        // ✅ Main Sheet (Index 0)
        HSSFSheet mainSheet = workbook.getSheetAt(0);

        for (int rowIndex =1; rowIndex <= 254; rowIndex++) {

            try {
                Row mainRow = mainSheet.getRow(rowIndex);
                if (mainRow == null) continue;

                // 🔍 Get Search Value
                String searchValue = formatter.formatCellValue(mainRow.getCell(6)).trim();  // enter thirdparty number

               
                // 🔍 Search
                WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(
                        By.id("ctl00_ContentPlaceHolder1_txtSearch")));
                searchBox.clear();
                searchBox.sendKeys(searchValue);

                driver.findElement(By.id("ctl00_ContentPlaceHolder1_btnSearch")).click();

                // 🟢 Click first result
                WebElement firstResult = wait.until(ExpectedConditions.elementToBeClickable(
                        By.id("ctl00_ContentPlaceHolder1_gvCategory_ctl02_lnkbtnTitle")));
                firstResult.click();

                // Wait page load
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.id("ctl00_ContentPlaceHolder1_chkIsPublish")));

                // 👉 Click Attribute tab
                driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkProductDisplayAttributes']")).click();

                // 📄 Get sheet name from column 4
                String facetSheetName = formatter.formatCellValue(mainRow.getCell(4)).trim();
                System.out.println(facetSheetName);
                HSSFSheet facetSheet = workbook.getSheet(facetSheetName);

                if (facetSheet == null) {
                    System.out.println("❌ Sheet not found: " + facetSheetName);
                    driver.navigate().to(baseUrl + "/ViewCategory");
                    continue;
                }

                // 🔎 Find Key features Column
                Row headerRow = facetSheet.getRow(0);
                int facetsColIndex = -1;

                for (int col = 0; col < headerRow.getLastCellNum(); col++) {
                	
                	 Cell cell = headerRow.getCell(col);
                	    if (cell == null) continue;
                	
                    String header = formatter.formatCellValue(cell)
                    		.replace("\u00A0", "")   // remove non-breaking spaces
                            .trim()
                            .toLowerCase();
                    System.out.println("Header Found: [" + header + "]");
                    
                    if (header.equals("key features")) {
                        facetsColIndex = col;
                        break;
                    }
                }

                if (facetsColIndex == -1) {
                    System.out.println("❌ Key features column not found in: " + facetSheetName);
                    driver.navigate().to(baseUrl + "/ViewCategory");
                    continue;
                }

                // 🔁 Loop Attributes
                for (int r = 1; r <= facetSheet.getLastRowNum(); r++) {

                    Row row = facetSheet.getRow(r);
                    if (row == null) continue;

                    String facetName = formatter.formatCellValue(row.getCell(facetsColIndex)).trim();
                    if (facetName.isEmpty()) continue;

                    try {
                        String xpath = "//label[contains(normalize-space(),'"+facetName+"') and contains(@for,'_chkKeyFeatures')]//preceding::input[@type='checkbox'][1]";

                        WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));

                        ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].scrollIntoView({block:'center'});", checkbox);

                        if (!checkbox.isSelected()) {
                            ((JavascriptExecutor) driver).executeScript(
                                    "arguments[0].click();", checkbox);
                            System.out.println("✅ Selected: " + facetName);
                        } else {
                            System.out.println("⚠️ Already Selected: " + facetName);
                        }

                    } catch (TimeoutException e) {
                        System.out.println("❌ Not Found: " + facetName);
                    }
                }
                CommonUtils.scroll_down(driver);
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")).click();

                // 🔙 Back to category list
                driver.navigate().to(baseUrl + "/ViewCategory");

            } catch (Exception e) {
                System.out.println("❌ Error in row: " + rowIndex + " -> " + e.getMessage());
                driver.navigate().to(baseUrl + "/ViewCategory");
            }
        }

        workbook.close();
        fis.close();
    }
}