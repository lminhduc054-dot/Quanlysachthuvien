import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public abstract class sach {
    protected String masach;
    protected LocalDate ngaynhap;
    protected double dongia;
    protected int soluong;
    protected String nhaxuatban;

    protected static final DateTimeFormatter dinhdangngay = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public sach() {
    }

    public sach(String masach, LocalDate ngaynhap, double dongia,
            int soluong, String nhaxuatban) {
        this.masach = masach;
        this.ngaynhap = ngaynhap;
        this.dongia = dongia;
        this.soluong = soluong;
        this.nhaxuatban = nhaxuatban;
    }

    public String getMasach() {
        return masach;
    }

    public void setMasach(String masach) {
        this.masach = masach;
    }

    public LocalDate getNgaynhap() {
        return ngaynhap;
    }

    public void setNgaynhap(LocalDate ngaynhap) {
        this.ngaynhap = ngaynhap;
    }

    public double getDongia() {
        return dongia;
    }

    public void setDongia(double dongia) {
        this.dongia = dongia;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }

    public String getNhaxuatban() {
        return nhaxuatban;
    }

    public void setNhaxuatban(String nhaxuatban) {
        this.nhaxuatban = nhaxuatban;
    }

    public abstract void nhapthongtinrieng(Scanner sc);

    public void nhapThongTinChung(Scanner sc) {
        sc.nextLine();
        System.out.print("Nhap ma sach: ");
        setMasach(sc.nextLine());

        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        setNgaynhap(LocalDate.parse(sc.nextLine(), dinhdangngay));

        System.out.print("Nhap don gia: ");
        setDongia(sc.nextDouble());

        System.out.print("Nhap so luong: ");
        setSoluong(sc.nextInt());

        System.out.print("Nhap nha xuat ban: ");
        setNhaxuatban(sc.nextLine());
        sc.nextLine();
        nhapthongtinrieng(sc);
    }

    public void hienThiThongTin() {
        System.out.println("Ma sach: " + masach);
        System.out.println("Ngay nhap: " + ngaynhap.format(dinhdangngay));
        System.out.println("Don gia: " + dongia);
        System.out.println("So luong: " + soluong);
        System.out.println("Nha xuat ban: " + nhaxuatban);
    }

    public abstract double tinhThanhTien();
}
