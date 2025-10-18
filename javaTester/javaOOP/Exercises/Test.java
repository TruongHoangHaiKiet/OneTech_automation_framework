package javaOOP.Exercises;

public class Test {
    int a,b;

    public Test(){
        a = 10;
        b = 20;
    }

    public Test get(){
        return this;
    }

    public void display(){
        System.out.println(" a = " + a + " b = " +b);
    }

    public static void main(String[] args) {
        Test obj = new Test();
        obj.get().display();
    }
}
