package javaOOP_overrding;

public class Employee extends Person implements Iwork{
	@Override
	public void eat() {
		System.out.println("Suất cơm 25.000đ");
	}

	@Override
	public void sleep() {
		System.out.println("Ngủ 7 tiếng/ ngày");	
	}

	@Override
	public void workingTime() {
		System.out.println("Làm 8 tiếng/ ngày");
	}
	
}
