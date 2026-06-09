package Preload;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;

import com.klm.base.BaseSetup;

import utils.CommonUtils;

import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

public class PreloadValidation extends BaseSetup {
	
	public static void prload(WebDriver driver,String page) throws IOException {
		
		try {
		
		 // Wait for page to load
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Get browser console logs
        LogEntries logEntries = driver.manage().logs().get(LogType.BROWSER);

        List<String> preloadMessages = new ArrayList<>();

        // Filter preload messages
        for (LogEntry entry : logEntries) {

            String message = entry.getMessage().toLowerCase();

            if (message.contains("preload")) {
                preloadMessages.add(entry.getMessage());
            }
        }

        // Validation
        if (!preloadMessages.isEmpty()) {

            System.out.println("========== PRELOAD WARNINGS FOUND ==========\n");

            for (int i = 0; i < preloadMessages.size(); i++) {

                System.out.println("Preload Message " + (i + 1) + ":");
                System.out.println(preloadMessages.get(i));
                System.out.println("--------------------------------------------------");
            }

        } else {
        	
        	CommonUtils.captureScreenshot_pass(driver, " in " +page+" Preload Is not showing In Console"," in " +page+" Preload Is not showing In Console");

            System.out.println("No preload issue found in console.");
        }

    } catch (Exception e) {
         
        System.out.println("Test Failed: " + e.getMessage());
        CommonUtils.captureScreenshot_fail(driver, " in " +page+" Preload Is showing In Console"," in " +page+" Preload Is showing In Console");
    }


    }
		


	
	

    public static void main(String[] args) throws IOException {

        // Set ChromeDriver path if required
        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        ChromeOptions options = new ChromeOptions();

        WebDriver driver = new ChromeDriver(options);

        try {

            // Open URL
            driver.get("https://fi.revalsys.com/wallets/mens-wallets/");

            // Wait for page to load
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            // Get browser console logs
            LogEntries logEntries = driver.manage().logs().get(LogType.BROWSER);

            List<String> preloadMessages = new ArrayList<>();

            // Filter preload messages
            for (LogEntry entry : logEntries) {

                String message = entry.getMessage().toLowerCase();

                if (message.contains("preload")) {
                    preloadMessages.add(entry.getMessage());
                }
            }

            // Validation
            if (!preloadMessages.isEmpty()) {

                System.out.println("========== PRELOAD WARNINGS FOUND ==========\n");

                for (int i = 0; i < preloadMessages.size(); i++) {

                    System.out.println("Preload Message " + (i + 1) + ":");
                    System.out.println(preloadMessages.get(i));
                    System.out.println("--------------------------------------------------");
                }

            } else {
            	
            	CommonUtils.captureScreenshot_pass(driver, "No Preload Is showing In Console", "No Preload Is showing In Console");

                System.out.println("No preload issue found in console.");
            }

        } catch (Exception e) {
             
            System.out.println("Test Failed: " + e.getMessage());
            CommonUtils.captureScreenshot_fail(driver, "Preload Is showing In Console", "Preload Is showing In Console");


        } finally {

            // Close browser
            driver.quit();
        }
    }
}