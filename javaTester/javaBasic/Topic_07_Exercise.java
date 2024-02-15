package javaBasic;

import org.testng.annotations.Test;

import java.util.Scanner;

public class Topic_07_Exercise {
    Scanner scanner = new Scanner(System.in);
    @Test
    public void TC_04() {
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
}
