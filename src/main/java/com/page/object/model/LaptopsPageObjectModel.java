package com.page.object.model;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LaptopsPageObjectModel {
	
	WebDriver driver;
	
	public LaptopsPageObjectModel(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	private String appURL = "https://www.demoblaze.com/";
	
	@FindBy (xpath = "//*[text()='Laptops']")
	private WebElement laptopBtn;
	
	@FindBy (xpath = "(//*[@class='col-lg-9']//h4)[1]")
	private WebElement firstLaptop;
	
	@FindBy (xpath = "//*[@class='col-lg-9']//h4")
	private List<WebElement> laptopName;
	
	@FindBy (xpath = "//*[@class='col-lg-9']//h5")
	private List<WebElement> laptopPrice;


	public String getAppURL() {
		return appURL;
	}

	public WebElement getLaptopBtn() {
		return laptopBtn;
	}

	public WebElement getFirstLaptop() {
		return firstLaptop;
	}

	public List<WebElement> getLaptopName() {
		return laptopName;
	}

	public List<WebElement> getLaptopPrice() {
		return laptopPrice;
	}

	

}
