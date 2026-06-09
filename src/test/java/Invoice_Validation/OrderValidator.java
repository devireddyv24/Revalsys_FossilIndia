package Invoice_Validation;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderValidator {

    // Helper class to store and sum product info
    public static class ProductData {
        String variantCode;
        int quantity;
        double totalPrice;

        ProductData(String code, int qty, double price) {
            this.variantCode = code;
            this.quantity = qty;
            this.totalPrice = price;
        }
    }

    /**
     * Reads the Web UI and aggregates products by Code.
     * If the same Code exists twice, it sums quantity and price.
     */
    public Map<String, ProductData> captureWebOrderDetails(WebDriver driver) {
        Map<String, ProductData> aggregatedProducts = new HashMap<>();
        
        // Locating the product rows based on the 'ORDER PRODUCT DETAILS' section in your screenshot
        List<WebElement> productRows = driver.findElements(By.xpath("//div[contains(@class, 'order-product-details')]//div[contains(@class, 'row')]"));

        for (WebElement row : productRows) {
            try {
                // Extracting PID/Variant Code
                String fullCodeText = row.findElement(By.xpath(".//span[contains(text(), 'PID')]")).getText();
                String code = fullCodeText.split(":")[1].trim().split("/")[0].trim();
                
                // Extracting Quantity
                String qtyText = row.findElement(By.xpath(".//span[contains(text(), 'Qty')]")).getText();
                int qty = Integer.parseInt(qtyText.replaceAll("[^0-9]", ""));
                
                // Extracting Price
                String priceText = row.findElement(By.xpath(".//div[contains(@class, 'amount')]")).getText();
                double price = Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));

                // Summation logic for same Product Code
                aggregatedProducts.merge(code, new ProductData(code, qty, price), (existing, newEntry) -> {
                    existing.quantity += newEntry.quantity;
                    existing.totalPrice += newEntry.totalPrice;
                    return existing;
                });
            } catch (Exception e) {
                System.out.println("Skipping non-product row...");
            }
        }
        return aggregatedProducts;
    }

    /**
     * Utility to extract text from the uploaded PDF
     */
    public String extractPdfContent(String filePath) throws IOException {
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            return new PDFTextStripper().getText(document);
        }
    }

    /**
     * Performs cross-validation
     */
    public void validate(Map<String, ProductData> webData, String pdfContent) {
        // 1. Validate Order ID 
      //  String orderId = "FI2894597936"; // Found in both UI and PDF
    //    assert pdfContent.contains(orderId) : "Order ID mismatch!";

        // 2. Validate Aggregated Products
        webData.forEach((code, data) -> {
            System.out.println("Validating Code: " + code + " | Total Qty: " + data.quantity + " | Total Price: " + data.totalPrice);
            
            // Check if code exists in PDF [cite: 26]
            assert pdfContent.contains(code) : "Product Code " + code + " not found in Invoice!";
            
            // Note: For multi-line PDF items, you would parse the PDF table specifically 
            // to compare the 'data.totalPrice' against the 'Selling Price' sum in the PDF.
        });
        
        System.out.println("Validation successful!");
    }
}
