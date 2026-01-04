package com.page.object.model;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageObjectModel {
	
	WebDriver driver;
	
	public PageObjectModel(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	private String appURL = "https://www.demoblaze.com/";
	
	@FindBy (xpath = "//*[@class='col-lg-9']//h4")
	private List<WebElement> productName;
	
	@FindBy (xpath = "//*[@class='col-lg-9']//h5")
	private List<WebElement> productPrice;


	public String getAppURL() {
		return appURL;
	}

	public List<WebElement> getProductName() {
		return productName;
	}

	public List<WebElement> getProductPrice() {
		return productPrice;
	}
	
	

}
