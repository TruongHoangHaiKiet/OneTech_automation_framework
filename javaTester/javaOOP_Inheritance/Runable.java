package javaOOP_Inheritance;

public class Runable {

	public Runable() {
		System.out.println("This is parent's constructor");
	}

	public Runable(String name) {
		System.out.println("This is parent's constructor" + name);
	}

	public Runable(String name, String age) {
		System.out.println("This is parent's constructor" + name);
		System.out.println("This is parent's constructor" + age);
	}

}
