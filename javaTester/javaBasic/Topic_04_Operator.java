package javaBasic;

public class Topic_04_Operator {

	public static void main(String[] args) {
		int number = 10;
		number += 5;
		System.out.println(number);
		
		// Chia lấy nguyên 15/3 = 3
		System.out.println(number/3);
		
		// Chia lấy dư 15%7 = 2 dư 1
		System.out.println(number % 7);
		
		// In number ra trước: 10 
		// sau đó mới ++ tăng number lên 1 = 11
		System.out.println(number++);
		
		// ++ tăng number lên 1 = 12 trước
		// sau đó in number ra 12 
		System.out.println(++number);
		
		for (int i = 0; i < 3; i++) {
			System.out.println(i);
		}
		
		String address = "Ho Chi Minh";
		if (address != "Ha Noi") {
			System.out.println("Address is not same");
		}
		
		// Biểu thức tam nguyên (=, ?, :)
		boolean status = (address != "Ha Noi") ? true:false;
		System.out.println(status);
		

	}

}
 