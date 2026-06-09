package elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Search_Page_Elements {

	
	@FindBy(how = How.XPATH,using = "//img[contains(@src,'/assets/images/header-icons/search-desktop.svg')]")
	public WebElement Search_icon;
	
	@FindBy(how = How.XPATH,using = "//*[@id='headerInput']")
	public WebElement Search_txt;
	
	@FindBy(how = How.XPATH,using = "//*[@class='form-select ng-pristine ng-valid ng-touched']")
	public WebElement Price_Filter;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='float-left font-20'])[5]/span/span[1]")
	public List<WebElement> Last_Price;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='float-left font-20'])[5]/span/span[1]")
	public WebElement Last_Price2;
	
	
	public Search_Page_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
