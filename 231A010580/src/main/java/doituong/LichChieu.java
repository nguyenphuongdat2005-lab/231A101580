/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp thực thể (Model) biểu diễn thông tin đối tượng Lịch chiếu trong hệ thống
 */

package doituong;

import java.sql.Date;
import java.sql.Time;

public class LichChieu {
    private int maLc;
    private int maPhim;
    private int maPhong;
    private Date ngayChieu;
    private Time gioBatDau;
    private Time gioKetThuc;

    // Thuộc tính phụ trợ phục vụ hiển thị JOIN
    private String tenPhim;
    private String tenPhong;

    public LichChieu() {}

    public LichChieu(int maLc, int maPhim, int maPhong, Date ngayChieu, Time gioBatDau, Time gioKetThuc) {
        this.maLc = maLc;
        this.maPhim = maPhim;
        this.maPhong = maPhong;
        this.ngayChieu = ngayChieu;
        this.gioBatDau = gioBatDau;
        this.gioKetThuc = gioKetThuc;
    }

    public int getMaLc() { return maLc; }
    public void setMaLc(int maLc) { this.maLc = maLc; }

    public int getMaPhim() { return maPhim; }
    public void setMaPhim(int maPhim) { this.maPhim = maPhim; }

    public int getMaPhong() { return maPhong; }
    public void setMaPhong(int maPhong) { this.maPhong = maPhong; }

    public Date getNgayChieu() { return ngayChieu; }
    public void setNgayChieu(Date ngayChieu) { this.ngayChieu = ngayChieu; }

    public Time getGioBatDau() { return gioBatDau; }
    public void setGioBatDau(Time gioBatDau) { this.gioBatDau = gioBatDau; }

    public Time getGioKetThuc() { return gioKetThuc; }
    public void setGioKetThuc(Time gioKetThuc) { this.gioKetThuc = gioKetThuc; }

    public String getTenPhim() { return tenPhim; }
    public void setTenPhim(String tenPhim) { this.tenPhim = tenPhim; }

    public String getTenPhong() { return tenPhong; }
    public void setTenPhong(String tenPhong) { this.tenPhong = tenPhong; }
}
