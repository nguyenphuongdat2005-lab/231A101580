/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Cửa sổ quản lý trạng thái ghế ngồi và thông tin vé trên giao diện Desktop
 */

package Desktop_QuanLyBanVeXemPhim;

import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.SuatChieuInfo;
import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.TaiKhoanInfo;
import ketnoidata.database;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Set;

public class CuaSoQuanLyGheVaVe extends JFrame {
    private static final long serialVersionUID = 1L;

    private static final Set<String> VAI_TRO_BAN_VE = Set.of(
            "ADMIN", "NHAN_VIEN", "NHANVIEN", "QUAN_LY", "BAN_VE"
    );

    private final JLabel lblNguoiDung = new JLabel();
    private final JTabbedPane tabbedPane = new JTabbedPane();

    private final PanelLichSuBanVe panelLichSu;
    private final PanelBanVeVaInVe panelBanVe;
    private final PanelTraCuuPhimVaLichChieu panelPhimLichChieu;

    private TaiKhoanInfo taiKhoanHienTai;

    public CuaSoQuanLyGheVaVe(String maPhongMacDinh, String maLichChieuMacDinh) {
        super(GiaoDienHoTro.TEN_RAP);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1180, 740);
        setMinimumSize(new Dimension(980, 640));
        setLocationRelativeTo(null);

        PanelLichSuBanVe[] lichSuHolder = new PanelLichSuBanVe[1];
        this.panelBanVe = new PanelBanVeVaInVe(this, () -> {
            if (lichSuHolder[0] != null) {
                lichSuHolder[0].taiLichSuVe();
            }
        });
        this.panelLichSu = new PanelLichSuBanVe(panelBanVe::hienThiCuaSoInVe);
        lichSuHolder[0] = this.panelLichSu;
        this.panelPhimLichChieu = new PanelTraCuuPhimVaLichChieu(suat -> {
            panelBanVe.chonSuatVaMoBanVe(suat);
            tabbedPane.setSelectedIndex(2);
        });

        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBackground(GiaoDienHoTro.NEN_TRANG);
        root.setBorder(new EmptyBorder(10, 12, 10, 12));
        root.add(taoHeaderBar(), BorderLayout.NORTH);
        root.add(taoTabbedPane(), BorderLayout.CENTER);
        setContentPane(root);

        if (!hienThiDialogDangNhap()) {
            dispose();
            return;
        }

