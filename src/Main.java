import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon;
        do {
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach");
            System.out.println("4. Tim sach theo ma");
            System.out.println("5. Xoa sach theo ma");
            System.out.println("6. Cap nhat sach");
            System.out.println("7. Thong ke tong tien");
            System.out.println("8. Tinh trung binh don gia sach tham khao");
            System.out.println("9. Liet ke sach giao khoa theo nha xuat ban");
            System.out.println("10. Ghi file");
            System.out.println("11. Doc file");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine());

                switch (chon) {
                    case 1: {
                        System.out.println("Nhap so luong sach can them");
                        int n = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < n; i++) {
                            sachgiaokhoa sgk = new sachgiaokhoa();
                            sgk.nhapthongtin(sc);
                            ds.themSach(sgk);
                        }
                        break;
                    }

                    case 2: {
                        System.out.println("Nhap so luong sach can them");
                        int n = sc.nextInt();
                        for (int i = 0; i < n; i++) {
                            sachthamkhao stk = new sachthamkhao();
                            stk.nhapthongtin(sc);
                            ds.themSach(stk);
                        }
                        break;
                    }

                    case 3:
                        ds.hienThiDanhSach();
                        break;
                    case 4: {
                        System.out.print("Nhap ma sach can tim: ");
                        String ma = sc.nextLine();
                        sach s = ds.timSach(ma);

                        if (s != null)
                            s.hienThiThongTin();
                        else
                            System.out.println("Khong tim thay sach!");
                        break;
                    }

                    case 5: {
                        System.out.print("Nhap ma sach can xoa: ");
                        String ma = sc.nextLine();
                        if (ds.xoaSach(ma))
                            System.out.println("Xoa thanh cong!");
                        else
                            System.out.println("Khong tim thay sach!");
                        break;
                    }

                    case 6: {
                        System.out.print("Nhap ma sach can cap nhat: ");
                        String ma = sc.nextLine();

                        if (ds.capNhatSach(ma, sc))
                            System.out.println("Cap nhat thanh cong!");
                        else
                            System.out.println("Khong tim thay sach!");
                        break;
                    }

                    case 7:
                        System.out.println("Tong tien sach giao khoa: "
                                + ds.tongTienSachGiaoKhoa());

                        System.out.println("Tong tien sach tham khao: "
                                + ds.tongTienSachThamKhao());

                        System.out.println("Tong tien tat ca sach: "
                                + ds.tongThanhTien());
                        break;

                    case 8:
                        System.out.println("Trung binh don gia sach tham khao: "
                                + ds.trungBinhDonGiaSachThamKhao());
                        break;

                    case 9: {
                        System.out.print("Nhap nha xuat ban: ");
                        String nxb = sc.nextLine();
                        ds.lietKeSachGiaoKhoa(nxb);
                        break;
                    }

                    case 10:
                        ds.ghiFile("SACH.TXT");
                        System.out.println("Ghi file thanh cong!");
                        break;

                    case 11:
                        ds.docFile("SACH.TXT");
                        System.out.println("Doc file thanh cong!");
                        break;

                    case 0:
                        System.out.println("Ket thuc chuong trinh!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
                chon = -1;
            } catch (IllegalArgumentException e) {
                System.out.println("Loi du lieu: " + e.getMessage());
                chon = -1;
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
                chon = -1;
            }

        } while (chon != 0);

        sc.close();
    }
}