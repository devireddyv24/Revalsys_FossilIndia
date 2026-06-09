package FossilIndia_Ordeflow;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PartnerOrderDetailsPage {

    private WebDriver driver;

    // --- Locators for the highlighted elements ---
    private By courierServiceDropdown = By.xpath("//label[contains(text(), 'Courier Service')]/following-sibling::select");
    private By courierPartnerNameInput = By.xpath("//label[contains(text(), 'Courier / partner name')]/following-sibling::input");
    private By courierPartnerPhoneInput = By.xpath("//label[contains(text(), 'Courier / partner phone number')]/following-sibling::input");
    private By bookingIdInput = By.xpath("//label[contains(text(), 'Booking Id')]/following-sibling::input");
    private By shippingChargesInput = By.xpath("//label[contains(text(), 'Shipping Charges')]/following-sibling::input");
    private By proofOfPaymentUpload = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_fuCourierServiceBooking']");
    private By markAsShippedButton = By.xpath("//a[@id='ctl00_ContentPlaceHolder1_btnMarkAsShipped']");

    // Constructor
    public PartnerOrderDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Individual Methods for Each Highlighted Field ---

    /**
     * Selects an option from the Courier Service dropdown.
     */
    public void selectCourierService(String serviceName) {
        WebElement element = driver.findElement(courierServiceDropdown);
        Select select = new Select(element);
        select.selectByVisibleText(serviceName);
    }

    /**
     * Enters the Courier / Partner Name.
     */
    public void enterCourierPartnerName(String name) {
        WebElement element = driver.findElement(courierPartnerNameInput);
        element.clear();
        element.sendKeys(name);
    }

    /**
     * Enters the Courier / Partner Phone Number.
     */
    public void enterCourierPartnerPhoneNumber(String phoneNumber) {
        WebElement element = driver.findElement(courierPartnerPhoneInput);
        element.clear();
        element.sendKeys(phoneNumber);
    }

    /**
     * Enters the Booking ID.
     */
    public void enterBookingId(String bookingId) {
        WebElement element = driver.findElement(bookingIdInput);
        element.clear();
        element.sendKeys(bookingId);
    }

    /**
     * Enters the Shipping Charges amount.
     */
    public void enterShippingCharges(String amount) {
        WebElement element = driver.findElement(shippingChargesInput);
        element.clear();
        element.sendKeys(amount);
    }

    /**
     * Uploads the Delivery Booking / Proof of Payment file.
     * Note: Provide the absolute local system path of the image file (jpeg, jpg, png).
     */
    public void uploadProofOfPayment(String absoluteFilePath) {
        WebElement element = driver.findElement(proofOfPaymentUpload);
        element.sendKeys(absoluteFilePath);
    }

    /**
     * Clicks on the 'MARK AS SHIPPED' button.
     */
    public void clickMarkAsShipped() {
        driver.findElement(markAsShippedButton).click();
    }
}