package javaBasic;

public class Topic_11_Students_Ex {

	int id, age;
	String name;
	double score;
	
	public Topic_11_Students_Ex( int id, int age, String name, double score) {
		this.id = id;
		this.age = age;
		this.name = name;
		this.score = score;
	}
	
	public void display() {
		System.out.println(this.id);
		System.out.println(this.age);
		System.out.println(this.name);
		System.out.println(this.score);
	}
	
	public static void main(String[] args) {
		Topic_11_Students_Ex[] students = new Topic_11_Students_Ex[3];
		students[0] = new Topic_11_Students_Ex (01, 16, "A", 8.5);
		students[1] = new Topic_11_Students_Ex (02, 17, "B", 9.5);
		students[2] = new Topic_11_Students_Ex (03, 18, "C", 10);
		for (int i = 0; i < students.length; i++) {
			System.out.println ("======================================");
			students[i].display();
		}

	}

}
