package com.demoblaze.product;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.page.object.model.PageObjectModel;

public class Products {
	
	WebDriver driver;
	PageObjectModel POM;
	
	public void getProduct() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		POM = new PageObjectModel(driver);
		driver.get(POM.getAppURL());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		List<WebElement> productName = POM.getProductName();
		System.out.println("Product Count = " +productName.size());
		
		System.out.println("Product Names:");
		for(int i=0;i<productName.size();i++) {
			System.out.println(productName.get(i).getText());
		}
		List<Integer> allPrice = new ArrayList<>();
		
		List<WebElement> productPrice = POM.getProductPrice();
		
		System.out.println("Product Price:");		
		for(int i=0;i<productPrice.size();i++) {
			System.out.println(productPrice.get(i).getText());
			allPrice.add(Integer.parseInt(productPrice.get(i).getText().replace("$", "")));
		}
		
		Collections.sort(allPrice);
		
		int max = allPrice.get(0);
		int secondMax = allPrice.get(0);
		int thirdMax = allPrice.get(0);
		for(int i=0;i<allPrice.size();i++) {
			if(allPrice.get(i)>max) {
				thirdMax=secondMax;
				secondMax=max;
				max=allPrice.get(i);
			}
		}
		
		System.out.println("Max price = " +max);
		System.out.println("2nd max price = " +secondMax);
		System.out.println("3rd max price = " +thirdMax);
		
		Collections.reverse(allPrice);
		
		int min = allPrice.get(0);
		int secondMin = allPrice.get(0);
		int thirdMin = allPrice.get(0);
		for(int i=0;i<allPrice.size();i++) {
			if(allPrice.get(i)<min) {
				thirdMin=secondMin;
				secondMin=min;
				min=allPrice.get(i);
			}
		}
		
		System.out.println("Min price =" +min);
		System.out.println("2nd Min price = " +secondMin);
		System.out.println("3rd Min price = " +thirdMin);
		
		driver.quit();
		
	}
	
	public static void main(String[] args) {
		Products obj = new Products();
		obj.getProduct();
		
	}

}
