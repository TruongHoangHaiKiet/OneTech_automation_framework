package javaOOP;

public class Testing extends Animals{

	public static void main(String[] args) {
		// Truy cập trực tiếp từ Class
		// Không cần phải tạo instance/ object 
		// Không nên lạm dụng tạo các biến là static
		System.out.println(Topic_15_Non_Access_Modifier.browserName);

		// Khởi tạo các class
		Topic_15_Non_Access_Modifier.sendkeyToElement("Link");
		
		Topic_15_Non_Access_Modifier topic = new Topic_15_Non_Access_Modifier();
		System.out.println(topic.colorCar);
	}
	
	public void clickToElement(String elementName) {
		System.out.println(elementName);
	}
	// Không báo lỗi trong quá trình compile (trình biên dịch khi mình viết code sai)
	// Không đúng convention/ không đúng chuẩn của java sẽ báo lỗi ngay
	// 2 loại lỗi 
	// Lỗi Compiler: Trong quá trình viết code sẽ báo lỗi
	// Lỗi runtime: Trong quá trình mình run system/ run testcase

	@Override
	protected void setAnnimalName() {
		// TODO Auto-generated method stub
		
	}
	

}
