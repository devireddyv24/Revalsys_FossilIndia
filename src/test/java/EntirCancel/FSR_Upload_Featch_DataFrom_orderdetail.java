package EntirCancel;

import java.awt.AWTException;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.klm.base.BaseSetup;
import com.klm.elements.Elements;

import elements.UploadsElements;
import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class FSR_Upload_Featch_DataFrom_orderdetail extends BaseSetup {

    public static void main(WebDriver driver) throws BiffException, AWTException, Exception {
    	 String filepath = null;
    	 String orderNum = "FSIN5281306426";

        try {
            driver.get("https://team.fossil.in//ViewOrders");
            
            // 1. Search for Order Number
           
            WebElement searchBox = driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtSearch']"));
            searchBox.sendKeys(orderNum);
            driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")).click();
            
         // 2. Set Dynamic Filename and Handle Old File
            String fileName = orderNum+1 + ".xlsx"; 
            File fileCheck = new File(fileName);
            if (fileCheck.exists()) {
                fileCheck.delete(); // Removes old version if it exists
            }

            // 2. Click Edit
            Thread.sleep(2000); // Wait for search results
            driver.findElement(By.xpath("//a[contains(@class, 'edit') or contains(., 'Edit')]")).click();

            // 3. Navigate to Order Details and Scrape Products
            Thread.sleep(3000);
            
            // Locating the product rows in "ORDER PRODUCT DETAILS" section
            List<WebElement> productRows = driver.findElements(By.xpath("(//table[@class='viewpage-tbl']//tr)"));
            
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Orders");
            
            // Create Headers
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("ItemNo");
            headerRow.createCell(1).setCellValue("NetSalesActual");
            headerRow.createCell(2).setCellValue("OrderNo");

            int rowCount = 1;
            for(int i=1;i<=productRows.size();i++) {
            
           // for (WebElement row : productRows) {
                String status = driver.findElement(By.xpath("(//table[@class='viewpage-tbl']//tr)["+i+"]//span[contains(@id,'StoreProductName')]")).getText();
                
                // Filter by "READY TO SCAN"
                if (status.toUpperCase().contains("READY TO SCAN")) {
                    // Adjust these XPaths based on the actual PID and Amount labels in the UI
                    WebElement productElement = driver.findElement(By.xpath("(//table[@class='viewpage-tbl']//tr)["+i+"]//span[contains(@id, 'spnSizeName')]"));
                 // 2. Get the full text: " ML3681001 / Size : Free Size"
                    String fullText = productElement.getText();

                    // 3. Split by "/" and take the first part, then trim whitespace
                    String productCode = fullText.split("/")[0].replace("PID :", "").trim();

                    System.out.println("Clean Product Code: " + productCode);
                    
                    String amount = driver.findElement(By.xpath("(//table[@class='viewpage-tbl']//tr)["+i+"]//span[contains(@id,'TotalPrice')]")).getText().replaceAll("[^0-9.]", "");
                    
                    // Clean string (remove ₹, commas, spaces) and convert to double
    	            String cleanedAmount=amount.replace("₹.", "");
    	            cleanedAmount.replace(",", "");
    	            // cleanedAmount = amountText.replaceAll("[^0-9.]", "");
                   
    	         // If the string ends with a period from the UI text, remove the last character
    	         if (cleanedAmount.endsWith(".")) {
    	             cleanedAmount = cleanedAmount.substring(0, cleanedAmount.length() - 1);
    	         }

    	         // Check if there are still multiple points (e.g., "1200.00.00")
    	         if (cleanedAmount.indexOf(".") != cleanedAmount.lastIndexOf(".")) {
    	             // Keep only the text before the second decimal point
    	             int secondPointIndex = cleanedAmount.indexOf(".", cleanedAmount.indexOf(".") + 1);
    	             cleanedAmount = cleanedAmount.substring(0, secondPointIndex);
    	         }
    	      // Remove the first dot if it exists at the start
    	         if (cleanedAmount.startsWith(".")) {
    	        	 cleanedAmount = cleanedAmount.substring(1);
    	         }
    	      // Convert to Double for Excel numeric format
    	         double cleanAmount = Double.parseDouble(cleanedAmount);
                    
                    
                    
                    Row dataRow = sheet.createRow(rowCount++);
                    dataRow.createCell(0).setCellValue(productCode);
                    dataRow.createCell(1).setCellValue(cleanAmount+"");
                    dataRow.createCell(2).setCellValue(orderNum);
                }
            }

         // 6. Save File with Dynamic Name
            try (FileOutputStream fileOut = new FileOutputStream(fileName)) {
                workbook.write(fileOut);
                System.out.println("--------------------------------------------------");
                System.out.println("FILE GENERATION SUCCESSFUL");
                System.out.println("File Name: " + fileName);
                System.out.println("Full Path: " + fileCheck.getAbsolutePath());
                System.out.println("--------------------------------------------------");
                System.out.println("Success! Created file: " + fileName);
                filepath=fileCheck.getAbsolutePath();
            }
            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
           // driver.quit();
        }
        uploadFSR(filepath,driver,orderNum);
        
    }
    
  
	public static void uploadFSR(String fileName, WebDriver driver,String ordernumber) throws BiffException, AWTException, Exception {
		UploadsElements	Elements = PageFactory.initElements(driver, UploadsElements.class);
				
				driver.navigate().to(baseUrl+"/AddFSRReconciliationUpload");
				// Construct the upload page URL
				Elements.UploadFile.sendKeys(fileName);

				CommonUtils.Thread_Sleep(1);
				Elements.savebtn.click();
				CommonUtils.Thread_Sleep(1);
				Elements.successmsg.isDisplayed();
				CommonUtils.Thread_Sleep(1);
				Elements.closebtn.click();
				CommonUtils.Thread_Sleep(1);
				String data;
				if(ordernumber.contains(".xlsx")) {
					data = ordernumber.replace(".xlsx", "");
				}
				else {
					data=ordernumber.replace(".xls", "");
				}
				Elements.searchbar.sendKeys(data);
				CommonUtils.Thread_Sleep(1);
				for (int j = 1; j <= 10; j++) {

					try {
						Thread.sleep(6000);
						Elements.searchbtn.click();
						Thread.sleep(3000);
						if (Elements.DownloadOriginalFile.isDisplayed() && Elements.DownloadSuccessData.isDisplayed()) {
							CommonUtils.captureScreenshot_pass(driver, data, "File got success for valid file");
							System.out.println("File got success for valid file");
							break;
						} // if close
					} // try close
					catch (Exception e) {

					} // catch close
				} // fo

			}


		}
		


	
    

