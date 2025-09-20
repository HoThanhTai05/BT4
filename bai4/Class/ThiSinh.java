package Class;

import java.util.Scanner;

public class ThiSinh {
    // thuộc tính
    private int soBD140;
    private String hoTen140;
    private String diaChi140;
    private String dienUuTien140;

    // phương thức
    // hàm khởi tạo không đối số
    public ThiSinh() {

    }

    // hàm khởi tạo có đối số
    public ThiSinh(int soBD140, String hoTen140, String diaChi140, String dienUuTien140) {
        this.soBD140 = soBD140;
        this.hoTen140 = hoTen140;
        this.diaChi140 = diaChi140;
        this.dienUuTien140 = dienUuTien140;
    }

    // hàm nhập
    public void nhapThongTin(Scanner sc) {
        System.out.print("\tNhap so bao danh: ");
        soBD140 = sc.nextInt();
        sc.nextLine();
        System.out.print("\tNhap ho ten: ");
        hoTen140 = sc.nextLine();
        System.out.print("\tNhap dia chi: ");
        diaChi140 = sc.nextLine();
        System.out.print("\tNhap dien uu tien: ");
        dienUuTien140 = sc.nextLine();
    }

    // hàm hiển thị
    public void hienThiThongTin() {
        System.out.println("\tSo bao danh: " + soBD140);
        System.out.println("\tHo ten: " + hoTen140);
        System.out.println("\tDia chi: " + diaChi140);
        System.out.println("\tDien uu tien: " + dienUuTien140);
    }

    // hàm lấy ra thông tin về số báo danh
    public int getSoBD() {
        return soBD140;
    }
}
