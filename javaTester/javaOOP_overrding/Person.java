package javaOOP_overrding;

public abstract class Person {
	// Option
	public void eat() {
		System.out.println("Suất cơm 20.000đ");
	}
	
	// Must (template)
	public abstract void sleep();
	
	// Không thể override
	public final void walk() {
		System.out.println("Đi bộ");
	}
	
	// Không thể override
	public static void run() {
		System.out.println("Chạy");
	}
	
	// Không thể override
	private void dating() {
		System.out.println("Hẹn hò");
	}
	
	
}
