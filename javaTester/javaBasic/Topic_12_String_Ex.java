package javaBasic;

import java.util.Scanner;

import org.testng.annotations.Test;

public class Topic_12_String_Ex {
	String courseName = "Automation Testing Academy 2024 Online";
	
	public void TC_01() {
		char courseNameArr[] = courseName.toCharArray();
		int countUpper = 0;
		int countLower = 0;
		int countNumber = 0;
		for (char character: courseNameArr) {
			if (character <= 'Z' && character >= 'A') {
				countUpper++;
			}
			if (character <= 'z' && character >= 'a') {
				countLower++;
			}
			if (character <= '9' && character >= '0') {
				countNumber++;
			}
		}
		System.out.println("Sum of uppercase = " + countUpper);
		System.out.println("Sum of lowercase = " + countLower);
		System.out.println("Sum of numbercase = " + countNumber);
	}
	
	public void TC_02() {
		char courseNameArr[] = courseName.toCharArray();
		int count = 0;
		int countNumber = 0;
		for (char c : courseNameArr) {
			if (c == 'a') {
				count++;
			}
			if (c <= '9' && c >= '0') {
				countNumber++;
			}
		}
		System.out.println("Số kí tự là a có trong chuỗi = " + count);
		System.out.println("Chuỗi có chứa từ Testing = " + courseName.contains("Testing"));
		System.out.println("Chuỗi có có bắt đầu bằng từ Automation = " + courseName.startsWith("Automation"));
		System.out.println("Chuỗi có có kết thúc bằng từ Online = " + courseName.endsWith("Online"));
		System.out.println("Vị trí của Academy có trong chuỗi  = " + courseName.indexOf("Academy"));
		System.out.println("Thay thế từ Online bằng Ofline = " + courseName.replace("Online", "Offline"));
		System.out.println("Sum of numbercase = " + countNumber);
		
	}

//	@Test
	public void TC_03() {
		Scanner sc = new Scanner(System.in);
		String str_input = sc.nextLine();
		System.out.println("Nhập chuỗi: " + str_input);
		char courseNameArr[] = str_input.toCharArray();
		for (int i = courseNameArr.length -1 ; i >=0 ; i--) {
			System.out.println(courseNameArr[i]);
		}
	}
	
	@Test
	public void TC_04() {
		Scanner sc = new Scanner(System.in);
		String number = sc.nextLine();
		int num_length = number.length();
		if (num_length == 10) {
			if (number.startsWith("7") || number.startsWith("8") || number.startsWith("9")) {
				System.out.println("Số điện thoại đúng định dạng");
			}else {
				System.out.println("Số điện thoại sai định dạng");
			}
		}else {
			System.out.println("Nhập lại đúng số điện thoại hợp lệ");
		}
	}
	
}
