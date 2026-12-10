/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Màn hình tra cứu và hiển thị lịch sử các vé xem phim đã bán trên ứng dụng Desktop
 */

package Desktop_QuanLyBanVeXemPhim;

import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.HoaDonVeInfo;
import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.TaiKhoanInfo;
import ketnoidata.database;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PanelLichSuBanVe {
    private final Consumer<HoaDonVeInfo> onMoInVe;

    private final JTextField txtTimMaVe = new JTextField(10);
    private final JTextField txtTimTenKH = new JTextField(12);
    private final JTextField txtTimSdtKH = new JTextField(11);
    private final JTextField txtTimTenPhimLs = new JTextField(12);
    private final JTextField txtTimNgayBan = new JTextField(10);

    private final DefaultTableModel modelLichSuVe = new DefaultTableModel(
            new Object[]{"Mã vé", "Ngày bán", "Tên phim", "Ngày chiếu", "Giờ chiếu", "Phòng", "Ghế", "Khách hàng", "SĐT", "Nhân viên", "Thành tiền", "Trạng thái"}, 0
    ) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tblLichSuVe = new JTable(modelLichSuVe);
    private final JLabel lblThongKeNhanVien = new JLabel();
    private final List<HoaDonVeInfo> danhSachHoaDonCache = new ArrayList<>();
    private TaiKhoanInfo taiKhoanHienTai;

    public PanelLichSuBanVe(Consumer<HoaDonVeInfo> onMoInVe) {
        this.onMoInVe = onMoInVe;
    }

    public void setTaiKhoanHienTai(TaiKhoanInfo taiKhoanHienTai) {
        this.taiKhoanHienTai = taiKhoanHienTai;
        locBangLichSuVe();
    }

    public JPanel taoPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GiaoDienHoTro.NEN_TRANG);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        searchPanel.setBackground(GiaoDienHoTro.NEN_TRANG);
        GiaoDienHoTro.cauHinhOnhap(txtTimMaVe);
        GiaoDienHoTro.cauHinhOnhap(txtTimTenKH);
        GiaoDienHoTro.cauHinhOnhap(txtTimSdtKH);
        GiaoDienHoTro.cauHinhOnhap(txtTimTenPhimLs);
        GiaoDienHoTro.cauHinhOnhap(txtTimNgayBan);

        searchPanel.add(GiaoDienHoTro.taoLabel("Mã vé:", GiaoDienHoTro.CHU_DEN, true));
        searchPanel.add(txtTimMaVe);
        searchPanel.add(GiaoDienHoTro.taoLabel("Khách hàng:", GiaoDienHoTro.CHU_DEN, true));
        searchPanel.add(txtTimTenKH);
        searchPanel.add(GiaoDienHoTro.taoLabel("SĐT:", GiaoDienHoTro.CHU_DEN, true));
        searchPanel.add(txtTimSdtKH);
        searchPanel.add(GiaoDienHoTro.taoLabel("Phim:", GiaoDienHoTro.CHU_DEN, true));
        searchPanel.add(txtTimTenPhimLs);
        searchPanel.add(GiaoDienHoTro.taoLabel("Ngày bán:", GiaoDienHoTro.CHU_DEN, true));
        searchPanel.add(txtTimNgayBan);

        JButton btnTim = GiaoDienHoTro.taoNut("Tìm kiếm", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        JButton btnXemChiTiet = GiaoDienHoTro.taoNut("Xem / In vé", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        btnTim.addActionListener(e -> {
            if (e != null) {
                locBangLichSuVe();
            }
        });
        btnXemChiTiet.addActionListener(e -> {
            if (e != null) {
                moChiTietVeTuBang();
            }
        });
        searchPanel.add(btnTim);
        searchPanel.add(btnXemChiTiet);

        GiaoDienHoTro.cauHinhBang(tblLichSuVe);

        lblThongKeNhanVien.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblThongKeNhanVien.setForeground(GiaoDienHoTro.CHU_DEN);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblLichSuVe), BorderLayout.CENTER);
        panel.add(lblThongKeNhanVien, BorderLayout.SOUTH);
        return panel;
    }

    public void taiLichSuVe() {
        danhSachHoaDonCache.clear();
        String sql = "SELECT v.MaVe, v.NgayBan, p.TenPhim, lc.NgayChieu, lc.GioBatDau, lc.GioKetThuc, " +
                     "pc.TenPhong, (g.HangGhe + CAST(g.SoGhe AS VARCHAR(10))) AS ViTriGhe, " +
                     "kh.HoTen AS TenKH, kh.SoDienThoai AS SdtKH, tk.HoTen AS TenNV, v.GiaVe, v.TrangThai " +
                     "FROM VeXemPhim v " +
                     "LEFT JOIN LichChieu lc ON v.MaLichChieu = lc.MaLichChieu " +
                     "LEFT JOIN Phim p ON lc.MaPhim = p.MaPhim " +
                     "LEFT JOIN PhongChieu pc ON lc.MaPhong = pc.MaPhong " +
                     "LEFT JOIN GheNgoi g ON v.MaGhe = g.MaGhe " +
                     "LEFT JOIN KhachHang kh ON v.MaKH = kh.MaKH " +
                     "LEFT JOIN TaiKhoan tk ON v.MaNV = tk.MaTK " +
                     "ORDER BY v.NgayBan DESC";

        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("NgayBan");
                String ngayBanStr = ts != null
                        ? new SimpleDateFormat("yyyy-MM-dd HH:mm").format(ts)
                        : "";
                String ngayChieu = GiaoDienHoTro.chuanHoaNgay(rs.getString("NgayChieu"));
                String gioBD = GiaoDienHoTro.chuanHoaGio(rs.getString("GioBatDau"));
                String gioKT = GiaoDienHoTro.chuanHoaGio(rs.getString("GioKetThuc"));
                String gioStr = gioBD + (!gioKT.isEmpty() ? " - " + gioKT : "");
                long gia = rs.getBigDecimal("GiaVe") != null ? rs.getBigDecimal("GiaVe").longValue() : 0L;

                danhSachHoaDonCache.add(new HoaDonVeInfo(
                        rs.getString("MaVe"),
                        GiaoDienHoTro.TEN_RAP,
                        rs.getString("TenPhim") != null ? rs.getString("TenPhim") : "",
                        ngayChieu,
                        gioStr.trim(),
                        rs.getString("TenPhong") != null ? rs.getString("TenPhong") : "",
                        rs.getString("ViTriGhe") != null ? rs.getString("ViTriGhe") : "",
                        rs.getString("TenKH") != null ? rs.getString("TenKH") : "Khách lẻ",
                        rs.getString("SdtKH") != null ? rs.getString("SdtKH") : "",
                        rs.getString("TenNV") != null ? rs.getString("TenNV") : (taiKhoanHienTai != null ? taiKhoanHienTai.hoTen : ""),
                        ngayBanStr,
                        gia,
                        rs.getString("TrangThai") != null ? rs.getString("TrangThai") : "DA_BAN"
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        locBangLichSuVe();
    }

    private void locBangLichSuVe() {
        String kMaVe = txtTimMaVe.getText().trim().toLowerCase();
        String kTenKH = txtTimTenKH.getText().trim().toLowerCase();
        String kSdt = txtTimSdtKH.getText().trim().toLowerCase();
        String kPhim = txtTimTenPhimLs.getText().trim().toLowerCase();
        String kNgay = txtTimNgayBan.getText().trim().toLowerCase();

        modelLichSuVe.setRowCount(0);
        int soVeCuaNhanVien = 0;
        long tongTienCuaNhanVien = 0L;
        String tenNVHienTai = taiKhoanHienTai != null ? taiKhoanHienTai.hoTen : "";

        for (HoaDonVeInfo hd : danhSachHoaDonCache) {
            boolean khop = (kMaVe.isEmpty() || hd.maVe.toLowerCase().contains(kMaVe))
                    && (kTenKH.isEmpty() || hd.tenKhachHang.toLowerCase().contains(kTenKH))
                    && (kSdt.isEmpty() || hd.sdtKhachHang.toLowerCase().contains(kSdt))
                    && (kPhim.isEmpty() || hd.tenPhim.toLowerCase().contains(kPhim))
                    && (kNgay.isEmpty() || hd.ngayBan.toLowerCase().contains(kNgay));

            if (khop) {
                modelLichSuVe.addRow(new Object[]{
                        hd.maVe, hd.ngayBan, hd.tenPhim, hd.ngayChieu, hd.gioChieu, hd.tenPhong,
                        hd.danhSachGhe, hd.tenKhachHang, hd.sdtKhachHang, hd.tenNhanVien,
                        GiaoDienHoTro.dinhDangTien(hd.tongTien), hd.trangThai
                });
            }

            if ("DA_BAN".equalsIgnoreCase(hd.trangThai)
                    && (tenNVHienTai.isEmpty() || hd.tenNhanVien.equalsIgnoreCase(tenNVHienTai))) {
                soVeCuaNhanVien++;
                tongTienCuaNhanVien += hd.tongTien;
            }
        }

        lblThongKeNhanVien.setText("Thống kê nhân viên (" + tenNVHienTai + "):  "
                + "Tổng vé đã bán: " + soVeCuaNhanVien
                + "  |  Tổng tiền giao dịch: " + GiaoDienHoTro.dinhDangTien(tongTienCuaNhanVien));
    }

    private void moChiTietVeTuBang() {
        int row = tblLichSuVe.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn một vé trong bảng lịch sử.");
            return;
        }
        String maVe = String.valueOf(modelLichSuVe.getValueAt(row, 0));
        for (HoaDonVeInfo hd : danhSachHoaDonCache) {
            if (hd.maVe.equals(maVe)) {
                if (onMoInVe != null) {
                    onMoInVe.accept(hd);
                }
                return;
            }
        }
    }
}
