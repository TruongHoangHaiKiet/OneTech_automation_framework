package javaOOP;

public class Topic_13_Class_Object_Ex {
	private int maSinhVien;
	private String hoTen;
	private float lyThuyet, thucHanh;
	private float average_score;
	
	public Topic_13_Class_Object_Ex(int maSinhVien, String hoTen, float lyThuyet, float thucHanh) {
		this.maSinhVien = maSinhVien;
		this.hoTen = hoTen;
		this.lyThuyet = lyThuyet;
		this.thucHanh = thucHanh;
	}
	
	private int getMaSinhVien() {
		return maSinhVien;
	}


	protected void setMaSinhVien(int maSinhVien) {
		this.maSinhVien = maSinhVien;
	}


	private String getHoTen() {
		return hoTen;
	}


	protected void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}


	protected float getLyThuyet() {
		return lyThuyet;
	}


	protected void setLyThuyet(float lyThuyet) {
		this.lyThuyet = lyThuyet;
	}


	protected float getThucHanh() {
		return thucHanh;
	}


	protected void setThucHanh(float thucHanh) {
		this.thucHanh = thucHanh;
	}
	
	private float Average_Score() {
		average_score = (lyThuyet + thucHanh * 2)/3;
		return average_score;
	}
	
	private void showInfoSV() {
		System.out.println("Mã sinh viên: " + getMaSinhVien());
		System.out.println("Họ tên sinh viên: " + getHoTen());
		System.out.println("Điếm trung bình: " + Average_Score());
	}
	
	public static void main (String[] args) {
		Topic_13_Class_Object_Ex sv1 = new Topic_13_Class_Object_Ex(2024001, "Nguyễn Văn A", 8f, 9f);
		Topic_13_Class_Object_Ex sv2 = new Topic_13_Class_Object_Ex(2024001, "Phạm Thanh B", 6.5f, 5.5f);
		Topic_13_Class_Object_Ex sv3 = new Topic_13_Class_Object_Ex(2024001, "Lê Thị C", 6.5f, 7.5f);
		
		sv1.showInfoSV();
		sv2.showInfoSV();
		sv3.showInfoSV();
	}
}
