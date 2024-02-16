package javaBasic;

import org.testng.annotations.Test;

import java.util.Scanner;

public class Topic_07_Exercise {
    Scanner scanner = new Scanner(System.in);
    @Test
    public void Ex_02() {
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();
        String operator = scanner.next();
        // Nhược điểm của switch-case
        // required: 'char, byte, short, int, Character, Byte, Short, Integer, String, or an enum'
        // enum variables = constant
        // Không dùng với các toán tử so sánh trong case: = < > != ==

        // Nhược điểm của if-else:
        // Khó đọc code (readable)
        // Không check trùng lặp
        switch (operator) {
            case "+":
                System.out.println("A + B = " + (firstNumber + secondNumber));
                break;
            case "-":
                System.out.println("A - B = " + (firstNumber - secondNumber));
                break;
            case "x":
                System.out.println("A x B = " + (firstNumber * secondNumber));
                break;
            case "%":
                System.out.println("A % B = " + (firstNumber % secondNumber));
                break;
            case "/":
                System.out.println("A / B = " + (firstNumber / secondNumber));
        }
    }
    
    @Test
    public void Ex_01() {
    	int a = scanner.nextInt();
    	switch (a) {
    	case 1:
    		System.out.println("Number is One");
    		break;
    	case 2:
    		System.out.println("Number is Two");
    		break;
    	case 3:
    		System.out.println("Number is Three");
    		break;
    	case 4:
    		System.out.println("Number is Four");
    		break;
    	case 5:
    		System.out.println("Number is Five");
    		break;
    	case 6:
    		System.out.println("Number is Six");
    	case 7:
    		System.out.println("Number is Six");
    	case 8:
    		System.out.println("Number is Six");
    	case 9:
    		System.out.println("Number is Six");
    		break;
		case 10:
			System.out.println("Number is Six");
			break;
		default:
			throw new RuntimeException("Please correct number format");
		}
    }
    
    @Test
    public void Ex_03() {
    	System.out.println("Input month: ");
    	int month = scanner.nextInt();
    	switch (month) {
    	case 1:
    		System.out.println("Month has 31 days");
    		break;
    	case 2:
    		System.out.println("Month has 28 days");
    		break;
    	case 3:
    		System.out.println("Month has 31 days");
    		break;
    	case 4:
    		System.out.println("Month has 30 days");
    		break;
    	case 5:
    		System.out.println("Month has 31 days");
    		break;
    	case 6:
    		System.out.println("Month has 30 days");
    		break;
    	case 7:
    		System.out.println("Month has 31 days");
    		break;
    	case 8:
    		System.out.println("Month has 31 days");
    		break;
    	case 9:
    		System.out.println("Month has 30 days");
    		break;
    	case 10:
    		System.out.println("Month has 31 days");
    		break;
    	case 11:
    		System.out.println("Month has 30 days");
    		break;
		case 12:
			System.out.println("Month has 31 days");
			break;
		default:
			throw new RuntimeException("Please correct month");
		}	
    }
}