        capNhatTrangThaiPhanQuyen();
        taiTatCaDuLieu(maPhongMacDinh, maLichChieuMacDinh);
    }

    private JPanel taoHeaderBar() {
        JPanel header = new JPanel(new BorderLayout(10, 0));
        header.setBackground(GiaoDienHoTro.NEN_NHE);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GiaoDienHoTro.VIEN_XAM),
                new EmptyBorder(8, 12, 8, 12)
        ));

        lblNguoiDung.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblNguoiDung.setForeground(GiaoDienHoTro.CHU_DEN);

        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightActions.setBackground(GiaoDienHoTro.NEN_NHE);

        JButton btnLamMoi = GiaoDienHoTro.taoNut("Tải lại dữ liệu", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        JButton btnMoThemCuaSo = GiaoDienHoTro.taoNut("Mở thêm tab ", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        JButton btnDangXuat = GiaoDienHoTro.taoNut("Đổi tài khoản", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);

        btnLamMoi.addActionListener(e -> {
            if (e != null) {
                SuatChieuInfo suat = panelBanVe.getSuatDangBan();
                taiTatCaDuLieu(
                        suat != null ? suat.maPhong : "P01",
                        suat != null ? suat.maLichChieu : "LC003"
                );
            }
        });
        btnMoThemCuaSo.addActionListener(e -> {
            if (e != null) {
                SuatChieuInfo suat = panelBanVe.getSuatDangBan();
                String p = suat != null ? suat.maPhong : "P01";
                String s = suat != null ? suat.maLichChieu : "LC003";
                CuaSoQuanLyGheVaVe csMoi = new CuaSoQuanLyGheVaVe(p, s);
                csMoi.setLocation(getX() + 36, getY() + 36);
                csMoi.setVisible(true);
            }
        });
        btnDangXuat.addActionListener(e -> {
            if (e != null && hienThiDialogDangNhap()) {
                capNhatTrangThaiPhanQuyen();
                panelLichSu.taiLichSuVe();
            }
        });

        rightActions.add(btnLamMoi);
        rightActions.add(btnMoThemCuaSo);
        rightActions.add(btnDangXuat);

        header.add(lblNguoiDung, BorderLayout.WEST);
        header.add(rightActions, BorderLayout.EAST);
        return header;
    }

    private JTabbedPane taoTabbedPane() {
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabbedPane.setBackground(GiaoDienHoTro.NEN_TRANG);
        tabbedPane.setForeground(GiaoDienHoTro.CHU_DEN);

        tabbedPane.addTab("Tra cứu phim", panelPhimLichChieu.taoPanelPhim());
        tabbedPane.addTab("Tra cứu lịch chiếu", panelPhimLichChieu.taoPanelLichChieu());
        tabbedPane.addTab("Chọn ghế & Bán vé", panelBanVe.taoPanel());
        tabbedPane.addTab("Lịch sử bán vé", panelLichSu.taoPanel());
        return tabbedPane;
    }

    private boolean hienThiDialogDangNhap() {
        while (true) {
            JPanel form = new JPanel(new GridBagLayout());
            form.setBackground(GiaoDienHoTro.NEN_TRANG);
            form.setBorder(new EmptyBorder(14, 18, 14, 18));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(6, 6, 6, 6);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            JLabel lblTieuDe = GiaoDienHoTro.taoLabel("ĐĂNG NHẬP HỆ THỐNG BÁN VÉ", GiaoDienHoTro.CHU_DEN, true);
            lblTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 15));
            gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
            form.add(lblTieuDe, gbc);

            gbc.gridwidth = 1; gbc.gridy = 1; gbc.gridx = 0;
            form.add(GiaoDienHoTro.taoLabel("Username:", GiaoDienHoTro.CHU_DEN, true), gbc);

            JTextField txtUser = new JTextField(18);
            txtUser.setText("admin");
            GiaoDienHoTro.cauHinhOnhap(txtUser);
            gbc.gridx = 1;
            form.add(txtUser, gbc);

            gbc.gridy = 2; gbc.gridx = 0;
            form.add(GiaoDienHoTro.taoLabel("Password:", GiaoDienHoTro.CHU_DEN, true), gbc);

            JPasswordField txtPass = new JPasswordField(18);
            txtPass.setText("123456");
            GiaoDienHoTro.cauHinhOnhap(txtPass);
            gbc.gridx = 1;
            form.add(txtPass, gbc);

/*
 * thông tin tài khoản admin và nhân viên 
 */
            JLabel lblGoiY = GiaoDienHoTro.taoLabel("Tài khoản admin / 123456 hoặc nhanvien01 / 123456", GiaoDienHoTro.CHU_XAM, false);
            lblGoiY.setFont(new Font("Segoe UI", Font.ITALIC, 11));
            gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;
            form.add(lblGoiY, gbc);

            int chon = JOptionPane.showConfirmDialog(
                    this, form, "Đăng nhập nhân viên", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
            );
            if (chon != JOptionPane.OK_OPTION) {
                return false;
            }

            String user = txtUser.getText().trim();
            String pass = new String(txtPass.getPassword()).trim();
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Username và Password.");
                continue;
            }

            TaiKhoanInfo tk = xacThucTaiKhoan(user, pass);
            if (tk == null) {
                JOptionPane.showMessageDialog(this, "Sai Username hoặc Password.", "Đăng nhập thất bại", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            if (!tk.trangThai) {
                JOptionPane.showMessageDialog(this, "Tài khoản đang bị khóa hoặc ngừng hoạt động.", "Tài khoản không hoạt động", JOptionPane.WARNING_MESSAGE);
                continue;
            }

            this.taiKhoanHienTai = tk;
            return true;
        }
    }

    private TaiKhoanInfo xacThucTaiKhoan(String username, String password) {
        String sql = "SELECT TOP 1 MaTK, TenDangNhap, HoTen, VaiTro, TrangThai " +
                     "FROM TaiKhoan WHERE TenDangNhap = ? AND MatKhau = ?";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new TaiKhoanInfo(
                            rs.getInt("MaTK"),
                            rs.getString("TenDangNhap"),
                            rs.getString("HoTen"),
                            rs.getString("VaiTro"),
                            rs.getBoolean("TrangThai")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if ("admin".equalsIgnoreCase(username) && "123456".equals(password)) {
            return new TaiKhoanInfo(1, "admin", "Quản trị viên", "ADMIN", true);
        }
        if ("nhanvien01".equalsIgnoreCase(username) && "123456".equals(password)) {
            return new TaiKhoanInfo(2, "nhanvien01", "Nhân viên bán vé 01", "NHAN_VIEN", true);
        }
        return null;
    }

    private boolean kiemTraQuyenBanVe(TaiKhoanInfo tk) {
        if (tk == null || !tk.trangThai || tk.vaiTro == null || tk.vaiTro.isBlank()) {
            return false;
        }
        return VAI_TRO_BAN_VE.contains(tk.vaiTro.trim().toUpperCase());
    }

    private void capNhatTrangThaiPhanQuyen() {
        if (taiKhoanHienTai == null) {
            return;
        }
        boolean quyenBan = kiemTraQuyenBanVe(taiKhoanHienTai);
        panelBanVe.setTaiKhoanHienTai(taiKhoanHienTai);
        panelLichSu.setTaiKhoanHienTai(taiKhoanHienTai);
        lblNguoiDung.setText("Nhân viên: " + taiKhoanHienTai.hoTen
                + " (" + taiKhoanHienTai.tenDangNhap + ")"
                + "  |  Vai trò: " + taiKhoanHienTai.vaiTro
                + "  |  Quyền bán vé: " + (quyenBan ? "Được phép" : "Không có quyền"));
    }

    private void taiTatCaDuLieu(String maPhongUuTien, String maLichChieuUuTien) {
        panelPhimLichChieu.taiDanhSachPhim();
        List<SuatChieuInfo> dsSuat = panelPhimLichChieu.taiLichChieu();
        panelBanVe.taiDanhSachKhachHang();
        panelBanVe.capNhatDanhSachSuat(dsSuat, maPhongUuTien, maLichChieuUuTien);
        panelLichSu.taiLichSuVe();
    }
}
