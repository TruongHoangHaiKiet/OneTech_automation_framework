package javaBasic;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Topic_02_Data_Type {
	// Global variable
	//Primitive type/value type: Kiểu nguyên thủy
	// Hệ số nguyên không dấu thập phân
	byte bNumber = 1;
	short sNumber = 1500;
	int iNumber = 65000;
	long lNumber = 65000;
	
	// Hệ số nguyên có dấu thập phân
	float fNumber = 1.23f;
	double dNumber = 1.23d;
	
	char cChar = '1';
	boolean bStatus = false;
	
	// Reference type: Tham chiếu
	// String
	String address = "Ho Chi Minh";
	
	// Array
	String[] studentAddress = {address, "Ha Noi", "Da Nang"};
	Integer[] studentID = {15,20,25};
	
	// Class
	Topic_02_Data_Type topic;
	
	// Interface
	WebDriver driver;
	
	// Object
	Object aObject;
	
	// Collection
	// List/ Set/ Queue/ Map
	// List lưu trùng value
	List<WebElement> list = driver.findElements(By.tagName("address"));
	
	// Set không cho lưu trùng value
	Set<String> allWindowns = driver.getWindowHandles();
	List<String> productName = new ArrayList<String>();
	
	public static void main(String[] args) {
		// Local variable
	}
}
