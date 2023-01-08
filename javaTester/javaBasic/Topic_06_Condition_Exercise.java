package javaBasic;

import java.util.Scanner;

import org.testng.annotations.Test;

public class Topic_06_Condition_Exercise {
	Scanner scanner = new Scanner(System.in);

//	@Test
	public void TC_01_isOdd_Even_Number() {	
		System.out.println("Input a number: ");
		int number = scanner.nextInt();
		if (number % 2 == 0) {
			System.out.println("Number is even");
		}else {
			System.out.println("Number is odd");
		}
		
	}

//	@Test
	public void TC_02_Greatest_number() {
		System.out.println("Input two number: ");
		int numberA = scanner.nextInt();
		int numberB = scanner.nextInt();
		if (numberA >= numberB) {
			System.out.println("Number " + numberA + " is greater than or equal to " + numberB);
		}else {
			System.out.println("Number " + numberA + " is lower than " + numberB);
		}
		
	}

//	@Test
	public void TC_03_isSameStudentName() {
		String firstStudent = scanner.nextLine();
		String secondStudent = scanner.nextLine();
		
		// Kiểu Reference
		// Kiểm tra cái value của biến
		// Kiểm tra vị trí của biến trong vùng nhớ
		if (firstStudent.equals(secondStudent)) {
			System.out.println("Tên 2 học sinh giống nhau");
		}else {
			System.out.println("Tên 2 học sinh khác nhau");
		}
		
		// Kiểu primitive
		if (firstStudent == secondStudent) {
			System.out.println("Tên 2 học sinh giống nhau");
		}else {
			System.out.println("Tên 2 học sinh khác nhau");
		}
	}

//	@Test
	public void TC_04_isGreatestNumber() {
		System.out.println("Input three number: ");
		int numberA = scanner.nextInt();
		int numberB = scanner.nextInt();
		int numberC = scanner.nextInt();
		
		if (numberA > numberB && numberA > numberC) {
			System.out.println("Number " + numberA + " is greatest");
		}else if (numberB > numberC) {
			System.out.println("Number " + numberB + " is greatest");
		}else {
			System.out.println("Number " + numberC + " is greatest");
		}
			
		
	}
	
//	@Test
	public void TC_05_isInNumberRange() {
		System.out.println("Input a number: ");
		int number = scanner.nextInt();
		if(number >= 10 && number <= 100) {
			System.out.println("Number is in range 10 to 100");
		}else {
			System.out.println("Number isn't in range 10 to 100");
		}
	}
	
//	@Test
	public void TC_06_detectPointType() {
		System.out.println("Input a number: ");
		float point = scanner.nextFloat();
		if (point >= 0 && point < 5) {
			System.out.println("Student gets point D");
		} else if (point >= 5 && point < 7.5) {
			System.out.println("Student gets point C");
		} else if (point >= 7.5 && point < 8.5) {
			System.out.println("Student gets point B");
		} else if (point >= 8.5 && point <= 10) {
			System.out.println("Student gets point A");
		}else if (point < 0 || point > 10) {
			System.out.println("Please input valid point !");
		}
	}
	
	@Test
	public void TC_07_detectNumberOfDaysInMonth() {
		System.out.println("Input a month: ");
		int month = scanner.nextInt();
		if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12 ) {
			System.out.println("This month has 31 days");
		} else if (month == 2) {
			System.out.println("This month has 28 or 29 days");
		}else {
			System.out.println("This month has 30 days");
		}
	}
}
