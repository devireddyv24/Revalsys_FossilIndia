package NavisonLog;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

import jxl.read.biff.BiffException;
import utils.CommonUtils;

import org.openqa.selenium.support.ui.ExpectedConditions;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.Comparator;

//Every time execute the script in TEst ng Only Don't run in Java 

public class NavisionLogAutomation_MainClass extends BaseSetup{
	
	  String a[]= {"FI2144072369","FI0593913109"};   // every time change the ordernumbers 
	
	
	public static void main(String[] args) throws BiffException, InterruptedException, IOException, AWTException, Exception {
		 // Initialize WebDriver
         driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         CommonUtils.AdminLogin(driver);
         XMLToExcelWithTimestamp.filepath();
         
         EmailLogAutomation.verifyEmailLogSearch("Ready to dispatch orders","TC0010725",driver);
         
         String a[]= {"FI2144072369","FI0593913109"};
         for (String string : a) {
        	 Navisonlog(string);
		}
         
         
	}
	
	@Test
	public void navisonValiddata() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		// Initialize WebDriver
        driver = getDriver();
        CommonUtils.Reports("FSR_Upload//FSR_Upload_Validdata.html", "FSR_Upload_Validdata");
		CommonUtils.ModuleName = "FSR_Upload_Validdata";

       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        CommonUtils.AdminLogin(driver);
        XMLToExcelWithTimestamp.filepath();
        
        EmailLogAutomation.verifyEmailLogSearch("Ready to dispatch orders","TC0010725",driver);
        
    //    String a[]= {"FI2144072369","FI0593913109"};
        for (String string : a) {
       	 Navisonlog(string);
		}
        
        String excelpath=XMLToExcelWithTimestamp.excelOutputPath;
        
