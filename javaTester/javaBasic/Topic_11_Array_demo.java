package javaBasic;

public class Topic_11_Array_demo {
		String name;
		int age;
		
		public Topic_11_Array_demo(String name, int age){
			this.name = name;
			this.age = age;
		}
		
		public void display() {
			System.out.println("Name: " + name);
			System.out.println("Age: " + age);
		}
		
		public static void main(String[] args) {
			Topic_11_Array_demo[] students = new Topic_11_Array_demo[3];
			students[0] = new Topic_11_Array_demo("Tuan", 24);
			students[1] = new Topic_11_Array_demo("Cuong", 25);
			students[2] = new Topic_11_Array_demo("Duc", 24);
			for (int i = 0; i < students.length; i++) {
				students[i].display();
			}
		}

}
