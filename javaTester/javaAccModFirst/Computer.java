package javaAccModFirst;

public class Computer {
	// Property
	private int ssdSize;
	String ramProductName;
	protected String cpuProductName;
	public int vgaSize;
	
	// Method
	void setSsdSize (int ssdSize) {
		this.ssdSize = ssdSize;
	}
	
	void setRamProductName(String productName) {
		ramProductName = productName;
	}
	
	protected void setCpuProductName (String cpuProduct) {
		cpuProductName = cpuProduct;
	}
	
	public void setVgaSize(int vgaSize) {
		this.vgaSize = vgaSize;
	}
	
	public static void main (String args[]) {
		Computer comp = new Computer();
		
		// Method
		comp.setVgaSize(6);
		System.out.println(comp.vgaSize);
		
		// Property
		comp.vgaSize = 12;
		System.out.println(comp.vgaSize);
	}
}
