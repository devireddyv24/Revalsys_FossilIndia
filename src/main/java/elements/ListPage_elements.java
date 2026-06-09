package elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class ListPage_elements {
	
	@FindBy(how = How.XPATH,using = "//*[text()='Womens ']")
	public WebElement Women;

	@FindBy(how = How.XPATH,using = "//*[@name='sort']")
	public WebElement Sort_By;

	@FindBy(how = How.XPATH,using = "//*[@name='sort']/option[2]")
	public WebElement Low_To_High;

	@FindBy(how = How.XPATH,using = "//*[@name='sort']/option[3]")
	public WebElement High_To_Low;
	
	@FindBy(how = How.XPATH,using = "//*[@class='icon-logo']")
	public WebElement Logo;
	@FindBy(how = How.XPATH,using = "//*[text()='Mens ']")
	public WebElement MenLink;
	
	//*[text()='Mens ']
	@FindBy(how = How.XPATH,using = "(//*[@class='sup'])[1]")
	public WebElement Product_Price1;

	@FindBy(how = How.XPATH,using = "(//*[@class='sup'])[8]")
	public WebElement Product_Price2;

	@FindBy(how = How.XPATH,using = "(//*[@class='sup'])[3]")
	public WebElement Product_Price3;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='sup'])[9]")
	public WebElement Product_Price6;
	
	@FindBy(how = How.XPATH,using = "//*[@id='price']")
	public WebElement Price_facet;

	@FindBy(how = How.XPATH,using = "//*[@class='ng5-slider-span ng5-slider-pointer ng5-slider-pointer-min']")
	public WebElement Min_Price;

	@FindBy(how = How.XPATH,using = "//*[@class='ng5-slider-span ng5-slider-pointer ng5-slider-pointer-max']")
	public WebElement Max_Price;

	@FindBy(how = How.XPATH,using = "//*[@class='ngx-slider-span ngx-slider-bubble ngx-slider-limit ngx-slider-floor']")
	public WebElement Min_Price_Value;
	
	@FindBy(how = How.XPATH,using = "//*[@class='ngx-slider-span ngx-slider-bubble ngx-slider-model-value']")
	public WebElement Min_Price_Drag_Value;

	@FindBy(how = How.XPATH,using = "(//*[@class='ngx-slider-span ngx-slider-bubble ngx-slider-model-high'])[1]")
	public WebElement Max_Price_value;

	@FindBy(how = How.XPATH,using = "//*[@class='ngx-slider-span ngx-slider-bubble ngx-slider-model-high']")
	public WebElement Max_Price_Drag_Value;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='listImageView'])")
	public List<WebElement> Product_Count;

	@FindBy(how = How.XPATH,using = "//*[text()='CLEAR ALL']")
	public WebElement Collopsed1;
	
	
	
	//List Page Filters
	
	@FindBy(how = How.XPATH,using = "(//*[@class='panel-title'])[2]")
	public WebElement Panel_Title;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' S']")
	public WebElement Size;
	
	@FindBy(how = How.XPATH,using = "//*[@class='panel-title'])[3]")
	public WebElement Panel_Title_3;
	
	@FindBy(how = How.XPATH,using = "(//*[contains(text(),'Mehendi')])[2]")
	public WebElement Filter;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='panel-title'])[4]")
	public WebElement Panel_Title_4;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[1]/following::label[1]")
	public WebElement Filter1;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[2]/following::label[1]")
	public WebElement Filter2;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[3]/following::label[1]")
	public WebElement Filter3;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[4]/following::label[1]")
	public WebElement Filter4;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[5]/following::label[1]")
	public WebElement Filter5;
	
	@FindBy(how = How.XPATH,using = "(//*[@type='checkbox'])[5]/following::label[2]")
	public WebElement Filter5_1;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='custom-control fill-checkbox'])[1]")
	public WebElement Tags;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='custom-control fill-checkbox'])[2]")
	public WebElement Tags_2;
	
	@FindBy(how = How.XPATH,using = "(//*[@id='anc-proLink'])[7]")
	public WebElement link;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Color: Green']")
	public WebElement Color_Filter;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='filterCategory active'])[1]")
	public WebElement Filter_1;

	public ListPage_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}



}
