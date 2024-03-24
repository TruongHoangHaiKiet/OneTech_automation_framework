package javaBasic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Topic_11_Array {

	public static void main(String[] args) {
//		int[] number = {1,9,9,8,17};
		// Lấy phần tử dựa trên index
//		System.out.println(number[0]);
//		System.out.println(number[3]);
//		System.out.println(number[4]);
		
		// Cố định
		// Được define cố định bao nhiêu phần tử khi viết code (Compile)
		String student[] = {"Nam", "Long", "An"};
		for (int i = 0; i >= 0; i++) {
			if (student[i].equals("Long")) {
				System.out.println(i);
				break;
			}
		}
		
		// Động
		ArrayList<String> stdName = new ArrayList<String>();
		
		// Khi chạy code mới add(Runtime)
		for (String std: student) {
			stdName.add(std);
		}
		
		List<String> names = Arrays.asList("Tom", "Jerry", "Donald");
		for (String name: names) {
			System.out.println("Name: " + name);
		}
		
		String std_name = Arrays.toString(student);
		System.out.println(std_name);
	}

}
