package javaBasic;

import org.testng.annotations.Test;

public class Topic_11_Array_Ex2 {
	int number[] = {3, -7, 2, 5, 9, -6, 10, 12};
	
//	@Test
	public void TC_01_Max_Number(){
		int maxNum = 0;
		for (int i = 0; i < number.length; i++){
			if (number[i] > maxNum){
				maxNum = number[i];
			}
		}
		System.out.println("Max number is " + maxNum);
	}

//	@Test
	public void TC_02_Sum_First_Last_Number(){
		int sum = 0;
		sum = number[0] + number[number.length -1];
		System.out.println("Sum First Last Number: " + sum);
	}

//	@Test
	public void TC_03_Even_Number(){
		int evenNum;
		for (int i = 0; i < number.length; i++){
			if (number[i] % 2 == 0) {
				evenNum = number[i];
				System.out.println("Even Number: " + evenNum);
			}
		}
	}

//	@Test
	public void TC_04_Sum_Odd_Greater_Than_0(){
		int sumOdd = 0;
		for (int i = 0; i < number.length; i++){
			if (number[i] % 2 != 0 && number[i] > 0){
				sumOdd += number[i];
			}
		}
		System.out.println("Tổng các số lẻ lớn hơn 0: " +sumOdd);
	}

//	@Test
	public void TC_05_Number_Greater_Equal_Than_0_Or_Less_Equal_10(){
		int numList = 0;
		for (int i = 0; i < number.length; i++){
			if (number[i] >= 0 && number[i] <= 10){
				numList = number[i];
				System.out.println("Các số lớn hơn hoặc bằng 0 và nhỏ hơn hoặc bằng 10: " + numList);
			}
		}
	}

//	@Test
	public void TC_06_Sum_And_Average_Numbers(){
		int sum = 0;
		float avg = 0;
		for (int i = 0; i < number.length; i++){
			sum += number[i];
		}
		avg = sum/ number.length;
		System.out.println("Tổng các số trong mảng: " + sum);
		System.out.println(("Trung bình cộng các số trong mảng: " + avg));
	}

	String ID, Name;
	double score;
	int age;
	public Topic_11_Array_Ex2(String ID, String Name, int age, double score){
		this.ID = ID;
		this.Name = Name;
		this.score = score;
		this.age = age;
	}

	public void display(){
		System.out.println("ID - " + ID);
		System.out.println("Name - " + Name);
		System.out.println("Score - " + score);
		System.out.println("Age - " + age);
		System.out.println("------------------------");
	}

	public static void main(String[] args) {
		Topic_11_Array_Ex2[] students = new Topic_11_Array_Ex2[3];
		students[0] = new Topic_11_Array_Ex2("TC01", "Tuan", 18, 10);
		students[1] = new Topic_11_Array_Ex2("TC02", "Manh", 18, 9.5);
		students[2] = new Topic_11_Array_Ex2("TC03", "Tran", 18, 8.5);
		for (int i = 0; i < students.length; i++){
			students[i].display();
		}
	}
	
}
