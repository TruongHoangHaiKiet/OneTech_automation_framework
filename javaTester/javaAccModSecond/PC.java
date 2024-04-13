package javaAccModSecond;

import javaAccModFirst.Computer;

public class PC extends Computer {
	public void showCpuProductName() {
		setVgaSize(10);
		System.out.println(vgaSize);
		
		vgaSize = 16;
		System.out.println(vgaSize);
	}
}
