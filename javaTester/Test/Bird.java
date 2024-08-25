package Test;

import javaOOP.abstraction.IFlyable;

public abstract class Bird implements IFlyable {
    private String color = "Red";
    @Override
    public void fly() {

    }

    protected String getBirdColor(){
        return this.color;
    }
}
