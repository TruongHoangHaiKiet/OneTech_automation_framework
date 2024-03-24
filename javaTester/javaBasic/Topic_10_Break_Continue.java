package javaBasic;

public class Topic_10_Break_Continue {

	public static void main(String[] args) {
		for (int i = 0; i < 5; i++) {
			System.out.println("Lần này của i (for thứ nhất) = " + i);
			System.out.println("====================================");
			for (int j = 0; j < 5; j++) {
				// Loại trừ 1 điều kiện này ra
				if (j == 3) {
					continue;
				}			
			System.out.println("Lần này của J (for thứ 2) = " + j);
			}
		}
	}
}
