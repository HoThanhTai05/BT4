package Class;

import java.util.Scanner;

public class KhoiA extends ThiSinh {
    // thuộc tính
    private String mon140_1;
    private String mon140_2;
    private String mon140_3;

    // phương thức
    // hàm khởi tạo không đối số
    public KhoiA() {

    }

    // hàm khởi tạo có đối số
    public KhoiA(String mon140_1, String mon140_2, String mon140_3) {
        this.mon140_1 = mon140_1;
        this.mon140_2 = mon140_2;
        this.mon140_3 = mon140_3;
    }

    // hàm nhập
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("\tNhap mon 1: ");
        mon140_1 = sc.nextLine();
        System.out.print("\tNhap mon 2: ");
        mon140_2 = sc.nextLine();
        System.out.print("\tNhap mon 3: ");
        mon140_3 = sc.nextLine();
    }

    // hàm hiển thị
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("\tTo hop mon thi: " + mon140_1 + " - " + mon140_2 + " - " + mon140_3);
    }
}
