/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp thực thể (Model) biểu diễn thông tin đối tượng Phòng chiếu trong hệ thống
 */

package doituong;

public class PhongChieu {
    private int maPhong;
    private String tenPhong;
    private int soHang;
    private int soCot;
    private String trangThai;

    public PhongChieu() {}

    public PhongChieu(int maPhong, String tenPhong, int soHang, int soCot, String trangThai) {
        this.maPhong = maPhong;
        this.tenPhong = tenPhong;
        this.soHang = soHang;
        this.soCot = soCot;
        this.trangThai = trangThai;
    }

    public int getMaPhong() { return maPhong; }
    public void setMaPhong(int maPhong) { this.maPhong = maPhong; }

    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }

    public int getSoHang() { return soHang; }
    public void setSoHang(int soHang) { this.soHang = soHang; }

    public int getSoCot() { return soCot; }
    public void setSoCot(int soCot) { this.soCot = soCot; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
