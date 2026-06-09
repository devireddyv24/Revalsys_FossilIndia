package NavisonLog;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import Excels.Excels;
import elements.UploadsElements;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class InvalidFSR_Uploads extends BaseSetup {
    public static String LargeFile = "FSR_Upload_Invaliddata6.xlsx"; // Change filename and update data as needed
    public static String EmptyExcelfile = "EmptyExcelFile5.xlsx"; // every time change the File Name
    public static String pdffile = "invoicedetails-fi1536439387_11_may_2026_12_33_04_pm.pdf";
    public static String pngfile = "New Customer regidter.png";
    public static String txtfile = "order_fi0593913109_12_may_2026_04_32_pm.txt";
    public static String mp4file = "revalsys13323.mp4";
     
    public static String invalidHeader = "FSR_Upload_Invalidheader5.xlsx";  // every time change the File Name
    public static String invalidPrice = "FSR_Upload_InvalidPricedata5.xlsx";  // every time change the File Name
    
    public static String DuplicateFile = LargeFile;
    
    @BeforeClass
    public void openbrowser() throws BiffException, InterruptedException, IOException, AWTException, Exception {
        driver = getDriver();
        driver.manage().window().maximize();
        
        driver.get(baseUrl);
        CommonUtils.Thread_Sleep(3);
        CommonUtils.AdminLogin(driver);
        CommonUtils.ModuleName = "FSR_Upload";
        CommonUtils.Reports("FSR_Upload/FSR_Upload_InvalidData.html", "FSR_Upload_Invaliddata");
    }
    
    @Test
    public void verifyFSRFileUploadValidation() throws Exception {
        // Invalid file format validations (Uncomment if needed)
        // uploadFSRFile(pdffile, "TC0010731");
        // uploadFSRFile(pngfile, "TC0010732");
        // uploadFSRFile(txtfile, "TC0010733");
        // uploadFSRFile(mp4file, "TC0010734");

        // Valid/Invalid Excel file validations
        uploadFSRFile(LargeFile, "TC0010740_TC0010735_TC0010744_The system successfully accepted and processed the large data file with valid headers. The uploaded file details were displayed correctly in the Upload File List page. The total, successful, error, and duplicate record counts Should verify manually.");
        try {
        WebElement results=driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_gvFSRReconciliationUpload\"]/tbody/tr[2]/td/div/div[1]/div/div[2]/span[1]/strong"));
        if(results.isDisplayed()) {
        	CommonUtils.captureScreenshot_pass(driver, "TC0010744", "TC0010744_  File Name, Total Records, Error Records, Date Schedule, Created By, Date Created, Date Updated, File Upload Status, and Download Original File are displaying");
        }
        }
        catch (Exception e) {
			// TODO: handle exception
		}
        WithoutUploadingFile("TC0010734");

        uploadFSRFile(EmptyExcelfile, "TC0010736_TC0010746_Empty_excelfile_withoutheaders_FileStatus_is_Updating");
       
        uploadFSRFile(invalidHeader, "TC0010736_Invalid Header file");
        
        DublicateFile(DuplicateFile, "TC0010739_Duplicate File");
        InvalidPriceUpload(invalidPrice, "TC0010728_TC0010747_Reconciliation_Price Mismatch");
        Thread.sleep(3000);
        EmailLogAutomation.verifyEmailLogSearch("FSR Reconciliation", "TC0010730", driver);

        System.out.println("All file upload validations executed successfully.");
    }

    // =======================================================
    // Common Method to Decide Which Upload Method to Execute
    // =======================================================
    public void uploadFSRFile(String filePath, String testcaseid) throws Exception {
        String lowerFile = filePath.toLowerCase();

        // Check for invalid file extensions
        if (lowerFile.endsWith(".pdf") || lowerFile.endsWith(".png") || 
            lowerFile.endsWith(".txt") || lowerFile.endsWith(".mp4")) {
            System.out.println("Invalid file format detected. Executing invalidfiles() method.");
            invalidfiles(filePath, testcaseid);
        } else {
            System.out.println("Excel format detected. Executing InvalidFSRUpload() method.");
            InvalidFSRUpload(filePath, testcaseid);
        }
    }

    // =======================================================
    // Invalid File Upload Method
    // =======================================================
    public void invalidfiles(String Filename, String testcaseid) throws BiffException, AWTException, Exception {
        String Filename1 = Excels.FSR_Upload + Filename;
        UploadsElements Elements = PageFactory.initElements(driver, UploadsElements.class);

        int lastSeparatorIndex = Filename.lastIndexOf("\\");
        String fileName = Filename.substring(lastSeparatorIndex + 1);

        System.out.println("File Name: " + fileName + " and Full path " + Filename);
        driver.navigate().to(baseUrl + "/AddFSRReconciliationUpload");

        Elements.UploadFile.sendKeys(Filename1);
        Thread.sleep(3000);
        Elements.savebtn.click();

        try {
            WebElement errormessage = driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_revItemMasterFile']"));
            CommonUtils.captureScreenshot_pass(driver, testcaseid, testcaseid + "_ Error verification: " + errormessage.getText());
        } catch (Exception e) {
            WebElement error = driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblError']"));
            if (error.isDisplayed()) {
                CommonUtils.captureScreenshot_pass(driver, testcaseid, testcaseid + "_ Validation successful: Duplicate or format file rejected.");
            } else {
                CommonUtils.captureScreenshot_fail(driver, testcaseid, testcaseid + "_ Failure: Duplicate or format file incorrectly accepted.");
            }
        }
        System.out.println("Invalid file validation completed successfully.");
    }
    public void DublicateFile(String Filename, String testcaseid) throws BiffException, AWTException, Exception {
        String Filename1 = Excels.FSR_Upload + Filename;
        UploadsElements Elements = PageFactory.initElements(driver, UploadsElements.class);

        int lastSeparatorIndex = Filename.lastIndexOf("\\");
        String fileName = Filename.substring(lastSeparatorIndex + 1);

        System.out.println("File Name: " + fileName + " and Full path " + Filename);
        driver.navigate().to(baseUrl + "/AddFSRReconciliationUpload");

        Elements.UploadFile.sendKeys(Filename1);
        Thread.sleep(3000);
        Elements.savebtn.click();

        try {
            WebElement errormessage = driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblError']"));
            CommonUtils.captureScreenshot_pass(driver, testcaseid, testcaseid + "_ Error verification: " + errormessage.getText());
        } catch (Exception e) {
            WebElement error = driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblError']"));
            if (error.isDisplayed()) {
                CommonUtils.captureScreenshot_pass(driver, testcaseid, testcaseid + "_ Validation successful: Duplicate or format file rejected.");
            } else {
                CommonUtils.captureScreenshot_fail(driver, testcaseid, testcaseid + "_ Failure: Duplicate or format file incorrectly accepted.");
            }
        }
        System.out.println("Dublicate file validation completed successfully.");
    }
    
    // =======================================================
    // Missing File Upload Method
    // =======================================================
    public void WithoutUploadingFile(String testcaseid) throws BiffException, AWTException, Exception {
        UploadsElements Elements = PageFactory.initElements(driver, UploadsElements.class);

        driver.navigate().to(baseUrl + "/AddFSRReconciliationUpload");
        Thread.sleep(3000);
        Elements.savebtn.click();

        try {
            WebElement errormessage = driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_revItemMasterFile']"));
            CommonUtils.captureScreenshot_pass(driver, testcaseid, testcaseid + "_ Without Uploading File Click On Save Button: " + errormessage.getText());
        } catch (Exception e) {
            WebElement error = driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblError']"));
            if (error.isDisplayed()) {
                CommonUtils.captureScreenshot_pass(driver, testcaseid, testcaseid + "_ Validation verified via fallback label.");
            } else {
                CommonUtils.captureScreenshot_fail(driver, testcaseid, testcaseid + "_ Validation missing without file attachment.");
            }
        }
        System.out.println("Missing file validation completed successfully.");
    }

    // =======================================================
    // Valid/Invalid Layout Excel Upload Method
    // =======================================================
    public void InvalidFSRUpload(String fullPath, String testcaseid) throws BiffException, AWTException, Exception {
        String Filename1 = Excels.FSR_Upload + fullPath;
        UploadsElements Elements = PageFactory.initElements(driver, UploadsElements.class);

        int lastSeparatorIndex = fullPath.lastIndexOf("\\");
        String fileName = fullPath.substring(lastSeparatorIndex + 1);

        System.out.println("File Name: " + fileName + " and Full path " + fullPath);
        driver.navigate().to(baseUrl + "/AddFSRReconciliationUpload");

        Elements.UploadFile.sendKeys(Filename1);
        CommonUtils.Thread_Sleep(1);
        Elements.savebtn.click();
        CommonUtils.Thread_Sleep(1);

        Elements.successmsg.isDisplayed();
        CommonUtils.Thread_Sleep(1);
        Elements.closebtn.click();
        CommonUtils.Thread_Sleep(1);

        String data = fileName.endsWith(".xlsx") ? fileName.replace(".xlsx", "") : fileName.replace(".xls", "");
        Elements.searchbar.sendKeys(data);
        CommonUtils.Thread_Sleep(1);

        for (int j = 1; j <= 10; j++) {
            try {
                Thread.sleep(6000);
                Elements.searchbtn.click();
                Thread.sleep(3000);

                try {
                    if (Elements.DownloadOriginalFile.isDisplayed() && Elements.DownloadErroneousData.isDisplayed()) {
                        CommonUtils.captureScreenshot_pass(driver, testcaseid, testcaseid );
                        System.out.println("File processed status caught successfully.");
                        break;
                    }
                } catch (Exception e) {
                    WebElement invalidfile = driver.findElement(By.xpath("//span[contains(text(),'Invalid File')]"));
                    if (invalidfile.isDisplayed()) {
                        CommonUtils.captureScreenshot_pass(driver, "Invalid_File_Status_" + testcaseid, testcaseid + "_ Invalid file status captured explicitly.");
                        break;
                    }
                }
            } catch (Exception e) {
                System.out.println("Retrying search attempt: " + j);
            }
        }

       
    }
    
    // =======================================================
    // Invalid Price Values Field Verification Method
    // =======================================================
    public void InvalidPriceUpload(String fullPath, String testcaseid) throws BiffException, AWTException, Exception {
        String Filename1 = Excels.FSR_Upload + fullPath;
        UploadsElements Elements = PageFactory.initElements(driver, UploadsElements.class);

        int lastSeparatorIndex = fullPath.lastIndexOf("\\");
        String fileName = fullPath.substring(lastSeparatorIndex + 1);

        System.out.println("File Name: " + fileName + " and Full path " + fullPath);
        driver.navigate().to(baseUrl + "/AddFSRReconciliationUpload");

        Elements.UploadFile.sendKeys(Filename1);
        CommonUtils.Thread_Sleep(1);
        Elements.savebtn.click();
        CommonUtils.Thread_Sleep(1);

        Elements.successmsg.isDisplayed();
        CommonUtils.Thread_Sleep(1);
        Elements.closebtn.click();
        CommonUtils.Thread_Sleep(1);

        String data = fileName.endsWith(".xlsx") ? fileName.replace(".xlsx", "") : fileName.replace(".xls", "");
        Elements.searchbar.sendKeys(data);
        CommonUtils.Thread_Sleep(1);

        for (int j = 1; j <= 10; j++) {
            try {
                Thread.sleep(6000);
                Elements.searchbtn.click();
                Thread.sleep(3000);

                try {
                    if (Elements.DownloadOriginalFile.isDisplayed() && Elements.DownloadErroneousData.isDisplayed()) {
                        // FIX: Changed "testcaseid" literal to runtime variable testcaseid
                        CommonUtils.captureScreenshot_pass(driver, testcaseid, testcaseid + " processed as error logs for Invalid Price validation.");
                        System.out.println("File processed successfully.");
                        break;
                    }
                } catch (Exception e) {
                    WebElement invalidfile = driver.findElement(By.xpath("//span[contains(text(),'Invalid File')]"));
                    if (invalidfile.isDisplayed()) {
                        CommonUtils.captureScreenshot_pass(driver, "Invalid_File_Status_Generated_" + testcaseid, testcaseid + " Invalid file status generated successfully.");
                        break;
                    }
                }
            } catch (Exception e) {
                System.out.println("Retrying search attempt: " + j);
            }
        }
        Thread.sleep(3000);
    }
}