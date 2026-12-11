import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public abstract class sach implements Ithanhtien{
    protected String masach;
    protected LocalDate ngaynhap;
    protected double dongia;
    protected int soluong;
    protected String nhaxuatban;
    protected String tinhtrang;

    protected static final DateTimeFormatter dinhdangngay = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public sach() {
    }

    public sach(String masach, LocalDate ngaynhap, double dongia,
            int soluong, String nhaxuatban, String tinhtrang) {
        this.masach = masach;
        this.ngaynhap = ngaynhap;
        this.dongia = dongia;
        this.soluong = soluong;
        this.nhaxuatban = nhaxuatban;
        this.tinhtrang = tinhtrang;
    }

    public void setMasach(String masach) {
        this.masach = masach;
    }

    public String getMasach() {
        return masach;
    }

    public void setNgaynhap(LocalDate ngaynhap) {
        if (ngaynhap.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Ngay nhap khong duoc sau ngay hien tai");
        else
            this.ngaynhap = ngaynhap;
    }

    public LocalDate getNgaynhap() {
        return ngaynhap;
    }

    public void setDongia(double dongia) {
        if (dongia <= 0)
            System.err.println("Don gia phai ≥ 0");
        else
            this.dongia = dongia;
    }

    public double getDongia() {
        return dongia;
    }

    public void setSoluong(int soluong) {
        if (soluong <= 0)
            System.err.println("So luong phai ≥ 0");
        else
            this.soluong = soluong;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setNhaxuatban(String nhaxuatban) {
        this.nhaxuatban = nhaxuatban;
    }

    public String getNhaxuatban() {
        return nhaxuatban;
    }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMasach(sc.nextLine());

        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        setNgaynhap(LocalDate.parse(sc.nextLine(), dinhdangngay));

        System.out.print("Nhap don gia: ");
        setDongia(Double.parseDouble(sc.nextLine()));

        System.out.print("Nhap so luong: ");
        setSoluong(Integer.parseInt(sc.nextLine()));

        System.out.print("Nhap nha xuat ban: ");
        setNhaxuatban(sc.nextLine());

        nhapthongtinrieng(sc);
    }

    public abstract void nhapthongtinrieng(Scanner sc);

    public void hienThiThongTin() {
        System.out.println("Ma sach: " + masach);
        System.out.println("Ngay nhap: " + ngaynhap.format(dinhdangngay));
        System.out.println("Don gia: " + dongia);
        System.out.println("So luong: " + soluong);
        System.out.println("Nha xuat ban: " + nhaxuatban);
    }
}
