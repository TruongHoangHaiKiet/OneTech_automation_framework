package javaBasic;

public class Topic_05_Primitive_Casting {

	public static void main(String[] args) {
		// Implicit = không mất dữ liệu
//		byte bNumber = 123;
//		System.out.println(bNumber);
//		
//		short sNumber = bNumber;
//		System.out.println(sNumber);
//		
//		int iNumber = sNumber;
//		System.out.println(iNumber);
//		
//		long lNumber = iNumber;
//		System.out.println(lNumber);
//		
//		float fNumber = lNumber;
//		System.out.println(fNumber);
//		
//		double dNumber = fNumber;
//		System.out.println(dNumber);
		
		// Explicit = mất dữ liệu
		double dNumber = 987456321987456d;
		System.out.println(dNumber);
		
		float fNumber = (float) dNumber;
		System.out.println(fNumber);
		
		long lNumber = (long) fNumber;
		System.out.println(lNumber);
		
		int iNumber = (int) fNumber;
		System.out.println(iNumber);
		
		

	}

}
