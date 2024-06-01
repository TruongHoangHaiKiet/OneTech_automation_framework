package javaOOP;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;

public class Topic_16_This_Super extends BaseOOP {
	WebDriver driver;
	private int firstNumber;
	private int secondNumber;
	private long shortTimeout = 15;
	private long longTimeout = 45;
	
	public Topic_16_This_Super() {
		// Luôn luôn gọi qua constructor của class cha
		super(17);
		System.out.println("Constructor của lớp con");
	}
	
	public void setImplicitWait() {
		long shortTimeout = 30;
		driver.manage().timeouts().implicitlyWait(super.shortTimeout, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(this.shortTimeout, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(shortTimeout, TimeUnit.SECONDS);
	}
	
	public void clickToElement() {
		// Không dùng super nó sẽ gọi qua hàm ở Class con (hiện tại)
		setImplicitWait();
		
		// Gọi qua hàm ở lớp cha
		super.setImplicitWait();
		
	}
	
	public Topic_16_This_Super(int fNumber,int sNumber) {
		firstNumber = fNumber;
		secondNumber = sNumber;
	}
	
	public void sumNumber() {
		System.out.println(firstNumber + secondNumber);
	}

	public static void main(String[] args) {
		Topic_16_This_Super topic = new Topic_16_This_Super();
	}

}
