package Catagery;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.sql.Driver;
import java.util.List;

import jxl.Sheet;
import jxl.Workbook;
import utils.CommonUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;



public class Categories_Search_AddGender extends BaseSetup {
	private WebDriverWait wait;

	@Test
	public void Category() throws AWTException, Exception {
		driver = getDriver();
		driver.manage().window().maximize();
		CommonUtils.WSI_AdminLogin(driver);

		// Select site name Fossil india
		CommonUtils.Thread_Sleep(3);
		// driver.findElement(By.xpath("//*[@name='ctl00$ddlSiteChange']")).click();
		// driver.findElement(By.xpath("(//*[@id='ctl00_ddlSiteChange'])/option[6]")).click();

		Actions act = new Actions(driver);
		driver.get(baseUrl + "/ViewCategory");// get url
		CommonUtils.Thread_Sleep(5);

		File fi = new File(System.getProperty("user.dir") + "//src//resources//FI Live Categ Master-Gender.xls");
		Workbook wb = Workbook.getWorkbook(fi);
		Sheet cell = wb.getSheet(0);
		for (int i = 1; i <= 61; i++) {
			// 2. Enter search term
			// WebElement searchBox =
			// wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")));
			WebElement searchBox = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']"));
			searchBox.clear();
			searchBox.sendKeys(cell.getCell(6, i).getContents());
			System.out.println("Entering Thirdpartynumber");

			// 3. Click search button
			WebElement searchButton = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']"));
			searchButton.click();

			// 4. Wait for results to load
			// wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@class='gridveiw-block']")));
			try {
				// 5. Select the first result
				// WebElement firstResult =
				// wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvCategory_ctl02_lnkbtnTitle']")));
				WebElement firstResult = driver
						.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvCategory_ctl02_lnkbtnTitle']"));

				if (firstResult != null) {
					// 6. Click on the first result
					firstResult.click();
					System.out.println("Successfully clicked on the first result");

					// 7. Navigate to modify page (example)
					WebElement publishCheckbox = driver
							.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_chkIsPublish']"));
					//wait.until(ExpectedConditions.visibilityOf(publishCheckbox));
					if (publishCheckbox.isDisplayed()) {
						System.out.println("Navigated to modify page");
					}
					
					Thread.sleep(3000);

					driver.findElement(By.id("ctl00_ContentPlaceHolder1_imgDropDown")).click();
					Thread.sleep(2000);
					// FIXED: Get the gender combination from Excel cell (assuming column 5 or 6
					// contains "women,Unisex" or "Men,Unisex")
					String genderCombination = cell.getCell(7, i).getContents(); // Adjust column index as
																					// needed
					selectGenderCombination(genderCombination);

					/*
					 * try {
					 * driver.findElement(By.name("ctl00$ContentPlaceHolder1$cblStore$0")).click();
					 * Thread.sleep(2000); } catch (Exception e) {
					 * act.moveToElement(driver.findElement(By.name(
					 * "ctl00$ContentPlaceHolder1$cblStore$0"))).click(); Thread.sleep(2000); }
					 */

					driver.findElement(By.xpath("(//*[text()='Close'])[1]")).click();
					Thread.sleep(2000);
					Select ClothingType = new Select(
							driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategoryType']")));
					ClothingType.selectByVisibleText("None");
					driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")).click();
					Thread.sleep(5000);
					// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")));
					driver.get(baseUrl + "/ViewCategory");
				}

			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}

	public void selectGenderCombination(String combination) throws InterruptedException {
		// Split the combination (e.g., "women,Unisex" or "Men,Unisex")
		String[] genders = combination.split(",");

		// Locate all gender checkboxes
		List<WebElement> checkboxes = driver
				.findElements(By.xpath("//*[contains(@id,'ctl00_ContentPlaceHolder1_cblStore_')]"));

		// First, uncheck all if needed

		for (WebElement checkbox : checkboxes) {
			if (checkbox.isSelected()) {
				checkbox.click();
			}
		}

		// Select the required genders
		for (String gender : genders) {
			String trimmedGender = gender.trim();

			String checkboxXpath = "//*[contains(@id,'ctl00_ContentPlaceHolder1_cblStore_')]//following-sibling::label[contains(text(),'"
					+ trimmedGender + "')]/preceding-sibling::input";
			System.out.println(checkboxXpath);
			WebElement checkbox = driver.findElement(By.xpath(checkboxXpath));
			Thread.sleep(3000);
			 if (!checkbox.isSelected()) {
			checkbox.click();
			 }
		}
	}
}
