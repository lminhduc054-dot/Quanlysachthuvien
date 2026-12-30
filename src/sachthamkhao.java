import java.util.Scanner;

public class sachthamkhao extends sach {
    private double thue;

    public sachthamkhao() {
        super();
    }

    public void setthue(double thue) {
        if (thue < 0)
            System.err.println("Thue phai ≥ 0");
        else
            this.thue = thue;
    }

    public double getthue() {
        return thue;
    }

    @Override
    public void nhapthongtin(Scanner sc) {
        super.nhapthongtin(sc);
        System.out.println("Nhap thue: ");
        setthue(Double.parseDouble(sc.nextLine()));
    }

    @Override
    public double tinhthanhtien() {
        return soluong * dongia + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("\n Sach tham khao:  ");
        super.hienThiThongTin();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: \n" + tinhthanhtien());
        System.out.println("\n");
    }
}
