package javaBasic;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Topic_12_String {

	public static void main(String[] args) {
		WebDriver driver;
//		System.setProperty("webdriver.gecko.driver", ".\\browserDrivers\\geckodriver.exe");
//		driver = new FirefoxDriver();
		
		String schoolName = "Automation Testing";
		String courseName = "AUTOMATION TESTING";
		String schoolAddress = "Ho Chi Minh city";

		System.out.println("Độ dài = " + schoolName.length());
		System.out.println("Lấy ra 1 ký tự = " + schoolName.charAt(8));
		System.out.println("Nối 2 chuỗi = " + schoolName.concat(" " + schoolAddress));
		System.out.println("Nối 2 chuỗi = " + schoolName + " " + schoolAddress);
		
		System.out.println("Kiểm tra 2 chuỗi bằng nhau tuyệt đối = " + schoolName.equals(courseName));
		System.out.println("Kiểm tra 2 chuỗi bằng nhau tuyệt đối = " + schoolName.equals("Automation Testing"));
		
		System.out.println("Kiểm tra 2 chuỗi không phân biệt viết hoa/ thường = " + schoolName.equalsIgnoreCase(courseName));
		
		System.out.println("Có bắt đầu bằng 1 kí tự/ chuỗi kí tự = " + schoolName.startsWith("A"));
		System.out.println("Có bắt đầu bằng 1 kí tự/ chuỗi kí tự = " + schoolName.startsWith("Automation"));
		System.out.println("Có bắt đầu bằng 1 kí tự/ chuỗi kí tự = " + schoolName.startsWith("T"));
		
		System.out.println("Có chứa 1 kí tự/ chuỗi kí tự = " + schoolName.contains("Automation"));
		System.out.println("Có chứa 1 kí tự/ chuỗi kí tự = " + schoolName.contains("T"));
		System.out.println("Có chứa 1 kí tự/ chuỗi kí tự = " + schoolName.contains("Testing"));
		
		System.out.println("Có kết thúc bằng 1 kí tự/ chuỗi kí tự = " + schoolName.endsWith("g"));
		System.out.println("Có kết thúc bằng 1 kí tự/ chuỗi kí tự = " + schoolName.endsWith("Testing"));
		System.out.println("Có kết thúc bằng 1 kí tự/ chuỗi kí tự = " + schoolName.endsWith("Automation"));
		
		System.out.println("Vị trí của 1 kí tự/ chuỗi kí tự trong chuỗi = " + schoolName.indexOf("a"));
		System.out.println("Vị trí của 1 kí tự/ chuỗi kí tự trong chuỗi = " + schoolName.indexOf("Testing"));
		System.out.println("Vị trí của 1 kí tự/ chuỗi kí tự trong chuỗi = " + schoolName.indexOf("T"));
		
		System.out.println("Tách 1 kí tự/ chuỗi kí tự trong chuỗi = " + schoolName.substring(11));
		System.out.println("Tách 1 kí tự/ chuỗi kí tự trong chuỗi = " + schoolName.substring(11,15));
		
		//Split: Tách chuỗi thành 1 mảng dựa vào 1 kí tự/ chuỗi kí tự
		String result = "Viewing 48 of 132 results";
		String results[] = result.split(" ");
		for (String string : results) {
			System.out.println(string);
		}
		System.out.println(results[1]);
		
		//Replace
		String productPrice = "100.00$";
		productPrice = productPrice.replace("$", "");
		System.out.println(productPrice);
		
		// Sắp xếp nó: Sort Data (Asc/ Desc)
		float productPriceF = Float.parseFloat(productPrice);
		System.out.println(productPriceF);
		
		productPrice = String.valueOf(productPriceF);
		System.out.println(productPrice);
		
		String osName = System.getProperty("os.name");
		System.out.println(osName);
		//Window 10
		// Handle multiple OS: MAC/ Windows (Actions - keys - Ctrl/ Command)
		if (osName.toLowerCase().contains("window")) {
			Keys key = Keys.CONTROL;
		}else {
			Keys key = Keys.COMMAND;
		}
		//Multiple browser: toUpperCase
		//firefox = FIREFOX (Enum)
		
//		String driverInstantName = driver.toString();
//		System.out.println(driverInstantName);
		// FirefoxDriver: firefox on WINDOWS (db771dc8-164e-4d3f-b0b8-5aad161c163d)
		// Close browser/ driver
//		if (driverInstantName.contains("IE")) {
			// Sleep cứng thêm 5s sau mỗi sự kiện chuyển page
//		}
		
		// Khoảng trắng/ xuống dòng/ tab
		String helloWorld = "  \n  \t  	Hello World!		";
		System.out.println(helloWorld.trim());
		
		helloWorld = " ";
		System.out.println("Empty= " + helloWorld.isEmpty());
		System.out.println("Blank= " + helloWorld.isBlank());
		
		// Dynamic locator
		// Đại diện cho 1 chuỗi: %s
		String dynamicButtonXpath = "//button[@id='%s']";
		System.out.println("Click on Login button = " + dynamicButtonXpath.format(dynamicButtonXpath, "login"));
		System.out.println("Click on Search button = " + dynamicButtonXpath.format(dynamicButtonXpath, "search"));
		System.out.println("Click on Register button = " + dynamicButtonXpath.format(dynamicButtonXpath, "register"));
	}

}
