package javaOOP_polymorphism;

public class Operator {
	public void sum(int a, int b) {
		System.out.println(a + b);
	}
	public void sum(float a, float b) {
		System.out.println(a + b);
	}
	public void sum(long a, long b) {
		System.out.println(a + b);
	}
	public void sum(double a, double b) {
		System.out.println(a + b);
	}

	public static void main(String[] args) {
		Operator op = new Operator();
		
		// Trình biên dịch nó sẽ chọn phương thức nào tương ứng với kiểu dữ liệu truyền vào
		op.sum(5,10);
		op.sum(500l,1000l);
		op.sum(5.01d,10.02d);
		op.sum(5.1234f,1f);

	}

}
