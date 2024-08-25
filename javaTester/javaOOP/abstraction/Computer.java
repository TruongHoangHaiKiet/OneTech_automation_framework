package javaOOP.abstraction;

public abstract class Computer {
	
	// Non-abstract (Normal)
	public void showCPU() {
		System.out.println("Show CPU");
	}
	
	// Abstract
	protected abstract int setRAM();
	void showGPU() {
		
	}
	private void showHDD() {
		
	}
}
