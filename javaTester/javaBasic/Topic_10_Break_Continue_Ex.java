package javaBasic;

import java.util.Scanner;

public class Topic_10_Break_Continue_Ex {

	public static void main(String[] args) {
//		getWebBrowserType();
		getMonth();
	}
	public static void getWebBrowserType(){
		String[] listWebBrowser = {"Chrome", "Firefox", "Edge", "IE", "Openra", "Safari"};
		for (int i = 0; i <= listWebBrowser.length; i++){
			if (listWebBrowser[i].contains("Edge")){
				System.out.println("Lấy browser mong muốn trong list web browser: " + listWebBrowser[i]);
				break;
			}
		}

	}

	public static void getMonth() {
		String[] month = {"JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE", "JULY", "AUGUST", "SEPTEMBER", "OCTOBER", "NOVEMBER", "DECEMBER"};
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập tháng muốn xem: ");
		String input_month = sc.nextLine();
			switch (input_month){
				case "1":
					System.out.println("Tháng trong list tương ứng: " + month[0]);
					break;
				case "2":
					System.out.println("Tháng trong list tương ứng: " + month[1]);
					break;
				case "3":
					System.out.println("Tháng trong list tương ứng: " + month[2]);
					break;
				case "4":
					System.out.println("Tháng trong list tương ứng: " + month[3]);
					break;
				case "5":
					System.out.println("Tháng trong list tương ứng: " + month[4]);
					break;
				case "6":
					System.out.println("Tháng trong list tương ứng: " + month[5]);
					break;
				case "7":
					System.out.println("Tháng trong list tương ứng: " + month[6]);
					break;
				case "8":
					System.out.println("Tháng trong list tương ứng: " + month[7]);
					break;
				case "9":
					System.out.println("Tháng trong list tương ứng: " + month[8]);
					break;
				case "10":
					System.out.println("Tháng trong list tương ứng: " + month[9]);
					break;
				case "11":
					System.out.println("Tháng trong list tương ứng: " + month[10]);
					break;
				case "12":
					System.out.println("Tháng trong list tương ứng: " + month[11]);
					break;
			}
	}
}
