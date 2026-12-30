import java.util.ArrayList;
import java.io.*;
import java.time.LocalDate;
import java.util.Scanner;

public class DSSach {
    private ArrayList<sach> ds;

    public DSSach() {
        ds = new ArrayList<>();
    }

    public void themSach(sach s) {
        ds.add(s);
    }

    public void hienThiDanhSach() {
        if (ds.isEmpty())
            System.out.println("Danh sach rong!");
        else
            for (int i = 0; i < ds.size(); i++)
                ds.get(i).hienThiThongTin();
    }

 public sach timSach(String masach) {
    for (sach s : ds) 
        if (s.getMasach().equalsIgnoreCase(masach)) 
            return s;
    return null;
}
    public boolean xoaSach(String masach) {
        sach s = timSach(masach);
        if (s == null)
            return false;
        ds.remove(s);
        return true;
    }

    public boolean capNhatSach(String masach, Scanner sc) {
        sach s = timSach(masach);

        if (s == null)
            return false;

        s.nhapthongtin(sc);
        return true;
    }

    public double tongThanhTien() {
        double tong = 0;

        for (sach s : ds) {
            tong += s.tinhthanhtien();
        }

        return tong;
    }

    public double tongTienSachGiaoKhoa() {
        double tong = 0;
        for (int i = 0; i < ds.size(); i++)
            if (ds.get(i) instanceof sachgiaokhoa)
                tong += ds.get(i).tinhthanhtien();
        return tong;
    }

    public double tongTienSachThamKhao() {
        double tong = 0;
        for (int i = 0; i < ds.size(); i++)
            if (ds.get(i) instanceof sachthamkhao)
                tong += ds.get(i).tinhthanhtien();

        return tong;
    }

    public double trungBinhDonGiaSachThamKhao() {
        double tong = 0;
        int dem = 0;
        for (sach s : ds)
            if (s instanceof sachthamkhao) {
                tong += s.getDongia();
                dem++;
            }
        if (dem == 0)
            return 0;
        return tong / dem;
    }

    public void lietKeSachGiaoKhoa(String nhaxuatban) {
        for (int i = 0; i < ds.size(); i++)
            if (ds.get(i) instanceof sachgiaokhoa && ds.get(i).getNhaxuatban().equalsIgnoreCase(nhaxuatban))
                ds.get(i).hienThiThongTin();
    }

    public void ghiFile(String tenFile) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile));

        for (sach s : ds) {
            if (s instanceof sachgiaokhoa) {
                sachgiaokhoa sgk = (sachgiaokhoa) s;

                bw.write("SGK;"
                        + sgk.getMasach() + ";"
                        + sgk.getNgaynhap() + ";"
                        + sgk.getDongia() + ";"
                        + sgk.getSoluong() + ";"
                        + sgk.getNhaxuatban() + ";"
                        + sgk.gettinhtrang());
            } else if (s instanceof sachthamkhao) {
                sachthamkhao stk = (sachthamkhao) s;

                bw.write("STK;"
                        + stk.getMasach() + ";"
                        + stk.getNgaynhap() + ";"
                        + stk.getDongia() + ";"
                        + stk.getSoluong() + ";"
                        + stk.getNhaxuatban() + ";"
                        + stk.getthue());
            }

            bw.newLine();
        }

        bw.close();
    }

    public void docFile(String tenFile) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(tenFile));

        ds.clear();

        String line;

        while ((line = br.readLine()) != null) {
            String[] a = line.split(";");

            if (a[0].equals("SGK")) {
                sachgiaokhoa sgk = new sachgiaokhoa();

                sgk.setMasach(a[1]);
                sgk.setNgaynhap(LocalDate.parse(a[2]));
                sgk.setDongia(Double.parseDouble(a[3]));
                sgk.setSoluong(Integer.parseInt(a[4]));
                sgk.setNhaxuatban(a[5]);
                sgk.settinhtrang(a[6]);

                ds.add(sgk);
            } else if (a[0].equals("STK")) {
                sachthamkhao stk = new sachthamkhao();

                stk.setMasach(a[1]);
                stk.setNgaynhap(LocalDate.parse(a[2]));
                stk.setDongia(Double.parseDouble(a[3]));
                stk.setSoluong(Integer.parseInt(a[4]));
                stk.setNhaxuatban(a[5]);
                stk.setthue(Double.parseDouble(a[6]));

                ds.add(stk);
            }
        }

        br.close();
    }
}