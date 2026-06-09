package StaticData;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class StaticData {
	public static String Report="MegaMenu";
	public  WebDriver driver;
	public static DesiredCapabilities cap;
	public  File fi;
	public  Workbook wb;
	public  Sheet s1;
	public  Sheet s2;
	public  Sheet s3;

	public static  DateFormat DateReport=new SimpleDateFormat("yyyy_MMM_dd hh_mm_ss a");
	public static  Date daterep=new Date();
	public static   String timereport=DateReport.format(daterep);
	public static ExtentReports extent=new ExtentReports("D:\\Scripts\\ManyavarUAT\\ColorFamily\\Report" +Report+ timereport +".html",true);
	public static ExtentTest logger=extent.startTest(Report);
	public static String ScreenshotSavingPath="D:\\Scripts\\ManyavarUAT\\ColorFamily\\screenshots\\";

	public void openbrowser() throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	public void Excel(String FileName) throws BiffException, IOException	
	{

		fi=new File(FileName);
		wb = Workbook.getWorkbook(fi);
		s1 = wb.getSheet(0);
		s2 = wb.getSheet(1);
		//s3 = wb.getSheet(2);

	}

	public  void passscreenshot(WebDriver driver,String screenshotname,String data) throws IOException
	{
		File f1= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(f1, new File(ScreenshotSavingPath +"pass/"+ screenshotname +".png"));
		logger.log(LogStatus.PASS, data,logger.addScreenCapture(ScreenshotSavingPath +"pass/"+ screenshotname +".jpg"));
		extent.endTest(logger);
		extent.flush();

	}

	public  void failscreenshot(WebDriver driver,String screenshotname,String data) throws IOException
	{
		File f1= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(f1, new File(ScreenshotSavingPath +"fail/"+ screenshotname +".png"));
		logger.log(LogStatus.FAIL, data,logger.addScreenCapture(ScreenshotSavingPath +"fail/"+ screenshotname +".jpg"));
		extent.endTest(logger);
		extent.flush();

	}

	public void scrolldown(int n)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,"+n+")","");
	}
	public void scrollup(int n)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,-"+n+")","");
	}

	public void wait(int n) throws InterruptedException
	{
		Thread.sleep(n);
	}

}



