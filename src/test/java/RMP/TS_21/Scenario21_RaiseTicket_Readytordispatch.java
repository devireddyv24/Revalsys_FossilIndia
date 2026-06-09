package TS_21;

import java.awt.AWTException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import BaseSetup.BaseSetup;
import Excels.Excels;
import Utils.CommonUtils;
import elements.BrownTape_elements;
import jxl.read.biff.BiffException;

public class Scenario21_RaiseTicket_Readytordispatch extends BaseSetup{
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
	public String ticketTitle_Readyfordispatch = "Waiting for pickup";
	public String Ticketmodule = baseUrl+"ViewTickets";
	

	/*

	After 6 hours of Scenario21_RaiseTicket_ManifestPending execution execute this script


	 */
	@BeforeClass
	public void setup() throws BiffException, InterruptedException, IOException, AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		CommonUtils.Thread_Sleep(3);
		CommonUtils.AdminLoginSite();
		CommonUtils.ModuleName="TS_21//Scenario21_RaiseTicket_Readytordispatch";
		CommonUtils.Reports("TS_21//Scenario21_RaiseTicket_Readytordispatch.html", "RMP_Regression_Scenarios");
		elements=PageFactory.initElements(driver, BrownTape_elements.class);
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	}
	
	
	@Test(priority = 1)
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
			CommonUtils.captureScreenshot_pass(driver, "Raise_Ticket_Pick_Confrmed", "Raise ticket button is displaying if order status not updated within  6 hours");
			System.out.println("Pass-Raise ticket button is displaying if order status not updated within 6 hours");
			break;
		}}
		catch (Exception e) {
			CommonUtils.captureScreenshot_fail(driver, "Raise_Ticket_Pick_Confrmed", "Raise ticket button is not displaying if order status not updated within 6 hours");
			System.out.println("Fail-Raise ticket button is not displaying if order status not updated within 6 hours");
		}
	}
		
		elements.Raise_Ticket_View_Orders.click();
		CommonUtils.Thread_Sleep(3);
		String Ticket_Title = elements.Ticket_title_textbox.getAttribute("value");
		System.out.println(Ticket_Title);
		if(Ticket_Title.contains(ticketTitle_Readyfordispatch)) {
			CommonUtils.captureScreenshot_pass(driver, "Ticket_title_ReadyforDispatch", "Ticket title is displaying correctly");
			System.out.println("Pass-Ticket title is displaying correctly");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "Ticket_title_ReadyforDispatch", "Ticket title is not displaying correctly");
			System.out.println("Fail-Ticket title is not displaying correctly");
		}
		elements.Raiseticketcomment.sendKeys(OrderNumber);
		elements.Raiseticketbtn.click();
		wait.until(ExpectedConditions.visibilityOf(elements.Update_Message));
		String Ticket_Id = elements.Update_Message.getText();
		Ticket_Id = Ticket_Id.replace(" - TICKET INSERTED SUCCESSFULLY", "");
		System.out.println(Ticket_Id);
		
		CommonUtils.CaptureScreenshot_for_IsDisplayed(driver, elements.Update_Message, Ticket_Id, "Ticket raised successfully", "Ticket not raised");
		
		driver.get(Ticketmodule);
		wait.until(ExpectedConditions.visibilityOf(elements.Ticketsearchfield));
		elements.Ticketsearchfield.sendKeys(Ticket_Id);
		elements.Ticketsearchbtn.click();
		CommonUtils.Thread_Sleep(3);
		if(elements.Ticketid.isDisplayed()) {
			CommonUtils.Thread_Sleep(3);
			CommonUtils.scroll_down(driver);
			CommonUtils.Thread_Sleep(3);
			CommonUtils.captureScreenshot_pass(driver, "TicketModule(3)", "Ticket is displaying in Ticket module");
			System.out.println("Pass-Ticket is displaying in Ticket module");
		}
		else {
			CommonUtils.captureScreenshot_fail(driver, "TicketModule(3)", "Ticket is not displaying in Ticket module");
			System.out.println("Fail-Ticket is not displaying in Ticket module");
		}
	}

}
