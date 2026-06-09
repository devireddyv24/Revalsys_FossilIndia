package FossilIndia_Ordeflow;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.klm.base.BaseSetup;

import utils.CommonUtils;

import java.time.Duration;

public class StorePageObjects {
 WebDriver driver;
 WebDriverWait wait;

 // --- Locators ---
 
 // From First Image: The main landing page
 By searchInput = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearch']");// Replace with actual element name/id if different
 By searchButton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearch']"); // Locates the dark blue SEARCH button
 By editFirstResult = By.xpath("(//a[@title='Edit'])[1]"); // Locates the blue edit icon (paper with pen)
 
 // From Second Image: The Add/Edit Store page
 //By headingTitle = By.tagName("h2"); // For verification, like "ADD / EDIT STORE - FORUM SUJANA HYD"
 By saveAndCloseButton = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']"); // The yellow-ish button
 
 // Locators for specific fields to edit (Using IDs is best, using names/xpath for example)
 By radiusInput = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreServiceableRadius']"); // Example: Store Serviceable Radius in Kms
 By orderCapacityInput = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreQCommOrderCapacity']"); // Example: Store QComm Order Capacity
 By closeTimeInput = By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtStoreCloseTime']"); // Example: Store Close Time

 // --- Constructor ---
 public StorePageObjects(WebDriver driver) {
 this.driver = driver;
 // Explicit wait to handle web app latency
 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 }

 // --- Seprate Methods for each Action (as requested) ---

 // 1. Method to login, navigate to the page and perform search
 public void searchAndEditStore(String storeName) throws InterruptedException {
 driver.get(BaseSetup.baseUrl+"/ViewStore"); // Replace with actual login/navigation logic
 driver.manage().window().maximize();

 System.out.println("Searching for store: " + storeName);
 WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
 searchField.sendKeys(storeName);
 driver.findElement(searchButton).click();

 System.out.println("Clicking on Edit for the first result...");
 Thread.sleep(3000);
 WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(editFirstResult));
 editButton.click();
 }

 // 2. Separate method to Edit Store Serviceable Radius
 public void updateRadius(String newRadius) {
 System.out.println("Updating Radius to: " + newRadius);
 WebElement radiusField = wait.until(ExpectedConditions.visibilityOfElementLocated(radiusInput));
 CommonUtils.scroll_down(driver);
 radiusField.clear(); // Clear existing value
 radiusField.sendKeys(newRadius);
 }

 // 3. Separate method to Edit Store QComm Order Capacity
 public void updateOrderCapacity(String newCapacity) {
 System.out.println("Updating Order Capacity to: " + newCapacity);
 WebElement orderField = wait.until(ExpectedConditions.visibilityOfElementLocated(orderCapacityInput));
 orderField.clear();
 orderField.sendKeys(newCapacity);
 }

 // 4. Separate method to Edit Store Close Time
 public void updateCloseTime(String newTime) {
 System.out.println("Updating Close Time to: " + newTime);
 WebElement closeField = wait.until(ExpectedConditions.visibilityOfElementLocated(closeTimeInput));
 closeField.clear();
 closeField.sendKeys(newTime);
 }

 // 5. Separate method to Save and Close
 public void saveChanges() {
 System.out.println("Saving changes and closing...");
 driver.findElement(saveAndCloseButton).click();
 // Optional: Add verification that save was successful (e.g., waiting for success toast)
 wait.until(ExpectedConditions.urlContains("/ViewStore")); // Example: verifying return to main page
 System.out.println("Changes saved successfully.");
 }
}