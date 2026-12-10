/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp DAO thực hiện các thao tác truy vấn và cập nhật dữ liệu bảng Vé xem phim trong cơ sở dữ liệu
 */
package truyvandulieu;

import doituong.VeXemPhim;
import ketnoidata.database;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class VeXemPhimDAO {

    public List<VeXemPhim> layTatCa() {
        List<VeXemPhim> list = new ArrayList<>();
        String sql = "SELECT v.MaVe, v.MaLichChieu, v.MaGhe, v.MaKH, v.MaNV, v.GiaVe, v.NgayBan, v.TrangThai, " +
                     "p.TenPhim, pc.TenPhong, (g.HangGhe + CAST(g.SoGhe AS VARCHAR(10))) AS ViTriGhe, kh.HoTen AS TenKH " +
                     "FROM VeXemPhim v " +
                     "JOIN LichChieu lc ON v.MaLichChieu = lc.MaLichChieu " +
                     "JOIN Phim p ON lc.MaPhim = p.MaPhim " +
                     "JOIN PhongChieu pc ON lc.MaPhong = pc.MaPhong " +
                     "JOIN GheNgoi g ON v.MaGhe = g.MaGhe " +
                     "LEFT JOIN KhachHang kh ON v.MaKH = kh.MaKH " +
                     "ORDER BY v.NgayBan DESC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                VeXemPhim v = new VeXemPhim();
                v.setGiaThanhToan(rs.getBigDecimal("GiaVe"));
                v.setNgayDat(rs.getTimestamp("NgayBan"));
                v.setTrangThai(rs.getString("TrangThai"));
                v.setTenPhim(rs.getString("TenPhim"));
                v.setTenPhong(rs.getString("TenPhong"));
                v.setMaSoGhe(rs.getString("ViTriGhe"));
                v.setTenKhachHang(rs.getString("TenKH"));
                list.add(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<VeXemPhim> layTheoMaLichChieu(String maLichChieu) {
        List<VeXemPhim> list = new ArrayList<>();
        String sql = "SELECT v.MaVe, v.MaLichChieu, v.MaGhe, v.GiaVe, v.NgayBan, v.TrangThai, " +
                     "(g.HangGhe + CAST(g.SoGhe AS VARCHAR(10))) AS ViTriGhe " +
                     "FROM VeXemPhim v " +
                     "JOIN GheNgoi g ON v.MaGhe = g.MaGhe " +
                     "WHERE v.MaLichChieu = ?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLichChieu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    VeXemPhim v = new VeXemPhim();
                    v.setGiaThanhToan(rs.getBigDecimal("GiaVe"));
                    v.setNgayDat(rs.getTimestamp("NgayBan"));
                    v.setTrangThai(rs.getString("TrangThai"));
                    v.setMaSoGhe(rs.getString("ViTriGhe"));
                    list.add(v);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean datVe(VeXemPhim ve) {
        if (ve == null) {
            return false;
        }
        String maVe = "VE" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
        String maLichChieu = "LC003";
        String maGhe = ve.getMaSoGhe() != null ? ve.getMaSoGhe().trim().toUpperCase() : "P01-A1";
        if (!maGhe.startsWith("P")) {
            maGhe = "P01-" + maGhe;
        }
        String maKH = "KH001";
        int maNV = 2;
        BigDecimal giaVe = ve.getGiaThanhToan() != null ? ve.getGiaThanhToan() : BigDecimal.valueOf(90000);
        String trangThai = ve.getTrangThai() != null ? ve.getTrangThai() : "DA_BAN";

        String sql = "INSERT INTO VeXemPhim(MaVe, MaLichChieu, MaGhe, MaKH, MaNV, GiaVe, NgayBan, TrangThai) " +
                     "VALUES(?, ?, ?, ?, ?, ?, GETDATE(), ?)";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maVe);
            ps.setString(2, maLichChieu);
            ps.setString(3, maGhe);
            ps.setString(4, maKH);
            ps.setInt(5, maNV);
            ps.setBigDecimal(6, giaVe);
            ps.setString(7, trangThai);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean huyVe(String maVe) {
        String sql = "UPDATE VeXemPhim SET TrangThai = 'DA_HUY' WHERE MaVe = ?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maVe);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean huyVe(int maVe) {
        return huyVe(String.valueOf(maVe));
    }
}
