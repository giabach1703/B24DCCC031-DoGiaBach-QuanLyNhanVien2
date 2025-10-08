package QuanLyNhanVien2;

public class Main {
    public static void main(String[] args) {
        NhanVienVanPhong nv1 = new NhanVienVanPhong("Lan", 24);
        NhanVienKyThuat nv2 = new NhanVienKyThuat("Bach", 20);
        NhanVienBanHang nv3 = new NhanVienBanHang("Linh", 23);

        System.out.println(nv1);
        nv1.sendEmail();
        System.out.println();

        System.out.println(nv2);
        nv2.sendEmail();
        nv2.code();
        System.out.println();

        System.out.println(nv3);
        nv3.sendEmail();
        nv3.sell();
    }
}
