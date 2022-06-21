package javaBasic;

import java.util.Scanner;

public class Topic_01_Data_Type {
	static int studentNumber;
	static boolean status;
	static final String BROWSER_NAME = "Chrome"; // không cho phép override variable/ class/... - Constant
	String studentName = "Automation FC";
	boolean studentStatus;
	static final Scanner scanner = new Scanner(System.in);
	
	public static void main(String[]args) {
		int studentCount = 5;
		System.out.println(studentCount);
		
		// Khi sử dụng 1 biến global vào hàm static thì bắt buộc biến đó cũng phải là static hoặc access thông qua 1 object/ instant của class
		Topic_01_Data_Type topic = new Topic_01_Data_Type();
		System.out.println(topic.studentStatus);
		
		System.out.println(studentNumber);
		System.out.println(status);
		
		// Biến static
		System.out.println(Topic_01_Data_Type.studentNumber);
		System.out.println(Topic_01_Data_Type.status);
		System.out.println(Topic_01_Data_Type.BROWSER_NAME);
		
		String name = scanner.nextLine();
		System.out.println(name);
		System.out.println(name);
		System.out.print(name);
		System.out.print(name);
	}
	
	// Getter: Trả về dữ liệu thì dùng return
	public String getStudentName() {
		return this.studentName;
	}
	
	// Setter: Gán dữ liệu 
	// Action (click, sendkeys, quit, close,...) thường trả về void
	public void setStudentName(String stdName) {
		this.studentName = stdName;
	}
	
}
