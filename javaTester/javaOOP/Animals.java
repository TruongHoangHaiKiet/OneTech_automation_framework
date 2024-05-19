 package javaOOP;

// Abstract class
// Template
public abstract class Animals {
		// Variable
		String annimalName = "Dog";
		
		// Method
		// Không có phần thân (body)
		// Có thể dùng với public, protected
		// Bắt buộc các class con phải override các hàm này lại
	 protected abstract void setAnnimalName();
}
