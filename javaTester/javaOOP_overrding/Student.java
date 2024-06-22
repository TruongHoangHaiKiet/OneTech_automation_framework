package javaOOP_overrding;

public class Student extends Person implements Iwork{
	@Override
	public void eat() {
		System.out.println("Suất cơm 15.000đ");
	}

	@Override
	public void sleep() {
		System.out.println("Ngủ 10 tiếng/ ngày");
	}

	@Override
	public void workingTime() {
		System.out.println("Học 5 tiếng/ ngày");
	}
}
