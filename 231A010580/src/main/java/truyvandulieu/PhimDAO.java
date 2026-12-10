/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp DAO thực hiện các thao tác truy vấn và cập nhật dữ liệu bảng Phim trong cơ sở dữ liệu
 */
package truyvandulieu;

import doituong.Phim;
import ketnoidata.database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhimDAO {
    public List<Phim> layTatCa() {
        List<Phim> list = new ArrayList<>();
        String sql = "SELECT * FROM phim ORDER BY ma_phim DESC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Phim(
                    rs.getInt("ma_phim"),
                    rs.getString("ten_phim"),
                    rs.getString("the_loai"),
                    rs.getInt("thoi_luong"),
                    rs.getString("gioi_han_tuoi"),
                    rs.getString("mo_ta"),
                    rs.getString("trang_thai")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Phim timTheoId(int maPhim) {
        String sql = "SELECT * FROM phim WHERE ma_phim=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maPhim);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Phim(
                        rs.getInt("ma_phim"),
                        rs.getString("ten_phim"),
                        rs.getString("the_loai"),
                        rs.getInt("thoi_luong"),
                        rs.getString("gioi_han_tuoi"),
                        rs.getString("mo_ta"),
                        rs.getString("trang_thai")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean them(Phim p) {
        String sql = "INSERT INTO phim(ten_phim, the_loai, thoi_luong, gioi_han_tuoi, mo_ta, trang_thai) VALUES(?,?,?,?,?,?)";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getTenPhim());
            ps.setString(2, p.getTheLoai());
            ps.setInt(3, p.getThoiLuong());
            ps.setString(4, p.getGioiHanTuoi());
            ps.setString(5, p.getMoTa());
            ps.setString(6, p.getTrangThai());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean capNhat(Phim p) {
        String sql = "UPDATE phim SET ten_phim=?, the_loai=?, thoi_luong=?, gioi_han_tuoi=?, mo_ta=?, trang_thai=? WHERE ma_phim=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getTenPhim());
            ps.setString(2, p.getTheLoai());
            ps.setInt(3, p.getThoiLuong());
            ps.setString(4, p.getGioiHanTuoi());
            ps.setString(5, p.getMoTa());
            ps.setString(6, p.getTrangThai());
            ps.setInt(7, p.getMaPhim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean xoa(int maPhim) {
        String sql = "DELETE FROM phim WHERE ma_phim=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maPhim);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
