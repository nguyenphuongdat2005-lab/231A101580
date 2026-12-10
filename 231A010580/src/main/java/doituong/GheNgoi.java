/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp thực thể (Model) biểu diễn thông tin đối tượng Ghế ngồi trong hệ thống
 */

package doituong;

public class GheNgoi {
    private int maGhe;
    private int maPhong;
    private String maSoGhe;
    private String loaiGhe;
    private String trangThai;

    public GheNgoi() {}

    public GheNgoi(int maGhe, int maPhong, String maSoGhe, String loaiGhe, String trangThai) {
        this.maGhe = maGhe;
        this.maPhong = maPhong;
        this.maSoGhe = maSoGhe;
        this.loaiGhe = loaiGhe;
        this.trangThai = trangThai;
    }

    public int getMaGhe() { return maGhe; }
    public void setMaGhe(int maGhe) { this.maGhe = maGhe; }

    public int getMaPhong() { return maPhong; }
    public void setMaPhong(int maPhong) { this.maPhong = maPhong; }

    public String getMaSoGhe() { return maSoGhe; }
    public void setMaSoGhe(String maSoGhe) { this.maSoGhe = maSoGhe; }

    public String getLoaiGhe() { return loaiGhe; }
    public void setLoaiGhe(String loaiGhe) { this.loaiGhe = loaiGhe; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public int getSoGhe() {
        if (maSoGhe == null || maSoGhe.isBlank()) {
            return maGhe;
        }
        String digits = maSoGhe.replaceAll("\\D+", "");
        if (digits.isEmpty()) {
            return maGhe;
        }
        try {
            return Integer.parseInt(digits);
        } catch (NumberFormatException e) {
            return maGhe;
        }
    }

    public String getViTriHienThi() {
        return maSoGhe;
    }
}
