package javaOOP;

public class Topic_14_Method {
	
	// Non- static
	void showCarName() {
		System.out.println("Toyota Corolla");
	}
	
	public static void showCarColor() {
		System.out.println("white");
	}
	
	
	public static void main(String[] args) {
		// Gọi vào trong 1 hàm static khác được
		showCarColor();
		
		// Gọi qua instance/ object
		Topic_14_Method obj = new Topic_14_Method();
		obj.showCarName();
		
		// static gọi trong class
		showCarColor();
		
		// static gọi ngoài class
		Topic_14_Method.showCarColor();

	}

}
