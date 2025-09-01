package javaBasic;

import org.testng.annotations.Test;

import java.util.Scanner;

public class Topic_09_While_Do_While_Ex2 {
	public static void main(String[] args) {
//		TC_01_For();
//		TC_01_While();
//		TC_01_Do_While();
//		TC_02_While();
//		TC_03_Do_While();
//		TC_04_Do_While();
//		TC_05_Do_While();
		TC_06_While();
	}


	public static void TC_01_For() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số n: ");
		int num = sc.nextInt();
		for (int i = num; i <= 100; i++){
			if ( i%2 == 0){
				System.out.println("Các số chẵn từ " + num + " đến 100 là " + i);
			}
		}
	}
	
	
	public static void TC_01_While() {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		System.out.println("Nhập số n: ");
		while(num <= 100){
			if (num%2 == 0){
				System.out.println("Các số chẵn từ số đã nhập đến 100 là: " + num);
			}
			num++;
		}
	}
	
	
	public static void TC_01_Do_While() {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		do {
			if (num % 2 == 0) {
				System.out.println("Các số chẵn từ Do - While: " + num);
			}
			num++;
		}
		while (num <= 100);
	}
	
	
	public static void TC_02_While() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số A: ");
		int numberA = sc.nextInt();
		System.out.println("Nhập số B: ");
		int numberB = sc.nextInt();
		int num = numberA;
		System.out.println("Các số từ range đã nhập chia hết cho 3 và 5: ");
		if (numberA < numberB) {
			while (numberA <= num && num <= numberB) {
				if (num % 3 == 0 && num % 5 == 0) {
					System.out.println(num);
				}
				num++;
			}
		}else if (numberA > numberB) {
			System.out.println("Số A phải nhỏ hơn số B");
		}

	}

	public static void TC_03_Do_While() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số nguyên n: ");
		int numberB = sc.nextInt();
		int sumOdd = 0, i = 0;
		do{
			i++;
			if (i%2 !=0)
				sumOdd += i;
		}while(i <= numberB);
		System.out.println("Tổng các số lẻ từ 0 đến " + numberB + " là " + sumOdd);
		
	}

	public static void TC_04_Do_While(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số nguyên a: ");
		int numberA = sc.nextInt();
		System.out.println("Nhập số nguyên b: ");
		int numberB = sc.nextInt();
		int num = numberA;
		System.out.println("Các số từ range đã nhập chia hết cho 3: ");
		if (numberA < numberB) {
			do {
				if (num % 3 == 0){
					System.out.println(num);
				}
				num++;
			}while (numberA <= num && num <= numberB);
		}else if (numberA > numberB) {
			System.out.println("Số A phải nhỏ hơn số B");
		}
	}

	public static void TC_05_Do_While(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số n: ");
		int n = sc.nextInt();
		int i = 0;
		int giaithua=1;
		do{
			i++;
			giaithua *= i;
		}while(i <= n);
		System.out.println("Tổng giai thừa: " + giaithua);
	}

	public static void TC_06_While(){
		int sum = 0;
		int i = 1;
		while(i <= 10){
			if (i%2 == 0)
				sum += i;
			i++;
		}
		System.out.println("Tổng các số chẵn từ 1 đến 10: " + sum);
	}
	
}
