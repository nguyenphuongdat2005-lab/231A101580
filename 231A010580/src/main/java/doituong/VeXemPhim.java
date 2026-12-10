/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp thực thể (Model) biểu diễn thông tin đối tượng Vé xem phim trong hệ thống
 */

package doituong;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class VeXemPhim {
    private int maVe;
    private int maLc;
    private int maGhe;
    private Integer maKh;
    private int maGia;
    private int maTk;
    private BigDecimal giaThanhToan;
    private Timestamp ngayDat;
    private String trangThai;

    // Thuộc tính phụ trợ hiển thị
    private String tenPhim;
    private String tenPhong;
    private String maSoGhe;
    private String tenKhachHang;

    public VeXemPhim() {}

    public int getMaVe() { return maVe; }
    public void setMaVe(int maVe) { this.maVe = maVe; }

    public int getMaLc() { return maLc; }
    public void setMaLc(int maLc) { this.maLc = maLc; }

    public int getMaGhe() { return maGhe; }
    public void setMaGhe(int maGhe) { this.maGhe = maGhe; }

    public Integer getMaKh() { return maKh; }
    public void setMaKh(Integer maKh) { this.maKh = maKh; }

    public int getMaGia() { return maGia; }
    public void setMaGia(int maGia) { this.maGia = maGia; }

    public int getMaTk() { return maTk; }
    public void setMaTk(int maTk) { this.maTk = maTk; }

    public BigDecimal getGiaThanhToan() { return giaThanhToan; }
    public void setGiaThanhToan(BigDecimal giaThanhToan) { this.giaThanhToan = giaThanhToan; }

    public Timestamp getNgayDat() { return ngayDat; }
    public void setNgayDat(Timestamp ngayDat) { this.ngayDat = ngayDat; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public String getTenPhim() { return tenPhim; }
    public void setTenPhim(String tenPhim) { this.tenPhim = tenPhim; }

    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }

    public String getMaSoGhe() { return maSoGhe; }
    public void setMaSoGhe(String maSoGhe) { this.maSoGhe = maSoGhe; }

    public String getTenKhachHang() { return tenKhachHang; }
    public void setTenKhachHang(String tenKhachHang) { this.tenKhachHang = tenKhachHang; }
}
