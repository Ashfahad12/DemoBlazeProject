package com.demoblaze.product;

import java.time.Duration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.page.object.model.LaptopsPageObjectModel;

public class Laptops {
	
	WebDriver driver;
	LaptopsPageObjectModel POM;
	
	public void getLaptop() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		POM = new LaptopsPageObjectModel(driver);
		driver.get(POM.getAppURL());
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(6));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		WebElement laptopBtn = POM.getLaptopBtn();
		laptopBtn.click();
		
		try {
			Thread.sleep(9);
		} catch (InterruptedException e) {
			
		}
		
		WebElement firstLaptop = POM.getFirstLaptop();
		WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(9));
		explicitWait.until(ExpectedConditions.elementToBeClickable(firstLaptop));
		
		List<WebElement> laptopName = POM.getLaptopName();
		System.out.println("Total Laptop amount = " +laptopName.size());
		
		for(int i=0; i<laptopName.size(); i++) {
			System.out.println("Laptop name = " +laptopName.get(i).getText());
			
		}
		
		List<WebElement> laptopPrice = POM.getLaptopPrice();
		System.out.println("Total Laptop amount = " +laptopPrice.size());
		
		List<Integer> allPrice = new ArrayList<>();
		
		for(int i=0; i<laptopPrice.size(); i++) {
			int eachPrice = Integer.parseInt(laptopPrice.get(i).getText().replace("$", ""));
			System.out.println("Laptop price = " +eachPrice);
			allPrice.add(eachPrice);
		}
		
		System.out.println("All laptop price = " +allPrice);
		
		Collections.sort(allPrice);
		System.out.println("Laptop price sort order = " +allPrice);
		
		int max = allPrice.get(0);
		int secondMax = allPrice.get(0);
		int thirdMax = allPrice.get(0);
		
		for(int i=0; i<allPrice.size(); i++) {
			int eachPrice = allPrice.get(i);
			if(eachPrice>max) {
				thirdMax=secondMax;
				secondMax=max;
				max=eachPrice;
			}
			
		}
		
		System.out.println("Max price = " +max);
		System.out.println("2nd max price = " +secondMax);
		System.out.println("3rd max price = " +thirdMax);
		
		Collections.reverse(allPrice);
		
		int min = allPrice.get(0);
		int secondMin = allPrice.get(0);
		int thirdMin = allPrice.get(0);
		
		for(int i=0; i<allPrice.size(); i++) {
			int eachPrice = allPrice.get(i);
			if(eachPrice<min) {
				thirdMin=secondMin;
				secondMin=min;
				min=eachPrice;
			}
			
		}
		
		System.out.println("Min price = " +min);
		System.out.println("2nd min price = " +secondMin);
		System.out.println("3rd min price = " +thirdMin);
		
		driver.quit();
		
	}

}
