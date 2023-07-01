package singletonPattern;

import java.util.Random;

public class GlobalConstants {
    // Private static variable
    private static GlobalConstants globalInstance;
    private int number;
    private GlobalConstants(int number){
        this.number = number;
        System.out.println("Demo instance = " + this.number);
    }

    public static synchronized GlobalConstants getGlobalInstance(){
        if (globalInstance == null){
            globalInstance = new GlobalConstants(new Random().nextInt());
            System.out.println("New instance");
        }else {
            System.out.println("Existing instance");
        }
        return globalInstance;
    }
}
