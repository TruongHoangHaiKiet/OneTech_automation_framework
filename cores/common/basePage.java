package common;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class basePage {
	// Web Browser
	// 1 -  Access Modifier: public/ default/ private...
	// 2 - Kiểu trả về của hàm
	// 2.1 - void: Action (Click/ clear/ sendkey/ open/...)
	// 2.2 - Lấy dữ liệu ra: khác void: String/ int/ boolean/ Object...
	// getXXX: getCurrentUrl/ getTitle/ getCssValue/ getText/....
	// 3 - Tên hàm
	// 3.1 - Tính năng này dùng làm gì -> Tên
	// 3.2 - Convention (Camel case)
	// homNayAnGi()
	// homNayDiDau()
	// 4 - Tham số truyền vào
	// Khai báo 1 biến bên trong: Kiểu dữ liệu - Tên dữ liệu: String addressName, String pageUrl
	// 5 - Kiểu dữ liệu trả về trong hàm - tương ứng với kiểu trả về của hàm
	// 5.1 - void: không cần return
	// 5.2 - Khác void: thì return đúng capacity
	
	// Note: 
	// 1 - Tham số đầu tiên bắt buộc của 1 hàm tương tác với Web Browser là "WebDriver driver"
	
	
	/**
	 * Open any URL
	 * @author thhkiet
	 * @param driver
	 * @param pageUrl
	 */
	public void openPageUrl(WebDriver driver, String pageUrl) {
		driver.get(pageUrl);
	}
	
	
	/** Get current URL page
	 * @author thhkiet
	 * @param driver
	 * @return Current URL
	 */
	public String getCurrentPageUrl(WebDriver driver) {
		return driver.getCurrentUrl();
	}
	
	public String getPageTitle(WebDriver driver) {
		return driver.getTitle();
	}
	
	public String getPageSourseCode(WebDriver driver) {
		return driver.getPageSource();
	}
	
	public void backToPage(WebDriver driver) {
		driver.navigate().back();
	}
	
	public void forwardToPage(WebDriver driver) {
		driver.navigate().forward();
	}
	
	public void refreshToPage(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void cancelAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	public String getTextAlert(WebDriver driver) {
		return driver.switchTo().alert().getText();
	}
	
	public void sendkeyToAlert(WebDriver driver, String sendkeyToAlert) {
		driver.switchTo().alert().sendKeys(sendkeyToAlert);
	}
	
	// Chỉ đúng cho duy nhất 2 tab/window
	public void switchToTabByID(WebDriver driver, String expectedID) {
		// Lấy ra ID của tất cả các tab/window đang có
		Set<String> alltabIDs = driver.getWindowHandles();

		// Dùng vòng lặp để duyệt qua từng ID
		for (String id : alltabIDs) {
			if (!id.equals(expectedID)) { // Nếu như ID của tab/window mới khác với expectedID thì switch tới ID đó
				driver.switchTo().window(id);
				break;
			}
		}
	}

	// Đúng với tất cả trường hợp: 2 hoặc nhiều hơn 2 tab/ window đều đúng
	public void switchToTabByTitle(WebDriver driver, String expectedTitle) {
		// Lấy ra ID của tất cả các tab/window đang có
		Set<String> alltabIDs = driver.getWindowHandles();

		// Dùng vòng lặp để duyệt qua từng ID
		for (String id : alltabIDs) {
			// Switch vào từng tab/ window trước rồi kiểm tra sau
			driver.switchTo().window(id);

			// Lấy ra title của tab/ window vừa switch vào
			String actualTitle = driver.getTitle();

			// Kiểm tra nếu title bằng với expected title
			if (actualTitle.equals(expectedTitle)) {
				// Thoát khỏi vòng lặp
				break;
			}
		}

	}
	
	public boolean closeAllWindowsWithoutParent(WebDriver driver, String parentID) {
		Set<String> allWindows =  driver.getWindowHandles();
		for (String runWindows : allWindows) {
			if (!runWindows.equals(parentID)) {
				driver.switchTo().window(runWindows);
				driver.close();	
			}
		}
		driver.switchTo().window(parentID);
		if (driver.getWindowHandles().size() == 1) {
			return true;
		}else
			return false;
	}

}
