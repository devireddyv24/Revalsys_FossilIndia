package com.klm.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class FAQ_elements {

	@FindBy(how = How.XPATH,using = "(//*[@class='faqCategoryImage'])[1]")
	public WebElement Category1;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='faqCategoryImage'])[2]")
	public WebElement Category2;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='faqCategoryImage'])[3]")
	public WebElement Category3;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='faqCategoryImage'])[4]")
	public WebElement Category4;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='faqCategoryImage'])[5]")
	public WebElement Category5;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='faqCategoryImage'])[6]")
	public WebElement Category6;
	
	public FAQ_elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	

}
