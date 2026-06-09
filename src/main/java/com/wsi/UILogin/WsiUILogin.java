package com.wsi.UILogin;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.klm.base.BaseSetup;

import jxl.read.biff.BiffException;
import utils.CommonUtils;

public class WsiUILogin extends BaseSetup {
public static	WebDriverWait wait;

	
	public static void login(WebDriver driver) throws BiffException, IOException, AWTException, Exception {
		driver.manage().window().maximize();
		
		try {
			try {
				
				try {
					Thread.sleep(3000);
					driver.findElement(By.xpath("//*[@id=\"shipToContinentsOffcanvas\"]/div[1]/button")).click();
				}catch (Exception e) {
					// TODO: handle exception
				}
				Thread.sleep(3000);
				driver.findElement(By.xpath("//*[contains(text(),'Ok')]")).click();
				Thread.sleep(3000);
			WebElement alt=driver.findElement(By.xpath("//button[text()='Decline Offer']"));
			Thread.sleep(3000);
			CommonUtils.Click(alt);
			}
			catch (Exception e) {
				// TODO: handle exception
				System.out.println(" Offer Popup is Not Getting");
			}
			WebElement signin=driver.findElement(By.xpath("//*[contains(text(),'Sign in')]"));
			CommonUtils.Click(signin);
			
			
			
		WebElement emailormobile=driver.findElement(By.xpath("//input[@id='phoneInput']"));
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(emailormobile)).sendKeys("8179869832");
		//emailormobile.click();
		//emailormobile.sendKeys("vamshidhar.d@revalsys.in");
		Thread.sleep(3000);
	//	driver.findElement(By.xpath("//*[text()='Ok']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[contains(text(),'CONTINUE')]")).click();
		
		//String otp=Email(driver);
	//	String otp=Adminloginsite();
		
		OTPValidation(driver);
		try {
		driver.findElement(By.xpath("//*[text()=' Ok ']")).click();
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Alrady loged in");
			driver.get(baseUrll1);
		}
		
	}
	
	public static String Adminloginsite(WebDriver driver) throws BiffException, InterruptedException, IOException, AWTException, Exception {
		((JavascriptExecutor) driver).executeScript("window.open('');");
		Set<String> allwindows=driver.getWindowHandles();
		String mainwindow=driver.getWindowHandle();
		ArrayList<String> allwindows1=new ArrayList<String>(allwindows);
		driver.switchTo().window(allwindows1.get(allwindows1.size()-1));
		
		driver.get(baseUrl);
		CommonUtils.WSI_AdminLogin(driver);
		driver.get(baseUrl+"/ViewSMSLog");
		//driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_txtStartDate\"]")).clear();
		//date
		//driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_txtStartDate\"]")).sendKeys("7 Nov 2024");
		
		//driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_txtSearch\"]")).sendKeys("7093778248"); // enter email or mobile number
		driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_btnSearch\"]")).click();
		
		Thread.sleep(3000);
	    String s=	driver.findElement(By.xpath("//*[text()='Message:']/..")).getAttribute("title");
		System.out.println(s);
		String otp= get_otp(s);
		System.out.println(otp);
	//	driver.close();
		driver.switchTo().window(mainwindow);
		return otp;
		
	}
	
	public static void OTPValidation(WebDriver driver) throws InterruptedException {
		CommonUtils.Thread_Sleep(5);
		
		CommonUtils.Thread_Sleep(5);
		// To open a input box
		JFrame f = new JFrame();
		f.setAlwaysOnTop(true);
		//String captcha="1234";
		String captcha = JOptionPane.showInputDialog(f, "Enter Captcha");//enter otp from email log or user email sources
		//ENTER COD CAPTACHA
		CommonUtils.Thread_Sleep(4);
		driver.findElement(By.xpath("//input[@*='1']")).sendKeys(captcha);
		CommonUtils.implicit_Wait(3);
		Thread.sleep(3000);
		//driver.findElement(By.xpath("//*[@id=\"main-content\"]/app-otp-login/div/div[2]/div/button")).click();
		driver.findElement(By.xpath("//*[text()=' CONTINUE ']")).click();
		
	}
	 public static String get_otp(String msg) {
	        // Sample HTML content
	     //   String htmlContent = "<div>Dear <span style=\"background: #ffffff;\">Customer, </span>Please use the code mentioned below to complete verification process. 6514 <span style=\"text-indent: 36pt;\">This OTP will be valid for the current session only. </span></div><div>Thanks,</div><div>Team Fossil</div>";
		 String htmlContent=msg;
	        // Regular expression to match a 4-digit number
	        String regex = "\\b\\d{4}\\b";

	        // Compile the pattern
	        Pattern pattern = Pattern.compile(regex);
	        String otp = null;
	        // Match the pattern against the HTML content
	        Matcher matcher = pattern.matcher(htmlContent);

	        // Extract and print the first 4-digit number found
	        if (matcher.find()) {
	             otp = matcher.group();
	            System.out.println("Extracted OTP: " + otp);
	        } else {
	            System.out.println("No OTP found.");
	        }
	      
	        return otp;
	    }
	
	 
	 //featch otp text from email
	 
	public static String Email(WebDriver driver) throws BiffException, InterruptedException, IOException, AWTException, Exception {
		((JavascriptExecutor) driver).executeScript("window.open('');");
		Set<String> allwindows=driver.getWindowHandles();
		String mainwindow=driver.getWindowHandle();
		ArrayList<String> allwindows1=new ArrayList<String>(allwindows);
		driver.switchTo().window(allwindows1.get(allwindows1.size()-1));
		//change her
		driver.get(baseUrl);
		//change her
		CommonUtils.WSI_AdminLogin(driver);
		
		driver.get(baseUrl+"/ViewEmailLog");
		//driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_txtStartDate\"]")).clear();
		//date
		//driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_txtStartDate\"]")).sendKeys("7 Nov 2024");
		
		driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_txtSearch\"]")).sendKeys(CommonUtils.UIuserName); // enter email or mobile number
		driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_btnSearch\"]")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()='Edit']")).click();
		Thread.sleep(5000);
		String otp=driver.findElement(By.xpath("(//tbody)[5]//tr[2]//strong")).getText();
		System.out.println(otp);
	
		System.out.println(otp);
		driver.close();
		driver.switchTo().window(mainwindow);
		return otp;
		
	}
	
}
