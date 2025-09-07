package javaBasic;

import java.util.Scanner;

public class Topic_08_For_Foreach_Ex {
     static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        TC_01_Hien_Thi_So();
        TC_02_Hien_Thi_So_Tu_2_So();
        TC_03_Even_Number_1_to_10();
        TC_04_sum_from_a_to_b();
        TC_05_Sum_0dd_Number_from_0_to_n();
        TC_06_divide_3();
        TC_07_Giai_Thua();
    }

    public static void TC_01_Hien_Thi_So(){
        System.out.println("Nhập số nguyên n:");
        int n = sc.nextInt();
        if(n <= 0){
            System.out.println("Vui lòng nhập số nguyên dương");
        }else {
            System.out.println("Dãy số từ 1 đến " + n + " là:");
            for (int i = 1; i <= n; i++){
                System.out.print(i + " ");
            }
        }
        sc.close();

    }

    public static void TC_02_Hien_Thi_So_Tu_2_So(){
        System.out.println("Nhập số nguyên a: ");
        int a = sc.nextInt();
        System.out.println("Nhập số nguyên b: ");
        int b = sc.nextInt();
        if (a <= 0 || b <= 0){
            System.out.println("Vui lòng nhập số nguyên dương");
        }else if (a >= b) {
            System.out.println("Số nguyên a phải nhỏ hơn số nguyên b");
        }
        else{
            System.out.println("Dãy số từ " + a + " đến " + b + "là:");
            for (int i = a; i <= b; i++){
                System.out.print(i + " ");
            }
        }
        sc.close();
    }

    public static void TC_03_Even_Number_1_to_10(){
        int[] listNum = {1,2,3,4,5,6,7,8,9,10};
        int evenSum = 0;
        for (int i = 0; i < listNum.length; i++){
            if (listNum[i]%2 == 0){
                evenSum += listNum[i];
            }
        }
        System.out.println("Tổng các số chẵn: " +evenSum);
    }

    public static void TC_04_sum_from_a_to_b(){
        System.out.println("Nhập số nguyên a: ");
        int a = sc.nextInt();
        System.out.println("Nhập số nguyên b: ");
        int b = sc.nextInt();
        int sum = 0;
        if (a <= 0 || b <= 0){
            System.out.println("Vui lòng nhập số nguyên dương");
        }else if (a >= b) {
            System.out.println("Số nguyên a phải nhỏ hơn số nguyên b");
        }
        else {
            for (int i = a; i <= b; i++){
                sum += i;
            }
            System.out.println("Tổng các số từ " + a + " đến " + b + " là " + sum);
        }
    }

    public static void TC_05_Sum_0dd_Number_from_0_to_n(){
        System.out.println("Nhập số nguyên n: ");
        int n = sc.nextInt();
        int sum = 0;
        if (n <= 0){
            System.out.println("Vui lòng nhập số nguyên dương");
        }else {
            for (int i = 0; i <= n; i++){
                if (i%2!= 0){
                    sum += i;
                }
            }
            System.out.println("Tổng các số lẻ từ 0 đến " + n + " là " + sum);
        }
    }

    public static void TC_06_divide_3(){
        System.out.println("Nhập số nguyên a: ");
        int a = sc.nextInt();
        System.out.println("Nhập số nguyên b: ");
        int b = sc.nextInt();
        if (a <= 0 || b <= 0){
            System.out.println("Vui lòng nhập số nguyên dương");
        }else if (a >= b){
            System.out.println("Số nguyên a phải nhỏ hơn số nguyên b");
        }else {
            System.out.println("Các số chia hết cho 3 từ " + a + " đến " + b + " là ");
            for (int i = a; i <= b; i++ ){
                if (i % 3 == 0){
                    System.out.print(i + " ");
                }
            }
        }
    }
    public static void TC_07_Giai_Thua(){
        System.out.println("Nhập vào số n:");
        int n = sc.nextInt();
        int giaithua = 1;
        if (n <= 0){
            System.out.println("Vui lòng nhập số nguyên dương và lớn hơn 0");
        }else{
            for (int i = 1; i <= n; i++) {
                giaithua *= i;
            }
            System.out.println("Giai thừa của " + n + " là " + giaithua);
        }
    }
}
