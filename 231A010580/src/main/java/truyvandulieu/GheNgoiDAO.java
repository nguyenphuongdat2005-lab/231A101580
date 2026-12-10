/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp DAO thực hiện các thao tác truy vấn và cập nhật dữ liệu bảng Ghế ngồi trong cơ sở dữ liệu
 */

package truyvandulieu;

import doituong.GheNgoi;
import ketnoidata.database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GheNgoiDAO {

    public List<GheNgoi> layTheoPhong(String maPhong) {
        List<GheNgoi> list = new ArrayList<>();
        String sql = "SELECT MaGhe, MaPhong, HangGhe, SoGhe, LoaiGhe, TrangThaiHoatDong " +
                     "FROM GheNgoi WHERE MaPhong = ? ORDER BY HangGhe ASC, SoGhe ASC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String hang = rs.getString("HangGhe");
                    int so = rs.getInt("SoGhe");
                    boolean hoatDong = rs.getBoolean("TrangThaiHoatDong");

                    GheNgoi g = new GheNgoi();
                    g.setMaSoGhe(hang + so);
                    g.setLoaiGhe(rs.getString("LoaiGhe"));
                    g.setTrangThai(hoatDong ? "TRONG" : "BAO_TRI");
                    list.add(g);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<GheNgoi> layTheoPhong(int maPhong) {
        return layTheoPhong("P" + String.format("%02d", maPhong));
    }

    public List<GheNgoi> getByPhong(String maPhong) {
        return layTheoPhong(maPhong);
    }

    public List<GheNgoi> getByPhong(int maPhong) {
        return layTheoPhong(maPhong);
    }

    public boolean them(GheNgoi g) {
        if (g == null) {
            return false;
        }
        String viTri = g.getMaSoGhe() != null ? g.getMaSoGhe().trim().toUpperCase() : "";
        String hangGhe = viTri.replaceAll("\\d+", "");
        int soGhe = g.getSoGhe();
        String maPhong = "P01";
        String maGhe = maPhong + "-" + hangGhe + soGhe;
        boolean hoatDong = !"BAO_TRI".equalsIgnoreCase(g.getTrangThai());

        String sql = "INSERT INTO GheNgoi(MaGhe, MaPhong, HangGhe, SoGhe, LoaiGhe, TrangThaiHoatDong) " +
                     "VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maGhe);
            ps.setString(2, maPhong);
            ps.setString(3, hangGhe.isEmpty() ? "A" : hangGhe);
            ps.setInt(4, soGhe);
            ps.setString(5, g.getLoaiGhe() != null ? g.getLoaiGhe() : "THUONG");
            ps.setBoolean(6, hoatDong);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean capNhatTrangThai(String maGhe, String loaiGhe, boolean hoatDong) {
        String sql = "UPDATE GheNgoi SET LoaiGhe = ?, TrangThaiHoatDong = ? WHERE MaGhe = ?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, loaiGhe);
            ps.setBoolean(2, hoatDong);
            ps.setString(3, maGhe);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean capNhatTrangThai(int maGhe, String loaiGhe, String trangThai) {
        boolean hoatDong = !"BAO_TRI".equalsIgnoreCase(trangThai);
        return capNhatTrangThai(String.valueOf(maGhe), loaiGhe, hoatDong);
    }
}
