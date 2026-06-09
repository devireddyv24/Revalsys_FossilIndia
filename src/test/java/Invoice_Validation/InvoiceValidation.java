package Invoice_Validation;

import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.testng.annotations.Test;

import com.klm.base.BaseSetup;

public class InvoiceValidation extends BaseSetup {
	
	@Test
	public void PrintPDFData() throws IOException {
		File file = new File("C:\\Users\\vamshidhar\\Downloads\\invoicedetails-fi3565835544_11_may_2026_10_52_27_am.pdf");
		PDDocument document = PDDocument.load(file);
		PDFTextStripper pdfStripper = new PDFTextStripper();

		String pdfText = pdfStripper.getText(document);
		document.close();

		System.out.println(pdfText);
	}

}
