/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Màn hình tìm kiếm và tra cứu thông tin phim cùng lịch chiếu tương ứng trên ứng dụng Desktop
 */

package Desktop_QuanLyBanVeXemPhim;

import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.PhimInfo;
import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.SuatChieuInfo;
import ketnoidata.database;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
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
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.Consumer;

public class PanelTraCuuPhimVaLichChieu {
    private final Consumer<SuatChieuInfo> onChonSuatBanVe;

    private final JTextField txtTimPhim = new JTextField(22);
    private final DefaultTableModel modelPhim = new DefaultTableModel(
            new Object[]{"Mã phim", "Tên phim", "Thể loại", "Thời lượng (phút)", "Đạo diễn", "Ngày khởi chiếu", "Phân loại tuổi"}, 0
    ) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tblPhim = new JTable(modelPhim);
    private final JTextArea txtChiTietPhim = new JTextArea(4, 60);
    private final List<PhimInfo> danhSachPhimCache = new ArrayList<>();

    private final JCheckBox chkChiSuatHieuLuc = new JCheckBox("Chỉ hiển thị suất còn hiệu lực & chưa kết thúc", true);
    private final JTextField txtTimSuat = new JTextField(18);
    private final DefaultTableModel modelLichChieu = new DefaultTableModel(
            new Object[]{"Mã suất", "Ngày chiếu", "Mã phim", "Tên phim", "Mã phòng", "Phòng chiếu", "Giờ bắt đầu", "Giờ kết thúc", "Giá thường", "Giá VIP", "Trạng thái"}, 0
    ) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tblLichChieu = new JTable(modelLichChieu);
    private final List<SuatChieuInfo> danhSachSuatCache = new ArrayList<>();

    public PanelTraCuuPhimVaLichChieu(Consumer<SuatChieuInfo> onChonSuatBanVe) {
        this.onChonSuatBanVe = onChonSuatBanVe;
    }

