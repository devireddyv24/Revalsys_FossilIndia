package Invoice_Validation;

public class CommonUtil {
    public static double convertAmount(String amt) {
    	amt = amt.replaceAll("[^0-9.]", "").trim();

    //	double amount = Double.parseDouble(amountText);

    	System.out.println(amt);
        amt=amt.replace("₹.", "").replace(",", "").replace(".", "").trim();
        return Double.parseDouble(amt) / 100;
    }
}
