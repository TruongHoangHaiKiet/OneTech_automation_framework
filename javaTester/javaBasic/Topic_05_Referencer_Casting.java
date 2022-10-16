package javaBasic;

public class Topic_05_Referencer_Casting {
	public String studentName;
	
	public String getStudentName() {
		return studentName;
	}
	
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	public void showStudentName() {
		System.out.println("Student name = " + studentName);
	}
	
	public static void main(String[] args) {
		Topic_05_Referencer_Casting firstStudent = new Topic_05_Referencer_Casting();
		Topic_05_Referencer_Casting secondStudent = new Topic_05_Referencer_Casting();
	
		firstStudent.setStudentName("Nguyen Van A");
		secondStudent.setStudentName("Tran Van B");
		
		firstStudent.showStudentName();
		secondStudent.showStudentName();
		
		// Ép kiểu
		firstStudent = secondStudent;
		
		firstStudent.showStudentName();
		secondStudent.showStudentName();
		
		secondStudent.setStudentName("Le Van C");
		firstStudent.showStudentName();
		secondStudent.showStudentName();
		
	}

}
