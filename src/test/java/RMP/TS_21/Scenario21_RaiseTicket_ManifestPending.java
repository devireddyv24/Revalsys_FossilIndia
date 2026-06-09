package TS_21;

import static org.testng.Assert.expectThrows;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.lowagie.text.pdf.parser.SimpleTextExtractingPdfContentStreamProcessor;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import BaseSetup.BaseSetup;
import Excels.Excels;
import Utils.CommonUtils;
import elements.BrownTape_elements;
import jxl.read.biff.BiffException;

public class Scenario21_RaiseTicket_ManifestPending extends BaseSetup{
	public BrownTape_elements elements;
	public String OrderNumber;
	public String csvFile = Excels.filepath2+"Scenario 21.csv";
	public String PackingImageFile = Excels.filepath5 + "FTW40531_7.jpg";
	public String PackingVideoFile = Excels.filepath5 + "sample-1080P.mp4";
	public String Manifest=Excels.filepath2+"Manifest.pdf";
	public String OMSURL = baseUrl +"ViewPartnerOrders";
	public String SystemVerified="SYSTEM VERIFIED";
	public String OrderAccepted = "ORDER ACCEPTED";
	public String PickConfirmed = "PICK CONFIRMED";
	public String PackandMarkRTD="PACK AND MARK RTD";
	public String PackedandReadytoShip = "PACKED AND READY TO SHIP";
	public String ManiifestPending = "MANIFEST PENDING";
	public String Ready_For_Dispatch="READY FOR DISPATCH";
	public WebDriverWait wait;
	public int cellValue;
	public Integer quantity;
	public Integer item_discount_value;
	public Integer order_total_amount;
	public String Marketplace_Discount;
	public String Total_Order_Amount;
	public String PartnerProcessURL = baseUrl + "ViewPartnerProcess";
	public String TicketTitle_PickConfirmed = "Shipping label is not received on time";
	public String TicketTitle_Manifest_Pending = "Manifest not received on time";
	public String Ticketmodule = baseUrl+"ViewTickets";
	

	/*

	Scenario:  Check placing order from browntape with single product till delivered status


	 */
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_21//Scenario21_RaiseTicket_ManifestPending";
		CommonUtils.Reports("TS_21//Scenario21_RaiseTicket_ManifestPending.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	
	
//	@Test(priority = 1)
	public void RaiseTicket1() throws Exception{
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);

		int rowNumber = 1; // Row number (0-based index)
		int columnNumber = 0; // Column number (0-based index)


		try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
			String[] row;
			int currentRow = 0;
			while ((row = reader.readNext()) != null) {
				if (currentRow == rowNumber) {
					if (row.length > columnNumber) {
						OrderNumber = row[columnNumber];
						System.out.println("Order Number: " + OrderNumber);
						break; // Found the cell, no need to continue
					} else {
						System.out.println("Column number " + columnNumber + " is out of bounds for row " + rowNumber);
						break;
					}
				}
				currentRow++;
			}
		} catch (IOException | CsvException e) {
			e.printStackTrace();
		}
		
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		for(int i = 0; i<=10; i++) {
		CommonUtils.Thread_Sleep(60);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		try {
		if(elements.Raise_Ticket_View_Orders.isDisplayed()) {
			CommonUtils.Thread_Sleep(3);
			CommonUtils.scroll_down(driver);
			CommonUtils.Thread_Sleep(3);
			CommonUtils.captureScreenshot_pass(driver, "Raise_Ticket_Pick_Confrmed", "Raise ticket button is displaying if order status not updated within 10mins");
			System.out.println("Pass-Raise ticket button is displaying if order status not updated within 10mins");
			break;
		}}
		catch (Exception e) {
			CommonUtils.captureScreenshot_fail(driver, "Raise_Ticket_Pick_Confrmed", "Raise ticket button is not displaying if order status not updated within 10mins");
			System.out.println("Fail-Raise ticket button is not displaying if order status not updated within 10mins");
		}
	}
		
