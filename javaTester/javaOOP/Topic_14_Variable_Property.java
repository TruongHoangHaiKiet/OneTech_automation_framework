package javaOOP;

public class Topic_14_Variable_Property {
	static int studentNumber;
	static float studentScore;
	static String studentCountry;
	static boolean studentStatus;
	
	// Access Modifier
	// Data Type
	// Variable name
	// Variable value
	private String studentName = "Automation FC"; // Biến toàn cục (Global variable)

	// Static variable - Dùng trực tiếp và gán lại được 
	public static String studentAddress = "Ho Chi Minh";
	
	// Private variable - Dùng trong phạm vi Class này (Cho tất cả instance/ object dùng)
	private static String studentPhone = "0987654321";
	
	// Final variable - Không cho phép gán lại/ không override lại
	// Cố định dữ liệu không được phép thay đổi trong quá trình chạy
	final String country = "Viet Nam";
	
	// Static final variable: hằng số (constant)
	// Nó không được ghi đè
	// Có thể truy cập rộng rãi cho tất cả các instance/ thread
	static final float PI_NUMBER = 3.14567890f;
	
	
	// Access modifier: default
	int studentID = 10056;

	public Topic_14_Variable_Property() {
		// Local variable - Biến cục bộ: constructor
		String studentName = "Automation FC";
	}
	
	// Hàm (Method) - static
	public static void main(String[] args) {
		// Local variable - Biến cục bộ: hàm
		String studentName = "Automation FC";
		
		if (studentName.startsWith("Automation")) {
			// Local variable - Biến cục bộ: block code
			int number = 100;
		}
		studentAddress = "Da Nang";
		studentPhone = "1234567890";
		
		// Local variable: bắt buộc phải khởi tạo mới được sử dụng		
		System.out.println(studentNumber);
		System.out.println(studentScore);
		System.out.println(studentCountry);
		System.out.println(studentStatus);

	}

	// Hàm (Method) - non static
	public void display() {
		// Local variable - Biến cục bộ: hàm
		String studentName = "Automation FC";
	}

}
