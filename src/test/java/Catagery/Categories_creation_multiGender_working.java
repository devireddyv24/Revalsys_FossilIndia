package Catagery;

import java.awt.AWTException;
import java.io.File;
import java.util.List;

import jxl.Sheet;
import jxl.Workbook;
import utils.CommonUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;



public class Categories_creation_multiGender_working extends BaseSetup {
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
		driver.get(baseUrl + "/AddCategory");// get url
		CommonUtils.Thread_Sleep(5);

		File fi = new File(System.getProperty("user.dir") + "//src//resources//FI Cat not created in live2.xls");
		Workbook wb = Workbook.getWorkbook(fi);
		Sheet cell = wb.getSheet(0);
		for (int i = 6; i <= 20; i++) {
			// for(int i=2;i<=13;i++){
			if (cell.getCell(5, i).getContents().equalsIgnoreCase("First Level")) {
				// driver.get(baseUrl+"/AddCategory");
				/*
				 * CommonUtils.login(driver); CommonUtils.Thread_Sleep(5);
				 * driver.findElement(By.xpath("//*[@id='ModuleManageInput']")).sendKeys(
				 * "category"); driver.findElement(By.xpath("//*[text()='Category']")).click();
				 * Thread.sleep(5000); driver.get(BaseSetup2.baseUrl);
				 */
				// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCategoryName']")));
				driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_chkIsPublish']")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCategoryName']"))
						.sendKeys(cell.getCell(0, i).getContents());
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtThirdPartyCategoryName']"))
						.sendKeys(cell.getCell(6, i).getContents());
				Select CategorySelectionType = new Select(
						driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategorySection']")));
				CategorySelectionType.selectByVisibleText("Normal Category");
				Thread.sleep(5000);
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_imgDropDown")).click();
				Thread.sleep(2000);
				// FIXED: Get the gender combination from Excel cell (assuming column 5 or 6
				// contains "women,Unisex" or "Men,Unisex")
				String genderCombination = cell.getCell(7, i).getContents(); // Adjust column index as needed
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
				driver.get(baseUrl + "/AddCategory");
			}

			else if (cell.getCell(5, i).getContents().equalsIgnoreCase("Second Level")) {
				// driver.get(baseUrl+"/AddCategory");
				Thread.sleep(5000);
				// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCategoryName']")));
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsPublish")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCategoryName']"))
						.sendKeys(cell.getCell(1, i).getContents());
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtThirdPartyCategoryName']"))
						.sendKeys(cell.getCell(6, i).getContents());

				Select CategorySelectionType = new Select(
						driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategorySection']")));
				CategorySelectionType.selectByVisibleText("Normal Category");
				Thread.sleep(5000);
// 			Select Firstlevel=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategory']")));
// 			Firstlevel.selectByVisibleText(cell.getCell(0,i).getContents()); 
				//////////////////

				WebElement dropdownfirstLevel = driver
						.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategory']"));
				Select Firstlevel = new Select(dropdownfirstLevel);

				String value = cell.getCell(0, i).getContents().replace("\n", "").replace("\r", "").trim();

				boolean found = false;

				for (WebElement option : Firstlevel.getOptions()) {
					if (option.getText().trim().equalsIgnoreCase(value)) {
						option.click();
						found = true;
						break;
					}
				}

				if (!found) {
					System.out.println("Option NOT FOUND: " + value);
				}

				Thread.sleep(5000);
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_imgDropDown")).click();
				Thread.sleep(2000);

				// FIXED: Get the gender combination from Excel cell (assuming column 5 or 6
				// contains "women,Unisex" or "Men,Unisex")
				String genderCombination = cell.getCell(7, i).getContents(); // Adjust column index as needed
				selectGenderCombination(genderCombination);

				/*
				 * try {
				 * driver.findElement(By.name("ctl00$ContentPlaceHolder1$cblStore$0")).click();
				 * //driver.findElement(By.name("ctl00$ContentPlaceHolder1$cblStore$1")).click()
				 * ; Thread.sleep(2000); } catch (Exception e) {
				 * act.moveToElement(driver.findElement(By.name(
				 * "ctl00$ContentPlaceHolder1$cblStore$0"))).click(); Thread.sleep(2000);
				 * act.moveToElement(driver.findElement(By.name(
				 * "ctl00$ContentPlaceHolder1$cblStore$1"))).click(); Thread.sleep(2000); }
				 */
				driver.findElement(By.xpath("(//*[text()='Close'])[1]")).click();
				Thread.sleep(2000);
				Thread.sleep(2000);
				Select ClothingType = new Select(
						driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategoryType']")));
				ClothingType.selectByVisibleText("None");
				CommonUtils.scroll_down(driver);
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")).click();
				Thread.sleep(5000);
				// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")));
				driver.get(baseUrl + "/AddCategory");
			}

			else if (cell.getCell(5, i).getContents().equalsIgnoreCase("Third Level")) {
				// driver.get(baseUrl+"/AddCategory");

				Thread.sleep(2000);
				// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCategoryName']")));
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsPublish")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCategoryName']"))
						.sendKeys(cell.getCell(2, i).getContents());
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtThirdPartyCategoryName']"))
						.sendKeys(cell.getCell(6, i).getContents());

