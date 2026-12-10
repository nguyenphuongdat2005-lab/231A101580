/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp thực thể (Model) biểu diễn thông tin đối tượng Giá vé trong hệ thống
 */
package doituong;

import java.math.BigDecimal;

public class GiaVe {
    private int maGia;
    private String tenLoaiVe;
    private String loaiGhe;
    private String loaiNgay;
    private BigDecimal donGia;

    public GiaVe() {}

    public GiaVe(int maGia, String tenLoaiVe, String loaiGhe, String loaiNgay, BigDecimal donGia) {
        this.maGia = maGia;
        this.tenLoaiVe = tenLoaiVe;
        this.loaiGhe = loaiGhe;
        this.loaiNgay = loaiNgay;
        this.donGia = donGia;
    }

    public int getMaGia() { return maGia; }
    public void setMaGia(int maGia) { this.maGia = maGia; }

    public String getTenLoaiVe() { return tenLoaiVe; }
    public void setTenLoaiVe(String tenLoaiVe) { this.tenLoaiVe = tenLoaiVe; }

    public String getLoaiGhe() { return loaiGhe; }
    public void setLoaiGhe(String loaiGhe) { this.loaiGhe = loaiGhe; }

    public String getLoaiNgay() { return loaiNgay; }
    public void setLoaiNgay(String loaiNgay) { this.loaiNgay = loaiNgay; }

    public BigDecimal getDonGia() { return donGia; }
    public void setDonGia(BigDecimal donGia) { this.donGia = donGia; }
}
