/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp DAO thực hiện các thao tác truy vấn và cập nhật dữ liệu bảng Giá vé trong cơ sở dữ liệu
 */
package truyvandulieu;

import doituong.GiaVe;
import ketnoidata.database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GiaVeDAO {
    public List<GiaVe> layTatCa() {
        List<GiaVe> list = new ArrayList<>();
        String sql = "SELECT * FROM gia_ve ORDER BY ma_gia DESC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new GiaVe(
                    rs.getInt("ma_gia"),
                    rs.getString("ten_loai_ve"),
                    rs.getString("loai_ghe"),
                    rs.getString("loai_ngay"),
                    rs.getBigDecimal("don_gia")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public GiaVe timTheoId(int maGia) {
        String sql = "SELECT * FROM gia_ve WHERE ma_gia=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGia);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new GiaVe(
                        rs.getInt("ma_gia"),
                        rs.getString("ten_loai_ve"),
                        rs.getString("loai_ghe"),
                        rs.getString("loai_ngay"),
                        rs.getBigDecimal("don_gia")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean them(GiaVe gv) {
        String sql = "INSERT INTO gia_ve(ten_loai_ve, loai_ghe, loai_ngay, don_gia) VALUES(?,?,?,?)";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, gv.getTenLoaiVe());
            ps.setString(2, gv.getLoaiGhe());
            ps.setString(3, gv.getLoaiNgay());
            ps.setBigDecimal(4, gv.getDonGia());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean capNhat(GiaVe gv) {
        String sql = "UPDATE gia_ve SET ten_loai_ve=?, loai_ghe=?, loai_ngay=?, don_gia=? WHERE ma_gia=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, gv.getTenLoaiVe());
            ps.setString(2, gv.getLoaiGhe());
            ps.setString(3, gv.getLoaiNgay());
            ps.setBigDecimal(4, gv.getDonGia());
            ps.setInt(5, gv.getMaGia());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean xoa(int maGia) {
        String sql = "DELETE FROM gia_ve WHERE ma_gia=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maGia);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
