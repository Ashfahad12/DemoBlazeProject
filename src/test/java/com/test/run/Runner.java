package com.test.run;

import com.demoblaze.product.Laptops;
import com.demoblaze.product.Products;

public class Runner {
	
	public static void main(String[] args) throws InterruptedException {
		Products obj = new Products();
		Laptops obj1 = new Laptops();
		
		obj.getProduct();
		obj1.getLaptop();
		
	}

}