    public JPanel taoPanelPhim() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GiaoDienHoTro.NEN_TRANG);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        topBar.setBackground(GiaoDienHoTro.NEN_TRANG);
        GiaoDienHoTro.cauHinhOnhap(txtTimPhim);

        topBar.add(GiaoDienHoTro.taoLabel("Tìm theo tên phim hoặc thể loại:", GiaoDienHoTro.CHU_DEN, true));
        topBar.add(txtTimPhim);

        JButton btnTim = GiaoDienHoTro.taoNut("Tìm kiếm", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        JButton btnXemChiTiet = GiaoDienHoTro.taoNut("Xem chi tiết phim", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        topBar.add(btnTim);
        topBar.add(btnXemChiTiet);

        GiaoDienHoTro.cauHinhBang(tblPhim);
        tblPhim.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiChiTietPhimDaChon();
            }
        });
        btnTim.addActionListener(e -> {
            if (e != null) {
                locBangPhim();
            }
        });
        txtTimPhim.addActionListener(e -> {
            if (e != null) {
                locBangPhim();
            }
        });
        btnXemChiTiet.addActionListener(e -> {
            if (e != null) {
                hienThiChiTietPhimDaChon();
            }
        });

        txtChiTietPhim.setEditable(false);
        txtChiTietPhim.setBackground(GiaoDienHoTro.NEN_NHE);
        txtChiTietPhim.setForeground(GiaoDienHoTro.CHU_DEN);
        txtChiTietPhim.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtChiTietPhim.setBorder(new EmptyBorder(8, 10, 8, 10));

        JPanel bottomBox = new JPanel(new BorderLayout(0, 4));
        bottomBox.setBackground(GiaoDienHoTro.NEN_TRANG);
        bottomBox.add(GiaoDienHoTro.taoLabel("Chi tiết phim đang chọn:", GiaoDienHoTro.CHU_DEN, true), BorderLayout.NORTH);
        bottomBox.add(new JScrollPane(txtChiTietPhim), BorderLayout.CENTER);

        panel.add(topBar, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblPhim), BorderLayout.CENTER);
        panel.add(bottomBox, BorderLayout.SOUTH);
        return panel;
    }

    public JPanel taoPanelLichChieu() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GiaoDienHoTro.NEN_TRANG);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        topBar.setBackground(GiaoDienHoTro.NEN_TRANG);
        chkChiSuatHieuLuc.setBackground(GiaoDienHoTro.NEN_TRANG);
        chkChiSuatHieuLuc.setForeground(GiaoDienHoTro.CHU_DEN);
        GiaoDienHoTro.cauHinhOnhap(txtTimSuat);

        topBar.add(GiaoDienHoTro.taoLabel("Lọc phim/phòng/ngày:", GiaoDienHoTro.CHU_DEN, true));
        topBar.add(txtTimSuat);
        topBar.add(chkChiSuatHieuLuc);

        JButton btnChonBanVe = GiaoDienHoTro.taoNut("Chọn suất này để bán vé", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        topBar.add(btnChonBanVe);

        chkChiSuatHieuLuc.addActionListener(e -> {
            if (e != null) {
                taiLichChieu();
            }
        });
        txtTimSuat.addActionListener(e -> {
            if (e != null) {
                taiLichChieu();
            }
        });
        btnChonBanVe.addActionListener(e -> {
            if (e != null) {
                chonSuatTuBang();
            }
        });

        GiaoDienHoTro.cauHinhBang(tblLichChieu);
        panel.add(topBar, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblLichChieu), BorderLayout.CENTER);
        return panel;
    }

    public void taiDanhSachPhim() {
        danhSachPhimCache.clear();
        modelPhim.setRowCount(0);

        String sql = "SELECT MaPhim, TenPhim, TheLoai, ThoiLuong, DaoDien, NgayKhoiChieu, PhanLoaiDoTuoi, TrangThai, MoTa " +
                     "FROM Phim ORDER BY NgayKhoiChieu DESC, TenPhim ASC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String trangThai = rs.getString("TrangThai");
                if (trangThai != null && ("NGUNG_CHIEU".equalsIgnoreCase(trangThai) || "DA_DONG".equalsIgnoreCase(trangThai))) {
                    continue;
                }
                danhSachPhimCache.add(new PhimInfo(
                        rs.getString("MaPhim"),
                        rs.getString("TenPhim"),
                        rs.getString("TheLoai"),
                        rs.getInt("ThoiLuong"),
                        rs.getString("DaoDien"),
                        rs.getString("NgayKhoiChieu"),
                        rs.getString("PhanLoaiDoTuoi"),
                        trangThai != null ? trangThai : "DANG_CHIEU",
                        rs.getString("MoTa")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        locBangPhim();
    }

    private void locBangPhim() {
        String tuKhoa = txtTimPhim.getText().trim().toLowerCase();
        modelPhim.setRowCount(0);
        for (PhimInfo p : danhSachPhimCache) {
            boolean khop = tuKhoa.isEmpty()
                    || (p.tenPhim != null && p.tenPhim.toLowerCase().contains(tuKhoa))
                    || (p.theLoai != null && p.theLoai.toLowerCase().contains(tuKhoa))
                    || (p.maPhim != null && p.maPhim.toLowerCase().contains(tuKhoa));
            if (khop) {
                modelPhim.addRow(new Object[]{
                        p.maPhim, p.tenPhim, p.theLoai, p.thoiLuong, p.daoDien, p.ngayKhoiChieu, p.phanLoaiDoTuoi
                });
            }
        }
        if (modelPhim.getRowCount() > 0) {
            tblPhim.setRowSelectionInterval(0, 0);
            hienThiChiTietPhimDaChon();
        } else {
            txtChiTietPhim.setText("Không tìm thấy phim phù hợp.");
        }
    }

    private void hienThiChiTietPhimDaChon() {
        int row = tblPhim.getSelectedRow();
        if (row < 0) {
            return;
        }
        String maPhim = String.valueOf(modelPhim.getValueAt(row, 0));
        for (PhimInfo p : danhSachPhimCache) {
            if (p.maPhim.equals(maPhim)) {
                txtChiTietPhim.setText(
                        "Mã phim: " + p.maPhim + "   |   Tên phim: " + p.tenPhim + "\n" +
                        "Thể loại: " + p.theLoai + "   |   Thời lượng: " + p.thoiLuong + " phút   |   Phân loại độ tuổi: " + p.phanLoaiDoTuoi + "\n" +
                        "Đạo diễn: " + p.daoDien + "   |   Ngày khởi chiếu: " + p.ngayKhoiChieu + "   |   Trạng thái: " + p.trangThai + "\n" +
                        "Mô tả: " + (p.moTa != null && !p.moTa.isBlank() ? p.moTa : "Đang cập nhật.")
                );
                return;
            }
        }
    }

    public List<SuatChieuInfo> taiLichChieu() {
        danhSachSuatCache.clear();
        modelLichChieu.setRowCount(0);

        String sql = "SELECT lc.MaLichChieu, lc.MaPhim, p.TenPhim, lc.MaPhong, pc.TenPhong, " +
                     "lc.NgayChieu, lc.GioBatDau, lc.GioKetThuc, lc.TrangThai " +
                     "FROM LichChieu lc " +
                     "JOIN Phim p ON lc.MaPhim = p.MaPhim " +
                     "JOIN PhongChieu pc ON lc.MaPhong = pc.MaPhong " +
                     "ORDER BY lc.NgayChieu ASC, lc.GioBatDau ASC";

        String tuKhoa = txtTimSuat.getText().trim().toLowerCase();
        String homNay = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String gioHienTai = new SimpleDateFormat("HH:mm").format(new Date());

        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                SuatChieuInfo s = new SuatChieuInfo(
                        rs.getString("MaLichChieu"),
                        rs.getString("MaPhim"),
                        rs.getString("TenPhim"),
                        rs.getString("MaPhong"),
                        rs.getString("TenPhong"),
                        rs.getString("NgayChieu"),
                        rs.getString("GioBatDau"),
                        rs.getString("GioKetThuc"),
                        layGiaVeTuCSDL("THUONG", 90_000L),
                        layGiaVeTuCSDL("VIP", 115_000L),
                        rs.getString("TrangThai")
                );

                boolean daKetThuc = !s.ngayChieu.isEmpty() && !s.gioKetThuc.isEmpty()
                        && (s.ngayChieu.compareTo(homNay) < 0
                        || (s.ngayChieu.equals(homNay) && s.gioKetThuc.compareTo(gioHienTai) < 0));

                boolean conHieuLuc = (s.trangThai == null
                        || (!"HUY".equalsIgnoreCase(s.trangThai)
                        && !"DA_HUY".equalsIgnoreCase(s.trangThai)
                        && !"HET_HAN".equalsIgnoreCase(s.trangThai)))
                        && !daKetThuc;

                if (chkChiSuatHieuLuc.isSelected() && !conHieuLuc) {
                    continue;
                }

                boolean khopTim = tuKhoa.isEmpty()
                        || (s.maLichChieu != null && s.maLichChieu.toLowerCase().contains(tuKhoa))
                        || (s.tenPhim != null && s.tenPhim.toLowerCase().contains(tuKhoa))
                        || (s.tenPhong != null && s.tenPhong.toLowerCase().contains(tuKhoa))
                        || (s.ngayChieu.toLowerCase().contains(tuKhoa));
                if (!khopTim) {
                    continue;
                }

                danhSachSuatCache.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        for (SuatChieuInfo s : danhSachSuatCache) {
            modelLichChieu.addRow(new Object[]{
                    s.maLichChieu, s.ngayChieu, s.maPhim, s.tenPhim, s.maPhong, s.tenPhong,
                    s.gioBatDau, s.gioKetThuc,
                    GiaoDienHoTro.dinhDangTien(s.giaThuong),
                    GiaoDienHoTro.dinhDangTien(s.giaVip),
                    s.trangThai
            });
        }

        if (modelLichChieu.getRowCount() > 0) {
            tblLichChieu.setRowSelectionInterval(0, 0);
        }
        return danhSachSuatCache;
    }

    private long layGiaVeTuCSDL(String loaiGhe, long macDinh) {
        String sql = "SELECT TOP 1 GiaVe FROM GiaVe WHERE LoaiGhe = ? ORDER BY GiaVe DESC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, loaiGhe);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("GiaVe").longValue();
                }
            }
        } catch (SQLException ignored) {
        }
        return macDinh;
    }

    private void chonSuatTuBang() {
        int row = tblLichChieu.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn một suất chiếu trong bảng.");
            return;
        }
        String maLC = String.valueOf(modelLichChieu.getValueAt(row, 0));
        for (SuatChieuInfo s : danhSachSuatCache) {
            if (s.maLichChieu.equals(maLC)) {
                if (onChonSuatBanVe != null) {
                    onChonSuatBanVe.accept(s);
                }
                return;
            }
        }
    }
}
