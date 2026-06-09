package Invoice_Validation;
public class ProductDetails {
    public String productCode;
    public int quantity;
    public double amount;

    public ProductDetails(String code, int qty, double amt) {
        this.productCode = code;
        this.quantity = qty;
        this.amount = amt;
    }
}