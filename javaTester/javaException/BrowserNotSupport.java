package javaException;

public class BrowserNotSupport extends Exception {
    public BrowserNotSupport(String browserName){
        super(String.format("Browser with name = %s is not support!", browserName.toUpperCase()));
    }
}
