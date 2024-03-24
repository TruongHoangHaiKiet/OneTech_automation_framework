package javaBasic;

import java.util.Scanner;

import org.testng.annotations.Test;

public class Topic_09_While_Do_While_Ex {
	Scanner sc = new Scanner(System.in);
	
	
	public void TC_01_For() {
		int number = sc.nextInt();
		for (int i = number; i <= 100; i++) {
			// Chia hết cho 2
			// 97/2 = 48 (phần nguyên)
			// 97%2 = 1 (phần dư)
			if (i % 2 == 0) {
				System.out.println("Các số chẵn từ " + number + " đến 100 là " + i );
			}
		}
	}
	
	
	public void TC_01_While() {
		int number = sc.nextInt();
		while (number < 100) {
			if (number % 2 == 0) {
				System.out.println("Các số chẵn từ While: " + number);
			}
			number++;
		}
	}
	
	
	public void TC_01_Do_While() {
		int number = sc.nextInt();
		do {
			number++;
			if (number % 2 == 0) {
				System.out.println("Các số chẵn từ Do - While: " + number);
			}
		}
		while (number < 100);
	}
	
	
	public void TC_02_While() {
		int numberA = sc.nextInt();
		int i = 0;
		while (numberA > 0) {
			if (numberA % 2 != 0) {
				i += numberA;
				System.out.println( numberA);
			}
			numberA--;
		}
		System.out.println(i);
		
	}
	
	@Test
	public void TC_05_While() {
		int numberA = sc.nextInt();
		int i = 1;
		while (numberA > 0) {
			i *= numberA;
			numberA--;
		}
		System.out.println(i);
		
	}
	
	
}
