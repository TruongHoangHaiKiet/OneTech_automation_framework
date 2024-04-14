package javaAccModFirst;

public class Laptop{
	public static void main(String args[]) {
		Computer comp = new Computer();

		// Method
		comp.setVgaSize(6);
		System.out.println(comp.vgaSize);

		// Property
		comp.vgaSize = 12;
		System.out.println(comp.vgaSize);	
	}
	
}
