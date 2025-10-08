package QuanLyNhanVien2;

public class NhanVien {
    protected String name;
    protected int age;

    public NhanVien(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Tên: " + name + " | Tuổi: " + age;
    }
}