				Select CategorySelectionType = new Select(
						driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategorySection']")));
				CategorySelectionType.selectByVisibleText("Normal Category");

				Thread.sleep(2000);
				// Select Firstlevel=new
				// Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategory']")));
// 			Firstlevel.selectByVisibleText(cell.getCell(0,i).getContents()); 
				//////////////////

				WebElement dropdownfirstLevel = driver
						.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategory']"));
				Select Firstlevel = new Select(dropdownfirstLevel);

				String value = cell.getCell(0, i).getContents().replace("\n", "").replace("\r", "").trim();

				boolean found = false;

				for (WebElement option : Firstlevel.getOptions()) {
					if (option.getText().trim().equalsIgnoreCase(value)) {
						option.click();
						found = true;
						break;
					}
				}

				if (!found) {
					System.out.println("Option NOT FOUND: " + value);
				}

				Thread.sleep(3000);
				// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlStore']")));
				// Select Secondlevel=new
				// Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlParentCategory']")));
				// String x="-- "+cell.getCell(1,i).getContents();
				// Secondlevel.selectByVisibleText(x);

				// second level
				WebElement dropdownsecondLevel = driver
						.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlParentCategory']"));
				Select secondlevel = new Select(dropdownsecondLevel);

				String value2 = cell.getCell(1, i).getContents().replace("\n", "").replace("\r", "").trim();

				boolean found2 = false;

				for (WebElement option : secondlevel.getOptions()) {
					if (option.getText().trim().equalsIgnoreCase("-- "+value2)) {
						option.click();
						found2 = true;
						break;
					}
				}

				if (!found2) {
					System.out.println("Option NOT FOUND: " + value2);
				}

				Thread.sleep(3000);
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_imgDropDown")).click(); // gender
				Thread.sleep(3000);

				// FIXED: Get the gender combination from Excel cell (assuming column 5 or 6
				// contains "women,Unisex" or "Men,Unisex")
				String genderCombination = cell.getCell(7, i).getContents(); // Adjust column index as needed
				selectGenderCombination(genderCombination);

				/*
				 * try {
				 * driver.findElement(By.name("ctl00$ContentPlaceHolder1$cblStore$0")).click();
				 * //driver.findElement(By.name("ctl00$ContentPlaceHolder1$cblStore$1")).click()
				 * ; Thread.sleep(5000); } catch (Exception e) {
				 * act.moveToElement(driver.findElement(By.name(
				 * "ctl00$ContentPlaceHolder1$cblStore$0"))).click(); Thread.sleep(5000);
				 * //act.moveToElement(driver.findElement(By.name(
				 * "ctl00$ContentPlaceHolder1$cblStore$1"))).click(); //Thread.sleep(2000); }
				 */
				Thread.sleep(3000);
				driver.findElement(By.xpath("(//*[text()='Close'])[1]")).click();
				Thread.sleep(2000);
				Select ClothingType = new Select(
						driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCategoryType']")));
				ClothingType.selectByVisibleText("None");
				// added by devi
				CommonUtils.scroll_down(driver);
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")).click();

				/*
				 * // This is for selection sizes
				 * driver.findElement(By.xpath("(//*[text()='Select Size(s)'])[1]")).click();
				 * Thread.sleep(5000); driver.findElement(By.xpath(
				 * "(//*[@name='ctl00$ContentPlaceHolder1$rptSizes$ctl01$dtlSizes$ctl00$chkSize'])[1]"
				 * )).click(); driver.findElement(By.xpath(
				 * "(//*[@id='ctl00_ContentPlaceHolder1_rptSizes_ctl01_dtlSizes_ctl00_txtMincm'])[1]"
				 * )).sendKeys("1"); Thread.sleep(2000); driver.findElement(By.xpath(
				 * "(//*[@id='ctl00_ContentPlaceHolder1_rptSizes_ctl01_dtlSizes_ctl00_txtMaxCM'])[1]"
				 * )).sendKeys("100"); Thread.sleep(2000); driver.findElement(By.xpath(
				 * "(//*[@id='ctl00_ContentPlaceHolder1_rptSizes_ctl01_dtlSizes_ctl00_txtMinInch'])[1]"
				 * )).sendKeys("100"); Thread.sleep(2000); driver.findElement(By.xpath(
				 * "(//*[@id='ctl00_ContentPlaceHolder1_rptSizes_ctl01_dtlSizes_ctl00_txtMinInch'])[1]"
				 * )).clear(); driver.findElement(By.xpath(
				 * "(//*[@id='ctl00_ContentPlaceHolder1_rptSizes_ctl01_dtlSizes_ctl00_txtMinInch'])[1]"
				 * )).sendKeys("1"); Thread.sleep(2000); driver.findElement(By.xpath(
				 * "(//*[@id='ctl00_ContentPlaceHolder1_rptSizes_ctl01_dtlSizes_ctl00_txtMaxInch'])[1]"
				 * )).clear(); driver.findElement(By.xpath(
				 * "(//*[@id='ctl00_ContentPlaceHolder1_rptSizes_ctl01_dtlSizes_ctl00_txtMaxInch'])[1]"
				 * )).sendKeys("100"); Thread.sleep(2000); driver.findElement(By.xpath(
				 * "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")).click();
				 */

				Thread.sleep(3000);
				// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lblSuccess']")));
				driver.get(baseUrl + "/AddCategory");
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
			
			if(!trimmedGender.equalsIgnoreCase("All")) {
			
				String checkboxXpath = "//*[contains(@id,'ctl00_ContentPlaceHolder1_cblStore_')]//following-sibling::label[contains(text(),'"
					+ trimmedGender + "')]/preceding-sibling::input";
			System.out.println(checkboxXpath);
			try {
				WebElement checkbox = driver.findElement(By.xpath(checkboxXpath));
				Thread.sleep(3000);
				if (!checkbox.isSelected()) {
					checkbox.click();
				}
			} catch (Exception e) {
				 System.out.println("Checkbox not found for: " + trimmedGender);
				/*
				 * WebElement selectAllCheckbox = driver.findElement(By.xpath(
				 * "//*[contains(@id,'ctl00_ContentPlaceHolder1_chkSelectGender')]//following-sibling::label[contains(text(),'Select All')]/preceding-sibling::input"
				 * )); Thread.sleep(2000);
				 * 
				 * selectAllCheckbox.click();
				 */
			}
			}
			else {
				WebElement selectAllCheckbox = driver.findElement(By.xpath(
						"//*[contains(@id,'ctl00_ContentPlaceHolder1_chkSelectGender')]//following-sibling::label[contains(text(),'Select All')]/preceding-sibling::input"));
				Thread.sleep(2000);

				selectAllCheckbox.click();
			}
		}
	}
}
