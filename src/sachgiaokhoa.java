import java.util.Scanner;

public class sachgiaokhoa extends sach {
    private String tinhtrang;

    public sachgiaokhoa() {
        super();
    }

    public void settinhtrang(String tinhtrang) {
        this.tinhtrang = tinhtrang;
    }

    public String gettinhtrang() {
        return tinhtrang;
    }

    @Override
    public void nhapthongtinrieng(Scanner sc) {

        while (true) {
            System.out.print("Nhap tinh trang (moi/cu): ");
            settinhtrang(sc.nextLine());

            if (tinhtrang.equalsIgnoreCase("moi") || tinhtrang.equalsIgnoreCase("cu"))
                break;
            System.out.println("Tinh trang chi chap nhan moi hoac cu!");
        }
    }

    public void nhap(Scanner sc) {
        nhapThongTinChung(sc);
    }

    @Override
    public double tinhThanhTien() {
        if (tinhtrang.equalsIgnoreCase("moi"))
            return soluong * dongia;
        return soluong * dongia * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("\nSach giao khoa");
        super.hienThiThongTin();
        System.out.println("Tinh trang: " + tinhtrang);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
