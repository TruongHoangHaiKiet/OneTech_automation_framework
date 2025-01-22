package javaException;

public class TryCatchException {
    public static void main(String[] args) {
       try{
           int array[] = new int[10];
           array[10] = 30/1;
       }catch (ArithmeticException e){
           System.out.println("Không thể chia cho 0");
       }catch (IndexOutOfBoundsException e){
           System.out.println("Index vượt ngoài độ dài của MẢNG");
       }
    }
}