		elements.Raise_Ticket_View_Orders.click();
		CommonUtils.Thread_Sleep(3);
		String Ticket_Title = elements.Ticket_title_textbox.getAttribute("value");
		System.out.println(Ticket_Title);
		if(Ticket_Title.contains(TicketTitle_PickConfirmed)) {
			CommonUtils.captureScreenshot_pass(driver, "Ticket_title_Pick_confirmed", "Ticket title is displaying correctly");
			System.out.println("Pass-Ticket title is displaying correctly");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Ticket_title_Pick_confirmed", "Ticket title is not displaying correctly");
			System.out.println("Fail-Ticket title is not displaying correctly");
		}
		elements.Raiseticketcomment.sendKeys(OrderNumber);
		elements.Raiseticketbtn.click();
		CommonUtils.Thread_Sleep(3);
		String Ticket_Id = elements.Update_Message.getText();
		Ticket_Id = Ticket_Id.replace(" - Ticket Inserted Successfully", "");
		System.out.println(Ticket_Id);
		
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, elements.Update_Message, Ticket_Id, "Ticket raised successfully", "Ticket not raised");
		
		driver.get(Ticketmodule);
		wait.until(ExpectedConditions.visibilityOf(elements.Ticketsearchfield));
		elements.Ticketsearchfield.sendKeys(Ticket_Id);
		elements.Ticketsearchbtn.click();
		CommonUtils.Thread_Sleep(3);
		if(elements.Ticketid.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "TicketModule(1)", "Ticket is displaying in Ticket module");
			System.out.println("Pass-Ticket is displaying in Ticket module");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "TicketModule(1)", "Ticket is not displaying in Ticket module");
			System.out.println("Fail-Ticket is not displaying in Ticket module");
		}
	}
	
	@Test(priority = 2)
	public void StartLabelGeneration() throws Exception{
		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if (!elements.Label_generation_checkbox.isSelected()) {
			elements.Label_generation_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Label Generation Process", "Label Generation process activated");
			System.out.println("Label Generation process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Label Generation Process", "Label Generation process is already activated");
			System.out.println("Label Generation process is already activated");
		}
		if(elements.DownloadManifest_checkbox.isSelected()) {
			elements.DownloadManifest_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Download Manifest Process", "Download Manifest process deactivated");
			System.out.println("Download Manifest process deactivated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Download Manifest Process", "Download Manifest process is already deactivated");
			System.out.println("Download Manifest process is already deactivated");
		}
		
		CommonUtils.Thread_Sleep(3);
		elements.Save_PP_btn.click();
		CommonUtils.Thread_Sleep(3);
	}
	
	@Test(priority = 3)
	public void PackandMarkRTD() throws Exception {	
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		for(int i=0; i<=10; i++) {
			int rowNumber = 1; // Row number (0-based index)
			int columnNumber = 0; // Column number (0-based index)


			try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
				String[] row;
				int currentRow = 0;
				while ((row = reader.readNext()) != null) {
					if (currentRow == rowNumber) {
						if (row.length > columnNumber) {
							OrderNumber = row[columnNumber];
							System.out.println("Order Number: " + OrderNumber);
							break; // Found the cell, no need to continue
						} else {
							System.out.println("Column number " + columnNumber + " is out of bounds for row " + rowNumber);
							break;
						}
					}
					currentRow++;
				}
			} catch (IOException | CsvException e) {
				e.printStackTrace();
			}
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(60);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String packandmarkRTD = elements.Status.getText();
			System.out.println(packandmarkRTD);
			try {
				if(packandmarkRTD.contains(PackandMarkRTD)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "PackandMarkRTD"+i, "Order status updated to Pack and Mark RTD");
					System.out.println("Pass-Order status updated to  Pack and Mark RTD");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "PackandMarkRTD"+i, "Order status not updated to Pack and Mark RTD");
				System.out.println("Pass-Order status not updated to Pack and Mark RTD");
			}
		}
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
		CommonUtils.Thread_Sleep(4);
		CommonUtils.scrolldown(1000);
		CommonUtils.Thread_Sleep(4);

		List<WebElement> PackingImageFields = driver.findElements(By.xpath("//*[@class='viewpage-tbl']/tbody/tr"));
		int NumberofPackingImagefields = PackingImageFields.size();
		System.out.println(NumberofPackingImagefields);

		for(int i=1; i<=NumberofPackingImagefields; i++) {
			WebElement PackingImageField = driver.findElement(By.xpath("//*[@class='viewpage-tbl']/tbody/tr["+i+"]/td/div[1]/div[2]/div[2]/div/div[1]/div/input"));
			PackingImageField.sendKeys(PackingImageFile);
			WebElement Submitbtn = driver.findElement(By.xpath("//*[@class='viewpage-tbl']/tbody/tr["+i+"]/td/div[1]/div[2]/div[2]/div/div[2]/a"));
			Submitbtn.click();
		}
		CommonUtils.Thread_Sleep(3);
		elements.Packingvideofile.sendKeys(PackingVideoFile);
		elements.Submit.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Close_icon));
		elements.Close_icon.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(3);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		String packedandreadytoship = elements.Status.getText();
		System.out.println(packedandreadytoship);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);
		if(packedandreadytoship.contains(PackedandReadytoShip)) {
			CommonUtils.captureScreenshot_pass(driver, "Packed and Ready to Ship", "Order status updated to Packed and Ready to Ship");
			System.out.println("Pass-Order status updated to Packed and Ready to Ship");
		}	else {
			CommonUtils.captureScreenshot_fail(driver, "Packed and Ready to Ship", "Order status not updated to Packed and Ready to Ship");
			System.out.println("Fail-Order status not updated to Packed and Ready to Ship");
		}
	}
	
	
	@Test(priority = 4)
	public void ManifestPending() throws Exception {
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(30);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String manifestpending = elements.Status.getText();
			System.out.println(manifestpending);
			try {
				if(manifestpending.contains(ManiifestPending)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Manifest Pending"+i, "Order status updated to Manifest Pending");
					System.out.println("Pass-Order status updated to Manifest Pending");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Manifest Pending"+i, "Order status not updated to Manifest Pending");
				System.out.println("Pass-Order status not updated to Manifest Pending");
			}
		}
	}
	
	
	@Test(priority = 5)
	public void RaiseTicket2() throws Exception{
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
		elements.Search_txt.clear();
		elements.Search_txt.sendKeys(OrderNumber);
		elements.Start_Date.clear();
		elements.Start_Date.sendKeys(CommonUtils.time);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.scroll_down(driver);
		CommonUtils.Thread_Sleep(3);
		for(int i = 0; i<=10; i++) {
		CommonUtils.Thread_Sleep(60);
		elements.Search_btn.click();
		CommonUtils.Thread_Sleep(3);
		try {
		if(elements.Raise_Ticket_View_Orders.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "Raise_Ticket_Manifest_Pending", "Raise ticket button is displaying if order status not updated within 10mins");
			System.out.println("Pass-Raise ticket button is displaying if order status not updated within 10mins");
			break;
		}}
		catch (Exception e) {
			CommonUtils.captureScreenshot_fail(driver, "Raise_Ticket_Manifest_Pending", "Raise ticket button is not displaying if order status not updated within 10mins");
			System.out.println("Fail-Raise ticket button is not displaying if order status not updated within 10mins");
		}
	}
		
		elements.Raise_Ticket_View_Orders.click();
		CommonUtils.Thread_Sleep(3);
		String Ticket_Title = elements.Ticket_title_textbox.getAttribute("value");
		System.out.println(Ticket_Title);
		if(Ticket_Title.contains(TicketTitle_Manifest_Pending)) {
			CommonUtils.captureScreenshot_pass(driver, "Ticket_title_Pick_confirmed", "Ticket title is displaying correctly");
			System.out.println("Pass-Ticket title is displaying correctly");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Ticket_title_Pick_confirmed", "Ticket title is not displaying correctly");
			System.out.println("Fail-Ticket title is not displaying correctly");
		}
		elements.Raiseticketcomment.sendKeys(OrderNumber);
		elements.Raiseticketbtn.click();
		CommonUtils.Thread_Sleep(3);
		String Ticket_Id = elements.Update_Message.getText();
		Ticket_Id = Ticket_Id.replace(" - Ticket Inserted Successfully", "");
		System.out.println(Ticket_Id);
		
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, elements.Update_Message, Ticket_Id, "Ticket raised successfully", "Ticket not raised");
		
		driver.get(Ticketmodule);
		wait.until(ExpectedConditions.visibilityOf(elements.Ticketsearchfield));
		elements.Ticketsearchfield.sendKeys(Ticket_Id);
		elements.Ticketsearchbtn.click();
		CommonUtils.Thread_Sleep(3);
		if(elements.Ticketid.isDisplayed()) {
			CommonUtils.captureScreenshot_pass(driver, "TicketModule(2)", "Ticket is displaying in Ticket module");
			System.out.println("Pass-Ticket is displaying in Ticket module");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "TicketModule(2)", "Ticket is not displaying in Ticket module");
			System.out.println("Fail-Ticket is not displaying in Ticket module");
		}
	}
	
	
	@Test(priority = 6)
	public void Start_Download_Manifest_File() throws Exception{
		driver.get(PartnerProcessURL);
		CommonUtils.Thread_Sleep(4);
		elements.Edit_RMPUAT.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Save_PP_btn));
		if(!elements.DownloadManifest_checkbox.isSelected()) {
			elements.DownloadManifest_checkbox.click();
			CommonUtils.captureScreenshot_pass(driver, "Download Manifest Process", "Download Manifest process activated");
			System.out.println("Download Manifest process activated");
		}else {
			CommonUtils.captureScreenshot_pass(driver, "Download Manifest Process", "Download Manifest process is already activated");
			System.out.println("Download Manifest process is already activated");
		}
	}
	
	@Test(priority = 7)
	public void ReadyForDispatch() throws Exception{
		driver.get(OMSURL);
		CommonUtils.Thread_Sleep(3);
		//Ready To Dispatch
		for(int i=0; i<=10; i++) {
			wait.until(ExpectedConditions.visibilityOf(elements.Search_txt));
			elements.Search_txt.clear();
			elements.Search_txt.sendKeys(OrderNumber);
			elements.Start_Date.clear();
			elements.Start_Date.sendKeys(CommonUtils.time);
			CommonUtils.Thread_Sleep(30);
			elements.Search_btn.click();
			CommonUtils.Thread_Sleep(3);
			String readyfordispatch = elements.Status.getText();
			System.out.println(readyfordispatch);
			try {
				if(readyfordispatch.contains(Ready_For_Dispatch)) {
					CommonUtils.Thread_Sleep(3);
					CommonUtils.scroll_down(driver);
					CommonUtils.Thread_Sleep(3);
					CommonUtils.captureScreenshot_pass(driver, "Ready for Dispatch"+i, "Order status updated to Ready for Dispatch");
					System.out.println("Pass-Order status updated to Ready for Dispatch");
					break;
				}}
			catch (Exception e) {
				CommonUtils.captureScreenshot_fail(driver, "Ready for Dispatch"+i, "Order status not updated to Ready for Dispatch");
				System.out.println("Pass-Order status not updated to Ready for Dispatch");
			}
		}
	}
	
	@Test(priority = 8)
	public void ValidateAmount() throws Exception{
		CommonUtils.Thread_Sleep(3);
		elements.Edit.click();
		
		int rowNumber = 1; // Row number (0-based index)
        int col1 = 27; // Column number (0-based index)
        int col2 = 29; // Column number (0-based index)
        int col3 = 32; // Column number (0-based index)

        quantity = null;
        item_discount_value = null;
        order_total_amount = null;

        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
            String[] row;
            int currentRow = 0;
            while ((row = reader.readNext()) != null) {
                if (currentRow == rowNumber) {
                    if (row.length > col1) {
                        try {
                        	quantity = Integer.parseInt(row[col1]);
                        } catch (NumberFormatException e) {
                            System.out.println("Value at (1, 27) is not a valid integer.");
                        }
                    } else {
                        System.out.println("Column number 27 is out of bounds for row 1.");
                    }

                    if (row.length > col2) {
                        try {
                        	item_discount_value = Integer.parseInt(row[col2]);
                        } catch (NumberFormatException e) {
                            System.out.println("Value at (1, 29) is not a valid integer.");
                        }
                    } else {
                        System.out.println("Column number 29 is out of bounds for row 1.");
                    }

                    if (row.length > col3) {
                        try {
                        	order_total_amount = Integer.parseInt(row[col3]);
                        } catch (NumberFormatException e) {
                            System.out.println("Value at (1, 32) is not a valid integer.");
                        }
                    } else {
                        System.out.println("Column number 32 is out of bounds for row 1.");
                    }

                    break; // Found the row, no need to continue
                }
                currentRow++;
            }
        } catch (IOException | CsvException e) {
            e.printStackTrace();
        }

        // Print the values
        if (quantity != null) {
            System.out.println("QTY: " + quantity);
        }
        if (item_discount_value != null) {
            System.out.println("Item discount value: " + item_discount_value);
        }
        if (order_total_amount != null) {
            System.out.println("Total Order Amount: " + order_total_amount);
        }
        
        Integer Marketplace_discount = quantity*item_discount_value;
        Marketplace_Discount = Integer.toString(Marketplace_discount);
        System.out.println(Marketplace_Discount);
		
        Integer Total_order_amount = order_total_amount - Marketplace_discount;
        Total_Order_Amount = Integer.toString(Total_order_amount);
		System.out.println(Total_Order_Amount);
		
		String TotalOrderAmount = CommonUtils.ReplacingChars(elements.Total_Order_Amt);
		System.out.println(TotalOrderAmount);
		
		String Marketplacediscount = CommonUtils.ReplacingChars(elements.Marketplace_discount);
		System.out.println(Marketplacediscount);
		
			if(Total_Order_Amount.equals(TotalOrderAmount)) {
				CommonUtils.captureScreenshot_pass(driver, "TotalOrderAmount", "Total order amount is displaying correctly in OMS");
				System.out.println("Pass-Total order amount is displaying correctly in OMS");
			}
			else {
			CommonUtils.captureScreenshot_fail(driver, "TotalOrderAmount", "Total order amount is not displaying correctly in OMS");
			System.out.println("Fail-Total order amount is not displaying correctly in OMS");
		}
		
			if(Marketplace_Discount.equals(Marketplacediscount)) {
				CommonUtils.captureScreenshot_pass(driver, "Marketplacediscount", "Marketplace discount is displaying correctly in OMS");
				System.out.println("Pass-Marketplace discount is displaying correctly in OMS");
			}
			else {
			CommonUtils.captureScreenshot_fail(driver, "Marketplacediscount", "Marketplace discount is not displaying correctly in OMS");
			System.out.println("Fail-Marketplace discount is not displaying correctly in OMS");
		}
		
	}

}
