/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp DAO thực hiện các thao tác truy vấn và cập nhật dữ liệu bảng Phòng chiếu trong cơ sở dữ liệu
 */

package truyvandulieu;

import doituong.PhongChieu;
import ketnoidata.database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhongChieuDAO {
    public List<PhongChieu> layTatCa() {
        List<PhongChieu> list = new ArrayList<>();
        String sql = "SELECT * FROM phong_chieu ORDER BY ma_phong DESC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new PhongChieu(
                    rs.getInt("ma_phong"),
                    rs.getString("ten_phong"),
                    rs.getInt("so_hang"),
                    rs.getInt("so_cot"),
                    rs.getString("trang_thai")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean them(PhongChieu pc) {
        String sql = "INSERT INTO phong_chieu(ten_phong, so_hang, so_cot, trang_thai) VALUES(?,?,?,?)";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pc.getTenPhong());
            ps.setInt(2, pc.getSoHang());
            ps.setInt(3, pc.getSoCot());
            ps.setString(4, pc.getTrangThai());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean capNhat(PhongChieu pc) {
        String sql = "UPDATE phong_chieu SET ten_phong=?, so_hang=?, so_cot=?, trang_thai=? WHERE ma_phong=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pc.getTenPhong());
            ps.setInt(2, pc.getSoHang());
            ps.setInt(3, pc.getSoCot());
            ps.setString(4, pc.getTrangThai());
            ps.setInt(5, pc.getMaPhong());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean xoa(int maPhong) {
        String sql = "DELETE FROM phong_chieu WHERE ma_phong=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maPhong);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
