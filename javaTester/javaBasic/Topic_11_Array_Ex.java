package javaBasic;

import org.testng.annotations.Test;

public class Topic_11_Array_Ex {
	int number[] = {3, -7, 2, 5, 9, -6, 10, 12};
	
	public void TC_01_Max_Number() {
		int maxNum = 0;
		for (int i = 0; i < number.length; i++) {
			if (maxNum < number[i]) {
				maxNum = number[i];
			}
		}
		System.out.println("Số lớn nhất là: " + maxNum);
	}
	
	public void TC_02_Sum_First_Last_Number() {
		int sum = number[0] + number[number.length - 1];
		System.out.println("Tổng của phần tử đầu và cuối mảng: " + sum);
	}
	
	
	public void TC_03_Even_Number() {
		int evenNum;
		for (int i = 0; i < number.length; i++) {
			if(number[i] % 2 == 0) {
				evenNum = number[i];
				System.out.println("Số chẵn trong mảng: " + evenNum);
			}
		}
	}
	
	
	public void TC_04_Sum_Odd_Number_Greater_Than_0() {
		int arr[] = {3, -7, 2, 5, 9, -6, 10, 12};
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			if(arr[i] % 2 != 0 && arr[i] > 0) {
				sum = sum + arr[i];
				System.out.println("Số lẻ lớn hơn 0: " + arr[i]);
			}
		}
		System.out.println("Tổng số lẻ lớn hơn 0: " + sum);
	}
	
	public void TC_05_Number_In_Range() {
		for (int i = 0; i < number.length; i++) {
			if (number[i] >= 0 && number[i] <= 10) {
				System.out.println(number[i]);
			}
		}
	}
	
//	@Test
	public void  TC_06_Sum_Average_Number() {
		int arr[] = {3, 5, 7, 30, 10, 5, 8, 23, 0, -5};
		int sum = 0, ave = 0;
		for (int i = 0; i <= arr.length; i++) {
			sum +=i;
		}
		ave = sum/arr.length;
		System.out.println("Tổng = " + sum);
		System.out.println("Trung bình cộng = " + ave);
	}

	
}
