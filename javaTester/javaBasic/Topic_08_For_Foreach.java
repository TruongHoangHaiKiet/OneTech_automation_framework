package javaBasic;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Topic_08_For_Foreach {
	WebDriver driver;

//	@Test
	public void TC_01_For_Iterate() {
		for (int i = 1; i < 5; i++) {
			System.out.println(i);
		}
		// Vế 1: biến tạm dùng để tăng giá trị lên sau mỗi lần duyệt
		// Dùng để so sánh với tổng giá trị
		// Vế 2: So sánh với tổng
		// Vế 3: Tăng i lên 1 đơn vị sau khi chạy vào thân vòng for

		// Lần 1
		// i = 0
		// 0 < 5: đúng
		// System.out.println(0);
		// i++: tăng lên 1 đơn vị (i = 1)

		// Lần 2
		// i = 1
		// 1 < 5: đúng
		// System.out.println(1);
		// i++: tăng lên 1 đơn vị (i = 2)

		// Lần 3
		// i = 2
		// 2 < 5: đúng
		// System.out.println(2);
		// i++: tăng lên 1 đơn vị (i = 3)

		// Lần 4
		// i = 3
		// 3 < 5: đúng
		// System.out.println(3);
		// i++: tăng lên 1 đơn vị (i = 4)

		// Lần 5
		// i = 4
		// 4 < 5: đúng
		// System.out.println(4);
		// i++: tăng lên 1 đơn vị (i = 5)

		// Lần 6
		// i = 5
		// 5 < 5: sai
		// dừng

	}

//	@Test
	public void TC_02_For_Array() {
		// Array/ List/ Set/ Queue (index)
		// Luôn luôn tính từ 0
		String[] cityName = { "Ho Chi Minh", "Ha Noi", "Da Nang", "Can Tho", "Hai Phong", "Khanh Hoa" };
		// For kết hợp với if: Thoả mãn điều kiện mới action
		// Biến đếm - dùng điều kiện để filter
		for (int i = 0; i < cityName.length; i++) {
			if (cityName[i].equals("Da Nang")) {
				System.out.println("Do action!");
				break;
			}
		}

		for (int i = 0; i < cityName.length; i++) {
			if (cityName[i].equals("Da Nang")) {
				System.out.println("Do action!");
			}
			// Tất cả các giá trị (element) đều được chạy qua dù đã thoả mãn điều kiện rồi
		}
	}

	@Test
	public void TC_03_For_Each() {
		// Array
		String[] cityName = { "Ho Chi Minh", "Ha Noi", "Da Nang", "Can Tho", "Hai Phong", "Khanh Hoa" };
		// Dùng để chạy qua tất cả các giá trị
		for (String city : cityName) {
			System.out.println(city);
		}
		
		// Java Collection
		// Class: ArrayList/ LinkedList/ Vector/...
		// Interface: List/ Set/ Queue
		List<String> cityAddress = new ArrayList<String>();
		System.out.println(cityAddress.size());
		
		//Compile (Coding)
		cityAddress.add("Bac Giang");
		cityAddress.add("Ha Giang");
		cityAddress.add("Tuyen Quang");
		System.out.println(cityAddress.size());
		
		//Run time (Running)
		for (String city: cityName) {
			cityAddress.add(city);
		}
		System.out.println(cityAddress.size());
		
		for (String cityAdd: cityAddress) {
			System.out.println(cityAdd);
		}
		
		// Java Generic
		List<WebElement> links = driver.findElements(By.cssSelector("//a"));
		
		// Xử lý dữ liệu/ get text/ value/ css/ attribute
		for (WebElement link : links) {
			System.out.println(link);
			// Chuyển page
			// Refresh DOM/ HTML
			// Không còn tồn tại element đã lưu
			// Fail -> StaleElementException
		}
	}
}
