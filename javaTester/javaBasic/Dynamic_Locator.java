package javaBasic;

public class Dynamic_Locator {
	public static final String MY_ORDER_LINK = "xpath=//a[text()='My Orders']";
	public static final String MY_APPLICATIONS_LINK = "xpath=//a[text()='My Applications']";
	public static final String ACCOUNT_INFORMATION_LINK = "XPath=//a[text()='Account Information']";
	
	// 1 tham số động (page name)
	public static final String DYNAMIC_SIDEBAR_LINK = "xpath=//a[text()='%s']";
	
	// 2 tham số động 
	public static final String DYNAMIC_COUNTRY_LINK = "//td[@data-key='country' and text()='%s']/following-sibling::td[@data-key='total' and text()='%s']";
	
	// 3 tham số động
	public static final String DYNAMIC_MALES_LINK = "//td[@data-key='country' and text()='%s']/following-sibling::td[@data-key='males' and text()='%s']/following-sibling::td[@data-key='total' and text()='%s']";
	
	public static void main(String[] args) {
		clickToElement(DYNAMIC_SIDEBAR_LINK, "My Orders");
		clickToElement(DYNAMIC_SIDEBAR_LINK, "My Applications");
		clickToElement(DYNAMIC_SIDEBAR_LINK, "Account Information");
		
		clickToElement(DYNAMIC_COUNTRY_LINK,"Afghanistan","791312");
		clickToElement(DYNAMIC_COUNTRY_LINK,"AFRICA","24853148");
		clickToElement(DYNAMIC_COUNTRY_LINK,"Albania","49397");
		
		clickToElement(DYNAMIC_MALES_LINK, "Afghanistan", "407124", "791312");
		clickToElement(DYNAMIC_MALES_LINK, "AFRICA", "12599691", "24853148");
		clickToElement(DYNAMIC_MALES_LINK, "Albania", "25266", "49397");
	}
	
	public static void clickToElement(String locator) {
		System.out.println(locator);
	}
	
	// 1 tham số động (page name)
	public static void clickToElement(String locator, String pageName) {
		// 1 - xpath=//a[text()='%s']
		// 2 - String.format("xpath=//a[text()='%s']", "My Orders")
		// 3 - xpath=//a[text()='My Orders']
		locator = String.format(locator, pageName);
		System.out.println(locator);
	}
	
	// 1-n tham số chỉ cần 1 hàm
	// Rest parameter: Những tham số cuối cùng/ còn lại, bắt buộc những tham số này phải để cuối cùng
	public static void clickToElement(String locator, String... values) {
		locator = String.format(locator, (Object[])values);
		System.out.println(locator);
	}
}
