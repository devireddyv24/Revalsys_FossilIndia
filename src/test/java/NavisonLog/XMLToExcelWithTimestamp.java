package NavisonLog;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XMLToExcelWithTimestamp {
    public static String excelOutputPath;
    public static Workbook workbook;
    public static Sheet sheet;

    public static void filepath() {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
       // excelOutputPath = "C:\\Users\\vamshidhar\\Downloads\\Fossil_Report_" + timestamp + ".xlsx";
        excelOutputPath=   System.getProperty("user.home")
                + "\\Downloads\\Fossil_Report_"
                + timestamp
                + ".xlsx";

        System.out.println("Dynamic File Path: " + excelOutputPath);
        
        // --- PRINT THE PATH HERE ---
        System.out.println("New Excel file will be generated at: " + excelOutputPath);
        
        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet("Order Data");
        
      //  String[] headers = {"Item No", "Net Sales", "Order no"};
        
        String[] headers = {"ItemNo", "NetSalesActual", "OrderNo"};
        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);

        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
    }

    public static void insertdata(String xmlfilepath) {
        try {
            String fullContent = new String(Files.readAllBytes(Paths.get(xmlfilepath)));
            int xmlStartIndex = fullContent.indexOf("<?xml");
            int xmlEndIndex = fullContent.lastIndexOf("</ns0:ProcessOrder>");

            if (xmlStartIndex == -1 || xmlEndIndex == -1) {
                System.out.println("Error: Valid XML boundaries not found in " + xmlfilepath);
                return;
            }

            String cleanXml = fullContent.substring(xmlStartIndex, xmlEndIndex + "</ns0:ProcessOrder>".length());

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            dbFactory.setNamespaceAware(true);
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(new ByteArrayInputStream(cleanXml.getBytes("UTF-8")));
            doc.getDocumentElement().normalize();

            String orderId = doc.getElementsByTagName("OrderID").item(0).getTextContent();

            NodeList nList = doc.getElementsByTagName("OrderItem");
            
            for (int i = 0; i < nList.getLength(); i++) {
                Node nNode = nList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    String sku = eElement.getElementsByTagName("SKU").item(0).getTextContent();
                    String price = eElement.getElementsByTagName("UnitPrice").item(0).getTextContent();

                    Row row = sheet.createRow(sheet.getLastRowNum() + 1);
                    row.createCell(0).setCellValue(sku);
                    row.createCell(1).setCellValue(Double.parseDouble(price));
                  //  row.createCell(1).setCellValue("3");
                    row.createCell(2).setCellValue(orderId);
                }
            }

            try (FileOutputStream fileOut = new FileOutputStream(excelOutputPath)) {
                workbook.write(fileOut);
            }
            
            // --- OPTIONAL: PRINT CONFIRMATION PER ORDER ---
            System.out.println("Order " + orderId + " successfully appended to: " + excelOutputPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void insertdata1(String xmlfilepath) {
        try {
            String fullContent = new String(Files.readAllBytes(Paths.get(xmlfilepath)));
            int xmlStartIndex = fullContent.indexOf("<?xml");
            int xmlEndIndex = fullContent.lastIndexOf("</ns0:ProcessOrder>");

            if (xmlStartIndex == -1 || xmlEndIndex == -1) {
                System.out.println("Error: Valid XML boundaries not found in " + xmlfilepath);
                return;
            }

            String cleanXml = fullContent.substring(xmlStartIndex, xmlEndIndex + "</ns0:ProcessOrder>".length());

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            dbFactory.setNamespaceAware(true);
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(new ByteArrayInputStream(cleanXml.getBytes("UTF-8")));
            doc.getDocumentElement().normalize();

            String orderId = doc.getElementsByTagName("OrderID").item(0).getTextContent();

            NodeList nList = doc.getElementsByTagName("OrderItem");
            
            for (int i = 0; i < nList.getLength(); i++) {
                Node nNode = nList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    String sku = eElement.getElementsByTagName("SKU").item(0).getTextContent();
                    String price = eElement.getElementsByTagName("UnitPrice").item(0).getTextContent()+OrderProcess.price;

                    Row row = sheet.createRow(sheet.getLastRowNum() + 1);
                    row.createCell(0).setCellValue(sku);
                   // row.createCell(1).setCellValue(Double.parseDouble(price));
                    row.createCell(1).setCellValue("3");
                    row.createCell(2).setCellValue(orderId);
                }
            }

            try (FileOutputStream fileOut = new FileOutputStream(excelOutputPath)) {
                workbook.write(fileOut);
            }
            
            // --- OPTIONAL: PRINT CONFIRMATION PER ORDER ---
            System.out.println("Order " + orderId + " successfully appended to: " + excelOutputPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void closeWorkbook() throws Exception {
        if (workbook != null) {
            workbook.close();
            System.out.println("Workbook closed. Final file saved at: " + excelOutputPath);
        }
    }
}