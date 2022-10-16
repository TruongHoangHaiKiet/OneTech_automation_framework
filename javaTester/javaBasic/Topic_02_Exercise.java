package javaBasic;

import org.testng.annotations.Test;

public class Topic_02_Exercise {

	@Test
	public void Tong_Hieu_Tich_Thuong() {
		int a = 6;
		int b = 2;
		
		System.out.println("Tổng = " + (a+b));
		System.out.println("Hiệu = " + (a-b));
		System.out.println("Tích = " + (a*b));
		System.out.println("Thương = " + (a/b));

	}
	
	@Test
	public void Dien_Tich_HCN() {
		float width = 7.5f;
		float height = 3.8f;
		System.out.println("Dien tich HCN = " + (width*height));
	}
	
	@Test
	public void Display_Name() {
		String name = "Hello Automation Testing";
		System.out.println("Name = " + name);
	}

}
