package javaOOP.Exercises;

public class Quan_Ly_Sinh_Vien_OOP2 {
    private int maSinhVien;
    private String hoTen;
    private float diemLyThuyet, diemThucHanh;

    private Quan_Ly_Sinh_Vien_OOP2(int maSinhVien, String hoTen, float diemLyThuyet, float diemThucHanh){
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.diemLyThuyet = diemLyThuyet;
        this.diemThucHanh = diemThucHanh;
    }

    private void setMaSinhVien(int maSinhVien){
        this.maSinhVien = maSinhVien;
    }

    private void setHoTen(String hoTen){
        this.hoTen = hoTen;
    }

    private void setDiemLyThuyet (float diemLyThuyet){
        this.diemLyThuyet = diemLyThuyet;
    }

    private void setDiemThucHanh (float diemThucHanh) {
        this.diemThucHanh = diemThucHanh;
    }

    private int getMaSinhVien(){
        return this.maSinhVien;
    }

    private String getHoTen(){
        return this.hoTen;
    }

    private float getDiemLyThuyet(){
        return this.diemLyThuyet;
    }

    private float getDiemThucHanh(){
        return this.diemThucHanh * 2;
    }

    private float diemTrungBinh(){
        return (this.getDiemLyThuyet() + this.getDiemThucHanh()) /3;
    }

    public static void main(String[] args) {
        Quan_Ly_Sinh_Vien_OOP2 sv1 = new Quan_Ly_Sinh_Vien_OOP2(001, "Nguyen Van Mot", 5, 8);
        Quan_Ly_Sinh_Vien_OOP2 sv2 = new Quan_Ly_Sinh_Vien_OOP2(002, "Tran Van Hai", 6, 9);
        Quan_Ly_Sinh_Vien_OOP2 sv3 = new Quan_Ly_Sinh_Vien_OOP2(003, "Pham Van Ba", 7, 10);
        System.out.println(sv1.getMaSinhVien());
        System.out.println(sv1.getHoTen());
        System.out.println("Diem trung binh cua sv1 " + sv1.diemTrungBinh());
        System.out.println(sv2.getMaSinhVien());
        System.out.println(sv2.getHoTen());
        System.out.println("Diem trung binh cua sv2 " + sv2.diemTrungBinh());
        System.out.println(sv3.getMaSinhVien());
        System.out.println(sv3.getHoTen());
        System.out.println("Diem trung binh cua sv3 " + sv3.diemTrungBinh());

    }
}
