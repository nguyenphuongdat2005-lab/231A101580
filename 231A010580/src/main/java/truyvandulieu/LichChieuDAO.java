/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp DAO thực hiện các thao tác truy vấn và cập nhật dữ liệu bảng Lịch chiếu trong cơ sở dữ liệu
 */

package truyvandulieu;

import doituong.LichChieu;
import ketnoidata.database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LichChieuDAO {
    public List<LichChieu> layTatCa() {
        List<LichChieu> list = new ArrayList<>();
        String sql = "SELECT lc.*, p.ten_phim, pc.ten_phong " +
                     "FROM lich_chieu lc " +
                     "JOIN phim p ON lc.ma_phim = p.ma_phim " +
                     "JOIN phong_chieu pc ON lc.ma_phong = pc.ma_phong " +
                     "ORDER BY lc.ngay_chieu DESC, lc.gio_bat_dau ASC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                LichChieu lc = new LichChieu(
                    rs.getInt("ma_lc"),
                    rs.getInt("ma_phim"),
                    rs.getInt("ma_phong"),
                    rs.getDate("ngay_chieu"),
                    rs.getTime("gio_bat_dau"),
                    rs.getTime("gio_ket_thuc")
                );
                lc.setTenPhim(rs.getString("ten_phim"));
                lc.setTenPhong(rs.getString("ten_phong"));
                list.add(lc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean them(LichChieu lc) {
        String sql = "INSERT INTO lich_chieu(ma_phim, ma_phong, ngay_chieu, gio_bat_dau, gio_ket_thuc) VALUES(?,?,?,?,?)";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, lc.getMaPhim());
            ps.setInt(2, lc.getMaPhong());
            ps.setDate(3, lc.getNgayChieu());
            ps.setTime(4, lc.getGioBatDau());
            ps.setTime(5, lc.getGioKetThuc());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean xoa(int maLc) {
        String sql = "DELETE FROM lich_chieu WHERE ma_lc=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maLc);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
