package javaOOP;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Topic_17_Getter_Setter {
	// Kiểm tra/ validate dữ liệu được
	private String personName;
	private int personAge;
	private int personPhone;

	// Setter
	public void setPersonName(String personName) {
		if (personName == null || personName.isEmpty() || personName.isBlank()) {
			throw new IllegalArgumentException("Vui lòng nhập lại tên");
		} else {
			this.personName = personName;
		}
	}

	// Getter
	public String getPersonName() {
		return this.personName;
	}

	public int getPersonAge() {
		return personAge;
	}

	public void setPersonAge(int personAge) {
		if (personAge <= 15 || personAge > 60) {
			throw new IllegalArgumentException("Vui lòng nhập lại tuổi");
		} else {
			this.personAge = personAge;
		}
	}

	public int getPersonPhone() {
		return personPhone;
	}

	public void setPersonPhone(int personPhone) {
		if(!String.valueOf(personPhone).startsWith("0")) {
			throw new IllegalArgumentException("Số điện thoại bắt đầu bằng: 09 - 03 - 012 - 016 - 018 - 019");
		}else if (String.valueOf(personPhone).length() < 10 || String.valueOf(personPhone).length() > 11) {
			throw new IllegalArgumentException("Số điện thoại phải từ 10-11 số");
		}else
			this.personPhone = personPhone;
	}

	public void showPersonInfo() {
		System.out.println(personName);
		System.out.println(personAge);
		System.out.println(personPhone);
	}

}
