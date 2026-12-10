import java.util.Scanner;

public class sachthamkhao extends sach {
    private double thue;

    public sachthamkhao() {
        super();
    }
    
    public void setthue(double thue) {
        this.thue = thue;
    }

    public double getthue() {
        return thue;
    }

    @Override
    public void nhapthongtinrieng(Scanner sc) {
        System.out.print("Nhap thue: ");
        setthue(sc.nextDouble());
    }

    public void nhap(Scanner sc) {
        nhapThongTinChung(sc);
    }

    @Override
    public double tinhThanhTien() {
        return soluong * dongia + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("\n Sach tham khao:  ");
        super.hienThiThongTin();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
