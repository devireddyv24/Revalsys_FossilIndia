package com.klm.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Banner_Elements {
	
	@FindBy(xpath="//*[text()='Site Mangement']")
	public WebElement Sitemanagement;
	
	@FindBy(xpath="//*[text()='Banner']")
	public WebElement Banner;
	
	@FindBy(xpath="//*[@title='Add Banner']")
	public WebElement AddBanner;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ddlBannerType']")
	public WebElement BannerType;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_rblUploadVideo_0']")
	public WebElement UploadVideo;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_rblUploadVideo_1']")
	public WebElement YoutubeVideo;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_fudVideoFile']")
	public WebElement BrowseVideo;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_ddlImageContainerType']")
	public WebElement ContainerType;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_fuUploadingImage']")
	public WebElement BrowseImage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lnkbtnSave']")
	public WebElement Savebtn;
	
	@FindBy(xpath="//*[text()='Upload video.']")
	public WebElement VideErrormsg;
	
	@FindBy(xpath="//*[text()='Invalid video link.']")
	public WebElement InvalidVideoErrormsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_rblYoutubeVideo_0']")
	public WebElement Videolink;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_rblYoutubeVideo_1']")
	public WebElement Embeddedlink;
	
	@FindBy(xpath="//*[text()='Select Youtube Video Type.']")
	public WebElement SelectYoutubeVideoErrormsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_txtTitle']")
	public WebElement Title;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_txtAlternateText']")
	public WebElement Alternativetext;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_txtContent']")
	public WebElement Description;
	
	@FindBy(xpath="//*[text()='Banner updated successfully.']")
	public WebElement VideoSuccessmsg;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_txtSearch']")
	public WebElement Searchtxt;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_btnSearch']")
	public WebElement Searchbtn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_lnkbtnClose']")
	public WebElement Closebtn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_gvBanner_ctl02_lnkbtnEdit']")
	public WebElement Editbtn;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_chkIsPublished']")
	public WebElement Publish;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_txtVideoLink']")
	public WebElement VideoLinktxt;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_txtEmbedScript']")
	public WebElement EmbVideoLinktxt;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_lbnImageDelete']")
	public WebElement DeleteImage;
	
	@FindBy(xpath="//*[@id='ctl00_ContentPlaceHolder1_ImageUploading_btnCrop']")
	public WebElement CropImage;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
