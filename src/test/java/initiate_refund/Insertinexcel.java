package initiate_refund;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import Excels.Excels;

public class Insertinexcel {

	public static void writeToExcel(String filePath, int sheetIndex, int rowNum, int colNum, String value) {
	    try (FileInputStream fis = new FileInputStream(filePath);
	         Workbook workbook = new HSSFWorkbook(fis)) {  // HSSFWorkbook for .xls
	         
	        Sheet sheet = workbook.getSheetAt(sheetIndex);

	        Row row = sheet.getRow(rowNum);
	        if (row == null) row = sheet.createRow(rowNum);

	        Cell cell = row.getCell(colNum);
	        if (cell == null) cell = row.createCell(colNum);

	        cell.setCellValue(value);

	        // Write back to file
	        try (FileOutputStream fos = new FileOutputStream(filePath)) {
	            workbook.write(fos);
	        }

	        System.out.println("Value written successfully!");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

    public static void main(String[] args) {
        writeToExcel(Excels.filepath1 + "Fossil- Regression Scenarios.xls", 0, 106, 2, "ORD12345");
    }
}