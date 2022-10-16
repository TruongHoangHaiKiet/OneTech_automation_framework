package javaBasic;

import org.testng.annotations.Test;

public class Topic_04_Exercise {

	@Test
	public void DisplayNameAndAge() {
		int age = 20;
		String name = "Tuan";
		int ageOf15NextYear = age + 15;
		System.out.println("After 15 year, age of " + name + " will be " + ageOf15NextYear);
	}
	
	@Test
	public void SwapNumber() {
		int a = 3,b = 4;
		System.out.println("Value a after swapping = " + (a+b-a));
		System.out.println("Value b after swapping = " + (a+b-b));
	}
	
	@Test
	public void isAGreaterThanB() {
		int a = 4, b = 3;
		boolean result = (a > b) ? true : false;
		System.out.println(result);
	}

}
