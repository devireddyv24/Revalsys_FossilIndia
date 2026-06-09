package NavisonLog;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.ByteArrayInputStream;

public class XMLDataExtractor {

    public static void readxml() {
        try {
            String filePath = "C:\\Users\\vamshidhar\\Downloads\\order_fi2144072369_12_may_2026_05_38_pm (1).txt";
            String fullContent = new String(Files.readAllBytes(Paths.get(filePath)));

            // 1. Find the START of the XML
            int xmlStartIndex = fullContent.indexOf("<?xml");
            
            // 2. Find the END of the XML (The root closing tag)
            // Note: Use your specific root tag from the Fossil XML
            int xmlEndIndex = fullContent.lastIndexOf("</ns0:ProcessOrder>");

            if (xmlStartIndex == -1 || xmlEndIndex == -1) {
                System.out.println("Error: Valid XML boundaries not found.");
                return;
            }

            // 3. Extract the CLEAN XML (Start to end of the tag)
            // We add the length of the closing tag to include it in the substring
            String cleanXml = fullContent.substring(xmlStartIndex, xmlEndIndex + "</ns0:ProcessOrder>".length());

            // 4. Standard Parsing
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            dbFactory.setNamespaceAware(true);
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            
            Document doc = dBuilder.parse(new ByteArrayInputStream(cleanXml.getBytes("UTF-8")));
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("OrderItem");

            System.out.println("Extracted Product Details for Order: FI2144072369");
            for (int i = 0; i < nList.getLength(); i++) {
                Node nNode = nList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    String sku = eElement.getElementsByTagName("SKU").item(0).getTextContent();
                    String price = eElement.getElementsByTagName("OrderItemPrice").item(0).getTextContent();
                    System.out.println("SKU: " + sku + " | Price: " + price);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}