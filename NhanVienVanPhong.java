package QuanLyNhanVien2;

public class NhanVienVanPhong extends NhanVien implements EmailSender{
    public NhanVienVanPhong(String name, int age) {
        super(name, age);
    }

    @Override
    public void sendEmail() {
        System.out.println(name + " đang gửi email cho đối tác...");
    }
}
