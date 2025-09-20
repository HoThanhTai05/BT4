package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
    // thuộc tính
    private ArrayList<ThiSinh> dsts;

    // phương thức
    public TuyenSinh() {
        dsts = new ArrayList<ThiSinh>(10);
    }

    // hàm thêm 1 thí sinh
    public void themThiSinh(ThiSinh ts) {
        dsts.add(ts);
    }

    // nhập danh sách
    public void nhapDanhSach(Scanner sc) {
        ThiSinh ts;
        int chon;

        System.out.print("Nhap vao so luong thi sinh: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("Thi sinh thuoc khoi nao (1-KhoiA; 2-KhoiB; 3-KhoiC): ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    ts = new KhoiA("Toan", "Ly", "Hoa"); // sẽ gán vào mon140_1, mon140_2, mon140_3
                    break;
                case 2:
                    ts = new KhoiB("Toan", "Hoa", "Sinh");
                    break;
                case 3:
                    ts = new KhoiC("Van", "Su", "Dia");
                    break;
                default:
                    ts = new KhoiA("Toan", "Ly", "Hoa");
                    break;
            }

            ts.nhapThongTin(sc); // phương thức nhapThongTin sẽ dùng các biến có đuôi 140
            themThiSinh(ts);
        }
    }

    // hàm hiển thị
    public void hienThiDanhSach() {
        int n = dsts.size();
        for (int i = 0; i < n; i++) {
            System.out.println("Thi sinh thu " + (i + 1) + " la:");
            dsts.get(i).hienThiThongTin(); // phương thức hienThiThongTin sẽ dùng biến có đuôi 140
        }
    }

    // tìm kiếm thí sinh theo số báo danh
    public void timKiemThiSinh(int soBaoDanh140) {
        for (ThiSinh ts : dsts) {
            if (ts.getSoBD() == soBaoDanh140) {
                ts.hienThiThongTin();
            }
        }
    }
}
