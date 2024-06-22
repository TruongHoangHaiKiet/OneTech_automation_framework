package javaOOP_overloading;

public class Topic_18_Overloading {
	private int firstNumber;
	private int secondNumber;
	
	private void sumNumber() {
		System.out.println(firstNumber + secondNumber);
	}
	
	private void sumNumber(int fistNumber, int secondNumber) {
		System.out.println(fistNumber + secondNumber);
	}
	
	private void sumNumber(float fistNumber, float secondNumber) {
		System.out.println(fistNumber + secondNumber);
	}
	
	private void sumNumber(int fistNumber, float secondNumber) {
		System.out.println(fistNumber + secondNumber);
	}
	
	
	public static void main(String[] args) {
		Topic_18_Overloading overloading = new Topic_18_Overloading();
		overloading.sumNumber(7,8);
	}
}
