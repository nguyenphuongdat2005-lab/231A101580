/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp DAO thực hiện các thao tác truy vấn và cập nhật dữ liệu bảng Khách hàng trong cơ sở dữ liệu
 */
package truyvandulieu;

import doituong.KhachHang;
import ketnoidata.database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDAO {
    public List<KhachHang> layTatCa() {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT * FROM khach_hang ORDER BY ma_kh DESC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new KhachHang(
                    rs.getInt("ma_kh"),
                    rs.getString("ho_ten"),
                    rs.getString("so_dien_thoai"),
                    rs.getString("email"),
                    rs.getInt("diem_tich_luy")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean them(KhachHang kh) {
        String sql = "INSERT INTO khach_hang(ho_ten, so_dien_thoai, email, diem_tich_luy) VALUES(?,?,?,?)";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kh.getHoTen());
            ps.setString(2, kh.getSoDienThoai());
            ps.setString(3, kh.getEmail());
            ps.setInt(4, kh.getDiemTichLuy());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean capNhat(KhachHang kh) {
        String sql = "UPDATE khach_hang SET ho_ten=?, so_dien_thoai=?, email=?, diem_tich_luy=? WHERE ma_kh=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kh.getHoTen());
            ps.setString(2, kh.getSoDienThoai());
            ps.setString(3, kh.getEmail());
            ps.setInt(4, kh.getDiemTichLuy());
            ps.setInt(5, kh.getMaKh());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean xoa(int maKh) {
        String sql = "DELETE FROM khach_hang WHERE ma_kh=?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maKh);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