        //Calling FSRUploadFile
        FSRUpload FSRupload=new FSRUpload();
        FSRupload.FSRUpload(excelpath);
        
	}
	
	//Helper Method

	public static void featchnavisonlog(String ordernumber) throws BiffException, InterruptedException, IOException, AWTException, Exception {
		// Initialize WebDriver
     //   driver = getDriver();
       // CommonUtils.Reports("FSR_Upload//FSR_Upload_Validdata.html", "FSR_Upload_Validdata");
		// CommonUtils.ModuleName = "FSR_Upload_Validdata";

       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        CommonUtils.AdminLogin(driver);
        XMLToExcelWithTimestamp.filepath();
        
        EmailLogAutomation.verifyEmailLogSearch("Ready to dispatch orders","TC0010725",driver);
        
      //  String a[]= {"FI2144072369","FI0593913109"};
      //  for (String string : a) {
       	 Navisonlog(ordernumber);
	//	}
        
        String excelpath=XMLToExcelWithTimestamp.excelOutputPath;
        
        //Calling FSRUploadFile
        FSRUpload FSRupload=new FSRUpload();
        FSRupload.FSRUpload(excelpath);
        
	}public static void featchnavisonlog1(String ordernumber) throws BiffException, InterruptedException, IOException, AWTException, Exception {
		// Initialize WebDriver
	     //   driver = getDriver();
	       // CommonUtils.Reports("FSR_Upload//FSR_Upload_Validdata.html", "FSR_Upload_Validdata");
			// CommonUtils.ModuleName = "FSR_Upload_Validdata";

	       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        CommonUtils.AdminLogin(driver);
	        XMLToExcelWithTimestamp.filepath();
	        
	        EmailLogAutomation.verifyEmailLogSearch("Ready to dispatch orders","TC0010725",driver);
	        
	      //  String a[]= {"FI2144072369","FI0593913109"};
	      //  for (String string : a) {
	        Navisonlog1(ordernumber);
		//	}
	        
	        String excelpath=XMLToExcelWithTimestamp.excelOutputPath;
	        
	        //Calling FSRUploadFile
	        FSRUpload FSRupload=new FSRUpload();
	        FSRupload.InvalidFSRUpload(excelpath);
	        
		}

	

    public static void Navisonlog(String ordernumber) {
    	
    	
    	
    	
        // Initialize WebDriver
		/*
		 * WebDriver driver = new ChromeDriver(); 
		 */
    	WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(10));
        

        try {
        	// CommonUtils.AdminLogin(driver);
             driver.get(baseUrl+"/NavisionLog");
             Thread.sleep(3000);

            // 1. Enter Order Number
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtSearchword']")));
            searchInput.sendKeys(ordernumber);

            // 2. Select Navision Process: "Push Orders"
            WebElement processDropdown = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlSAPProcess']"));
            Select selectProcess = new Select(processDropdown);
            selectProcess.selectByVisibleText("Push Orders");

            // 3. Click Search Button
            WebElement searchBtn = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']"));
            searchBtn.click();

            // 4. Click Show Request XML (appears after search results load)
            WebElement showXmlBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Show Request XML']")));
            showXmlBtn.click();

            // 5. Click the actual XML Request Link
            WebElement xmlFileLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvSAPPIReport_ctl02_lnkRequestXML']")));
            
            System.out.println("Clicking on file: " + xmlFileLink.getText());
            xmlFileLink.click();
            CommonUtils.captureScreenshot_pass(driver, "TC0010724_OrderPushed To Navison", "TC0010724_OrderPushed To Navison");
            Thread.sleep(8000);
            System.out.println(validateNavisionLogDownload());
            XMLToExcelWithTimestamp.insertdata(validateNavisionLogDownload());
         //   String excelpath=XMLToExcelWithTimestamp.excelOutputPath;
            
            //Calling FSRUploadFile
         //   FSRUpload FSRupload=new FSRUpload();
         //   FSRupload.FSRUpload(excelpath);
            
            
            

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // driver.quit();
        }
    }
    

    public static void Navisonlog1(String ordernumber) {
    	
    	
    	
    	
        // Initialize WebDriver
		/*
		 * WebDriver driver = new ChromeDriver(); 
		 */
    	WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(10));
        

        try {
        	// CommonUtils.AdminLogin(driver);
             driver.get(baseUrl+"/NavisionLog");
             Thread.sleep(3000);

            // 1. Enter Order Number
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtSearchword']")));
            searchInput.sendKeys(ordernumber);

            // 2. Select Navision Process: "Push Orders"
            WebElement processDropdown = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlSAPProcess']"));
            Select selectProcess = new Select(processDropdown);
            selectProcess.selectByVisibleText("Push Orders");

            // 3. Click Search Button
            WebElement searchBtn = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']"));
            searchBtn.click();

            // 4. Click Show Request XML (appears after search results load)
            WebElement showXmlBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Show Request XML']")));
            showXmlBtn.click();

            // 5. Click the actual XML Request Link
            WebElement xmlFileLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvSAPPIReport_ctl02_lnkRequestXML']")));
            
            System.out.println("Clicking on file: " + xmlFileLink.getText());
            xmlFileLink.click();
            CommonUtils.captureScreenshot_pass(driver, "TC0010724_OrderPushed To Navison", "TC0010724_OrderPushed To Navison");
            Thread.sleep(8000);
            System.out.println(validateNavisionLogDownload());
            XMLToExcelWithTimestamp.insertdata1(validateNavisionLogDownload());
         //   String excelpath=XMLToExcelWithTimestamp.excelOutputPath;
            
            //Calling FSRUploadFile
         //   FSRUpload FSRupload=new FSRUpload();
         //   FSRupload.FSRUpload(excelpath);
            
            
            

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // driver.quit();
        }
    }
    
    
    /**
     * Waits for and retrieves the absolute path of the most recently downloaded .txt file.
     * Updated to target .txt files specifically for Navision Log processing.
     */
    public static String getLatestDownloadedFilePath(String downloadPath) {
        File dir = new File(downloadPath);
        // 15 second timeout to allow the browser to finish writing the file
        long endTime = System.currentTimeMillis() + 15000; 

        while (System.currentTimeMillis() < endTime) {
            // Filter specifically for .txt files
            File[] files = dir.listFiles((d, name) -> name.toLowerCase().endsWith(".txt"));
            
            if (files != null && files.length > 0) {
                // Sort files by last modified date (newest first)
                Arrays.sort(files, Comparator.comparingLong(File::lastModified).reversed());
                
                // Return the absolute path of the newest .txt file
                return files[0].getAbsolutePath();
            }
            
            try { 
                Thread.sleep(1000); // Wait 1 second before polling again
            } catch (InterruptedException e) { 
                e.printStackTrace(); 
            }
        }
        return null; // Return null if no .txt file appears within timeout
    }

    /**
     * Validates the downloaded Navision Log .txt file.
     */
    public static String validateNavisionLogDownload() throws Exception {
        // 1. Ensure the directory path matches your local environment
        String downloadFolder = "C:\\Downloads\\InvoicePDF"; 
        
        // 2. Fetch latest .txt file
        String filePath = getLatestDownloadedFilePath(downloadFolder);
        
        if (filePath != null) {
            System.out.println("Successfully found latest Navision Log: " + filePath);
            
            // Here you can call your XMLDataExtractor logic:
            // XMLDataExtractor.processFile(filePath);
            
        } else {
            // Fails the test if the file doesn't appear within the 15s timeout
            Assert.fail("No .txt file found in " + downloadFolder + " after waiting 15 seconds.");
        }
        
        return filePath;
    }
    
    
}