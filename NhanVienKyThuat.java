package QuanLyNhanVien2;

public class NhanVienKyThuat extends NhanVien implements EmailSender,Programmer{
    public NhanVienKyThuat(String name, int age) {
        super(name, age);
    }

    @Override
    public void sendEmail() {
        System.out.println(name + " đang gửi email cho khách hàng...");
    }

    @Override
    public void code() {
        System.out.println(name + " đang lập trình tính năng mới...");
    }
}
