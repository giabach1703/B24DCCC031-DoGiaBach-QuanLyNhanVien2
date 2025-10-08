package QuanLyNhanVien2;

public class NhanVienBanHang extends NhanVien implements EmailSender,Salesperson{
    public NhanVienBanHang(String name, int age) {
        super(name, age);
    }

    @Override
    public void sendEmail() {
        System.out.println(name + " đang gửi email quảng bá sản phẩm...");
    }

    @Override
    public void sell() {
        System.out.println(name + " đang bán hàng cho khách...");
    }
}
