/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Cung cấp các giao diện hỗ trợ và tiện ích hiển thị bổ sung cho ứng dụng Desktop
 */

package Desktop_QuanLyBanVeXemPhim;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import java.text.NumberFormat;
import java.util.Locale;

public final class GiaoDienHoTro {
    public static final Color NEN_TRANG = Color.WHITE;
    public static final Color NEN_NHE = new Color(248, 250, 252);
    public static final Color NEN_NUT = new Color(241, 245, 249);
    public static final Color VIEN_XAM = new Color(203, 213, 225);
    public static final Color CHU_DEN = new Color(15, 23, 42);
    public static final Color CHU_XAM = new Color(71, 85, 105);

    public static final Color MAU_TRONG_THUONG = new Color(21, 128, 61);
    public static final Color MAU_TRONG_VIP = new Color(180, 83, 9);
    public static final Color MAU_DA_DAT = new Color(109, 40, 217);
    public static final Color MAU_DA_BAN = new Color(185, 28, 28);
    public static final Color MAU_DANG_CHON = new Color(29, 78, 216);
    public static final Color MAU_BAO_TRI = new Color(100, 116, 139);

    public static final String TEN_RAP = "RẠP CHIẾU PHIM";

    private GiaoDienHoTro() {
    }

    public static class TaiKhoanInfo {
        public final int maTK;
        public final String tenDangNhap;
        public final String hoTen;
        public final String vaiTro;
        public final boolean trangThai;

        public TaiKhoanInfo(int maTK, String tenDangNhap, String hoTen, String vaiTro, boolean trangThai) {
            this.maTK = maTK;
            this.tenDangNhap = tenDangNhap;
            this.hoTen = hoTen;
            this.vaiTro = vaiTro;
            this.trangThai = trangThai;
        }

        public boolean duocBanVe() {
            return trangThai && (vaiTro != null && !vaiTro.isBlank());
        }
    }

    public static class PhimInfo {
        public final String maPhim;
        public final String tenPhim;
        public final String theLoai;
        public final int thoiLuong;
        public final String daoDien;
        public final String ngayKhoiChieu;
        public final String phanLoaiDoTuoi;
        public final String trangThai;
        public final String moTa;

        public PhimInfo(String maPhim, String tenPhim, String theLoai, int thoiLuong, String daoDien,
                        String ngayKhoiChieu, String phanLoaiDoTuoi, String trangThai, String moTa) {
            this.maPhim = maPhim;
            this.tenPhim = tenPhim;
            this.theLoai = theLoai;
            this.thoiLuong = thoiLuong;
            this.daoDien = daoDien;
            this.ngayKhoiChieu = chuanHoaNgay(ngayKhoiChieu);
            this.phanLoaiDoTuoi = phanLoaiDoTuoi;
            this.trangThai = trangThai;
            this.moTa = moTa;
        }
    }

    public static class SuatChieuInfo {
        public final String maLichChieu;
        public final String maPhim;
        public final String tenPhim;
        public final String maPhong;
        public final String tenPhong;
        public final String ngayChieu;
        public final String gioBatDau;
        public final String gioKetThuc;
        public final long giaThuong;
        public final long giaVip;
        public final String trangThai;

        public SuatChieuInfo(String maLichChieu, String maPhim, String tenPhim, String maPhong, String tenPhong,
                             String ngayChieu, String gioBatDau, String gioKetThuc,
                             long giaThuong, long giaVip, String trangThai) {
            this.maLichChieu = maLichChieu;
            this.maPhim = maPhim;
            this.tenPhim = tenPhim;
            this.maPhong = maPhong;
            this.tenPhong = tenPhong;
            this.ngayChieu = chuanHoaNgay(ngayChieu);
            this.gioBatDau = chuanHoaGio(gioBatDau);
            this.gioKetThuc = chuanHoaGio(gioKetThuc);
            this.giaThuong = giaThuong;
            this.giaVip = giaVip;
            this.trangThai = trangThai;
        }

        @Override
        public String toString() {
            return maLichChieu + " | " + ngayChieu + " " + gioBatDau + "-" + gioKetThuc + " (" + maPhong + ")";
        }
    }

    public static class KhachHangInfo {
        public final String maKH;
        public final String hoTen;
        public final String soDienThoai;

        public KhachHangInfo(String maKH, String hoTen, String soDienThoai) {
            this.maKH = maKH;
            this.hoTen = hoTen;
            this.soDienThoai = soDienThoai;
        }

        @Override
        public String toString() {
            return maKH + " - " + hoTen + " (" + soDienThoai + ")";
        }
    }

    public static class HoaDonVeInfo {
        public final String maVe;
        public final String tenRap;
        public final String tenPhim;
        public final String ngayChieu;
        public final String gioChieu;
        public final String tenPhong;
        public final String danhSachGhe;
        public final String tenKhachHang;
        public final String sdtKhachHang;
        public final String tenNhanVien;
        public final String ngayBan;
        public final long tongTien;
        public final String trangThai;

        public HoaDonVeInfo(String maVe, String tenRap, String tenPhim, String ngayChieu, String gioChieu,
                            String tenPhong, String danhSachGhe, String tenKhachHang, String sdtKhachHang,
                            String tenNhanVien, String ngayBan, long tongTien, String trangThai) {
            this.maVe = maVe;
            this.tenRap = tenRap;
            this.tenPhim = tenPhim;
            this.ngayChieu = ngayChieu;
            this.gioChieu = gioChieu;
            this.tenPhong = tenPhong;
            this.danhSachGhe = danhSachGhe;
            this.tenKhachHang = tenKhachHang;
            this.sdtKhachHang = sdtKhachHang;
            this.tenNhanVien = tenNhanVien;
            this.ngayBan = ngayBan;
            this.tongTien = tongTien;
            this.trangThai = trangThai;
        }
    }

    public static String chuanHoaNgay(String raw) {
        if (raw == null) {
            return "";
        }
        String s = raw.trim();
        return s.length() >= 10 ? s.substring(0, 10) : s;
    }

    public static String chuanHoaGio(String raw) {
        if (raw == null) {
            return "";
        }
        String s = raw.trim();
        return s.length() >= 5 ? s.substring(0, 5) : s;
    }

    public static String dinhDangTien(long soTien) {
        return NumberFormat.getInstance(Locale.of("vi", "VN")).format(soTien) + " đ";
    }

    public static void cauHinhOnhap(JTextField field) {
        field.setBackground(NEN_TRANG);
        field.setForeground(CHU_DEN);
        field.setCaretColor(CHU_DEN);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    }

    public static void cauHinhBang(JTable table) {
        table.setBackground(NEN_TRANG);
        table.setForeground(CHU_DEN);
        table.setGridColor(VIEN_XAM);
        table.setRowHeight(24);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.getTableHeader().setBackground(NEN_NUT);
        table.getTableHeader().setForeground(CHU_DEN);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.setAutoCreateRowSorter(true);
    }

    public static JLabel taoLabel(String text, Color mauChu, boolean dam) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(mauChu);
        lbl.setFont(new Font("Segoe UI", dam ? Font.BOLD : Font.PLAIN, 12));
        return lbl;
    }

    public static JButton taoNut(String text, Color nen, Color chu) {
        JButton btn = new JButton(text);
        btn.setBackground(nen);
        btn.setForeground(chu);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(VIEN_XAM),
                new EmptyBorder(5, 10, 5, 10)
        ));
        return btn;
    }
}
