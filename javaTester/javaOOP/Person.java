package javaOOP;

public class Person {
	private String personName; 
	
	// Nested class/ Inner class
	public class People{
		String name = "";
	}
	
	public static void main(String[] args) {
		Person person = new Person();
		person.personName = "";
		Person.People people = person.new People();
		people.name = "";
	}

}
