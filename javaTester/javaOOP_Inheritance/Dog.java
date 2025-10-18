package javaOOP_Inheritance;

public class Dog extends Animal implements Flyable{
	
	private int age;
	
	public void setAge(int age) {
		if (age < 0 || age == 0 || age > 15)
			throw new IllegalArgumentException("Vui lòng nhập lại tuổi");
		else
			this.age = age;
	}
	
	public int getAge() {
		return age;
	}

	public void run() {
		System.out.println("Running...");
	}

	@Override
	public void fly() {
		System.out.println("Flying...");
	}

	public static void main(String[] args) {
		Dog dog = new Dog();
		dog.eat();
		hungry();
	}
}
