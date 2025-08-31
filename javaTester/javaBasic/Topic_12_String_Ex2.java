package javaBasic;

import org.testng.annotations.Test;

import java.util.Scanner;

public class Topic_12_String_Ex2 {
	String courseName = "Automation Testing Academy 2024 Online";

//	@Test
	public void TC_01() {
		char[] charCourseName = courseName.toCharArray();
		int countUpper = 0;
		int countLower = 0;
		int countNumber = 0;
		for (char countChar: charCourseName){
			if (countChar <= 'Z' && countChar >= 'A'){
				countUpper++;
			} else if (countChar <= 'z' && countChar >= 'a') {
				countLower++;
			} else if (countChar >= '0' && countChar <= '9') {
				countNumber++;
			}
		}
		System.out.println("Tổng số ký tự chữ in hoa: " + countUpper);
		System.out.println("Tổng số ký tự chữ in thường: " + countLower);
		System.out.println("Tổng số ký tự số: " + countNumber);
	}

//	@Test
	public void TC_02() {
		char[] charCourseName = courseName.toCharArray();
		int countCharA = 0;
		int countNum = 0;
		for (char countChar : charCourseName){
			if (countChar == 'a'){
				countCharA++;
			} else if (countChar >= '0' && countChar <= '9') {
				countNum++;
			}
		}
		System.out.println("Tổng số lượng kí tự là 'a' là: " + countCharA);
		System.out.println("Tổng số ký tự số: " + countNum);
		System.out.println("Chuỗi có chứa từ Testing không: " + courseName.contains("Testing"));
		System.out.println("Chuỗi có có bắt đầu bằng từ Automation không: " + courseName.startsWith("Automation"));
		System.out.println("Chuỗi có có kết thúc bằng từ Online không: " + courseName.endsWith("Online"));
		System.out.println("Vị trí của từ Academy trong chuỗi: " + courseName.indexOf("Academy"));
		System.out.println("Thay thế từ Online thành Offline: " + courseName.replace("Online", "Offline"));

	}

	@Test
	public static void main(String args[]) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Nhập chuỗi: ");
		String str_input = sc.nextLine();
		String str_swapped = "";
		char chaArrInput [] = str_input.toCharArray();
		for (int i = chaArrInput.length - 1; i >= 0; i--){
			str_swapped +=chaArrInput[i];
		}
		System.out.println("Chuỗi sau khi swapped: " + str_swapped);
		TC_04();
	}

	public static void TC_04() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số điện thoại (10 chữ số): ");
		String phoneNumber = sc.nextLine();
		if (isNumberic (phoneNumber) && phoneNumber.length() == 10){
			if (phoneNumber.startsWith("7") || phoneNumber.startsWith("8") || phoneNumber.startsWith("9")){
				System.out.println("Số điện thoại đúng định dạng");
			}else {
				System.out.println("Số điện thoại sai định dạng");
			}
		} else{
			System.out.println("Số điện thoại không được vượt quá 10 số và phải là dạng số");
		}
	}

	public static boolean isNumberic(String str) {
		if (str == null || str.length() == 0){
			return false;
		}
		for (char c : str.toCharArray()){
			if (!Character.isDigit(c)){
				return false;
			}
		}
		return true;

	}
	
}
