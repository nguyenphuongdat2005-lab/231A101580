/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Màn hình nghiệp vụ bán vé xem phim, chọn ghế theo suất chiếu và xuất/in vé cho khách hàng trên Desktop
 */

package Desktop_QuanLyBanVeXemPhim;

import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.HoaDonVeInfo;
import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.KhachHangInfo;
import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.SuatChieuInfo;
import Desktop_QuanLyBanVeXemPhim.GiaoDienHoTro.TaiKhoanInfo;
import doituong.GheNgoi;
import doituong.VeXemPhim;
import ketnoidata.database;
import truyvandulieu.GheNgoiDAO;
import truyvandulieu.VeXemPhimDAO;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.print.PrinterException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class PanelBanVeVaInVe {
    private final JFrame ownerFrame;
    private final Runnable onBanVeThanhCong;

    private final GheNgoiDAO gheNgoiDAO = new GheNgoiDAO();
    private final VeXemPhimDAO veXemPhimDAO = new VeXemPhimDAO();

    private final JComboBox<SuatChieuInfo> cboSuatBanVe = new JComboBox<>();
    private final JPanel panelSoDoGhe = new JPanel();
    private final JLabel lblThongTinSuatBan = new JLabel();
    private final JLabel lblTongTienTamTinh = new JLabel();

    private final JComboBox<KhachHangInfo> cboKhachHang = new JComboBox<>();
    private final JCheckBox chkKhachMoi = new JCheckBox("Tạo khách hàng mới");
    private final JTextField txtMaKH = new JTextField(14);
    private final JTextField txtHoTenKH = new JTextField(20);
    private final JTextField txtSdtKH = new JTextField(15);
    private final JTextArea txtTomTatDonVe = new JTextArea(9, 34);
    private final JButton btnXacNhanBanVe = new JButton("Xác nhận bán vé");

    private TaiKhoanInfo taiKhoanHienTai;
    private SuatChieuInfo suatDangBan;
    private final Map<String, GheNgoi> mapGhePhong = new LinkedHashMap<>();
    private final Set<String> gheDaBanSuat = new HashSet<>();
    private final Set<String> gheDaDatSuat = new HashSet<>();
    private final Set<String> gheBaoTriPhong = new HashSet<>();
    private final Set<String> gheDangChon = new LinkedHashSet<>();

    public PanelBanVeVaInVe(JFrame ownerFrame, Runnable onBanVeThanhCong) {
        this.ownerFrame = ownerFrame;
        this.onBanVeThanhCong = onBanVeThanhCong;
    }

    public void setTaiKhoanHienTai(TaiKhoanInfo taiKhoanHienTai) {
        this.taiKhoanHienTai = taiKhoanHienTai;
        btnXacNhanBanVe.setEnabled(taiKhoanHienTai != null && taiKhoanHienTai.duocBanVe());
    }

    public SuatChieuInfo getSuatDangBan() {
        return suatDangBan;
    }

    public JPanel taoPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBackground(GiaoDienHoTro.NEN_TRANG);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel leftPanel = new JPanel(new BorderLayout(0, 8));
        leftPanel.setBackground(GiaoDienHoTro.NEN_TRANG);

        JPanel chonSuatBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        chonSuatBar.setBackground(GiaoDienHoTro.NEN_TRANG);
        chonSuatBar.add(GiaoDienHoTro.taoLabel("Lịch chiếu:", GiaoDienHoTro.CHU_DEN, true));
        cboSuatBanVe.setPreferredSize(new Dimension(360, 28));
        cboSuatBanVe.setBackground(GiaoDienHoTro.NEN_TRANG);
        cboSuatBanVe.setForeground(GiaoDienHoTro.CHU_DEN);
        cboSuatBanVe.addActionListener(e -> {
            if (e != null) {
                SuatChieuInfo s = (SuatChieuInfo) cboSuatBanVe.getSelectedItem();
                if (s != null) {
                    gheDangChon.clear();
                    napSuatVaSoDoGhe(s);
                }
            }
        });
        chonSuatBar.add(cboSuatBanVe);

        JPanel topSoDo = new JPanel(new BorderLayout(0, 4));
        topSoDo.setBackground(GiaoDienHoTro.NEN_TRANG);
        lblThongTinSuatBan.setForeground(GiaoDienHoTro.CHU_DEN);
        lblThongTinSuatBan.setFont(new Font("Segoe UI", Font.BOLD, 12));
        topSoDo.add(lblThongTinSuatBan, BorderLayout.NORTH);
        topSoDo.add(taoChuThichDayDu(), BorderLayout.SOUTH);

        JLabel lblManHinh = new JLabel("MÀN HÌNH CHIẾU", SwingConstants.CENTER);
        lblManHinh.setOpaque(true);
        lblManHinh.setBackground(GiaoDienHoTro.NEN_NUT);
        lblManHinh.setForeground(GiaoDienHoTro.CHU_DEN);
        lblManHinh.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblManHinh.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GiaoDienHoTro.VIEN_XAM),
                new EmptyBorder(6, 8, 6, 8)
        ));

        panelSoDoGhe.setBackground(GiaoDienHoTro.NEN_NHE);
        panelSoDoGhe.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollSoDo = new JScrollPane(panelSoDoGhe);
        scrollSoDo.setBorder(BorderFactory.createLineBorder(GiaoDienHoTro.VIEN_XAM));
        scrollSoDo.getViewport().setBackground(GiaoDienHoTro.NEN_NHE);

        JPanel centerSoDo = new JPanel(new BorderLayout(0, 6));
        centerSoDo.setBackground(GiaoDienHoTro.NEN_TRANG);
        centerSoDo.add(lblManHinh, BorderLayout.NORTH);
        centerSoDo.add(scrollSoDo, BorderLayout.CENTER);

        lblTongTienTamTinh.setForeground(GiaoDienHoTro.CHU_DEN);
        lblTongTienTamTinh.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTongTienTamTinh.setBorder(new EmptyBorder(4, 2, 0, 2));

        JPanel soDoWrapper = new JPanel(new BorderLayout(0, 6));
        soDoWrapper.setBackground(GiaoDienHoTro.NEN_TRANG);
        soDoWrapper.add(topSoDo, BorderLayout.NORTH);
        soDoWrapper.add(centerSoDo, BorderLayout.CENTER);
        soDoWrapper.add(lblTongTienTamTinh, BorderLayout.SOUTH);

        leftPanel.add(chonSuatBar, BorderLayout.NORTH);
        leftPanel.add(soDoWrapper, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout(0, 8));
        rightPanel.setPreferredSize(new Dimension(370, 0));
        rightPanel.setBackground(GiaoDienHoTro.NEN_NHE);
        rightPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GiaoDienHoTro.VIEN_XAM),
                new EmptyBorder(10, 10, 10, 10)
        ));

        GiaoDienHoTro.cauHinhOnhap(txtMaKH);
        GiaoDienHoTro.cauHinhOnhap(txtHoTenKH);
        GiaoDienHoTro.cauHinhOnhap(txtSdtKH);
        cboKhachHang.setBackground(GiaoDienHoTro.NEN_TRANG);
        cboKhachHang.setForeground(GiaoDienHoTro.CHU_DEN);

        JPanel khPanel = new JPanel(new GridBagLayout());
        khPanel.setBackground(GiaoDienHoTro.NEN_NHE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        khPanel.add(GiaoDienHoTro.taoLabel("THÔNG TIN KHÁCH HÀNG", GiaoDienHoTro.CHU_DEN, true), gbc);

        chkKhachMoi.setBackground(GiaoDienHoTro.NEN_NHE);
        chkKhachMoi.setForeground(GiaoDienHoTro.CHU_DEN);
        gbc.gridy = 1;
        khPanel.add(chkKhachMoi, gbc);

        gbc.gridwidth = 1; gbc.gridy = 2; gbc.gridx = 0;
        khPanel.add(GiaoDienHoTro.taoLabel("KH có sẵn:", GiaoDienHoTro.CHU_XAM, false), gbc);
        gbc.gridx = 1;
        khPanel.add(cboKhachHang, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        khPanel.add(GiaoDienHoTro.taoLabel("Mã KH:", GiaoDienHoTro.CHU_XAM, false), gbc);
        gbc.gridx = 1;
        khPanel.add(txtMaKH, gbc);

        gbc.gridy = 4; gbc.gridx = 0;
        khPanel.add(GiaoDienHoTro.taoLabel("Họ tên:", GiaoDienHoTro.CHU_XAM, false), gbc);
        gbc.gridx = 1;
        khPanel.add(txtHoTenKH, gbc);

        gbc.gridy = 5; gbc.gridx = 0;
        khPanel.add(GiaoDienHoTro.taoLabel("Số ĐT:", GiaoDienHoTro.CHU_XAM, false), gbc);
        gbc.gridx = 1;
        khPanel.add(txtSdtKH, gbc);

        chkKhachMoi.addActionListener(e -> {
            if (e != null) {
                chuyenCheDoKhachHang();
            }
        });
        cboKhachHang.addActionListener(e -> {
            if (e != null && !chkKhachMoi.isSelected()) {
                KhachHangInfo kh = (KhachHangInfo) cboKhachHang.getSelectedItem();
                if (kh != null) {
                    txtMaKH.setText(kh.maKH);
                    txtHoTenKH.setText(kh.hoTen);
                    txtSdtKH.setText(kh.soDienThoai);
                    capNhatTomTatDonVe();
                }
            }
        });

        txtTomTatDonVe.setEditable(false);
        txtTomTatDonVe.setBackground(GiaoDienHoTro.NEN_TRANG);
        txtTomTatDonVe.setForeground(GiaoDienHoTro.CHU_DEN);
        txtTomTatDonVe.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtTomTatDonVe.setBorder(new EmptyBorder(8, 8, 8, 8));

        btnXacNhanBanVe.setBackground(GiaoDienHoTro.MAU_TRONG_THUONG);
        btnXacNhanBanVe.setForeground(Color.WHITE);
        btnXacNhanBanVe.setOpaque(true);
        btnXacNhanBanVe.setContentAreaFilled(true);
        btnXacNhanBanVe.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnXacNhanBanVe.setFocusPainted(false);
        btnXacNhanBanVe.addActionListener(e -> {
            if (e != null) {
                thucHienBanVe();
            }
        });

        rightPanel.add(khPanel, BorderLayout.NORTH);
        rightPanel.add(new JScrollPane(txtTomTatDonVe), BorderLayout.CENTER);
        rightPanel.add(btnXacNhanBanVe, BorderLayout.SOUTH);

        panel.add(leftPanel, BorderLayout.CENTER);
        panel.add(rightPanel, BorderLayout.EAST);
        return panel;
    }

    private JPanel taoChuThichDayDu() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 2));
        p.setBackground(GiaoDienHoTro.NEN_TRANG);
        p.add(taoOMau("Trống (Thường)", GiaoDienHoTro.MAU_TRONG_THUONG));
        p.add(taoOMau("Trống (VIP)", GiaoDienHoTro.MAU_TRONG_VIP));
        p.add(taoOMau("Đang chọn", GiaoDienHoTro.MAU_DANG_CHON));
        p.add(taoOMau("Đã đặt", GiaoDienHoTro.MAU_DA_DAT));
        p.add(taoOMau("Đã bán", GiaoDienHoTro.MAU_DA_BAN));
        p.add(taoOMau("Bảo trì", GiaoDienHoTro.MAU_BAO_TRI));
        return p;
    }

    private JPanel taoOMau(String ten, Color mau) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        p.setBackground(GiaoDienHoTro.NEN_TRANG);
        JPanel box = new JPanel();
        box.setPreferredSize(new Dimension(13, 13));
        box.setBackground(mau);
        box.setOpaque(true);
        box.setBorder(BorderFactory.createLineBorder(GiaoDienHoTro.CHU_DEN));
        JLabel lbl = GiaoDienHoTro.taoLabel(ten, GiaoDienHoTro.CHU_DEN, false);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        p.add(box);
        p.add(lbl);
        return p;
    }

    public void capNhatDanhSachSuat(List<SuatChieuInfo> dsSuat, String maPhongUuTien, String maLichChieuUuTien) {
        cboSuatBanVe.removeAllItems();
        SuatChieuInfo chon = null;
        for (SuatChieuInfo s : dsSuat) {
            cboSuatBanVe.addItem(s);
            if (chon == null && (s.maLichChieu.equalsIgnoreCase(maLichChieuUuTien) || s.maPhong.equalsIgnoreCase(maPhongUuTien))) {
                chon = s;
            }
        }
        if (chon == null && cboSuatBanVe.getItemCount() > 0) {
            chon = cboSuatBanVe.getItemAt(0);
        }
        if (chon != null) {
            cboSuatBanVe.setSelectedItem(chon);
            napSuatVaSoDoGhe(chon);
        }
    }

    public void chonSuatVaMoBanVe(SuatChieuInfo suat) {
        if (suat == null) {
            return;
        }
        cboSuatBanVe.setSelectedItem(suat);
        gheDangChon.clear();
        napSuatVaSoDoGhe(suat);
    }

    public void taiDanhSachKhachHang() {
        cboKhachHang.removeAllItems();
        String sql = "SELECT MaKH, HoTen, SoDienThoai FROM KhachHang ORDER BY HoTen ASC";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cboKhachHang.addItem(new KhachHangInfo(
                        rs.getString("MaKH"),
                        rs.getString("HoTen"),
                        rs.getString("SoDienThoai")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (cboKhachHang.getItemCount() == 0) {
            cboKhachHang.addItem(new KhachHangInfo("KH001", "Khách vãng lai", "0900000000"));
        }
        chuyenCheDoKhachHang();
    }

    private void chuyenCheDoKhachHang() {
        boolean taoMoi = chkKhachMoi.isSelected();
        cboKhachHang.setEnabled(!taoMoi);
        txtMaKH.setEditable(taoMoi);
        txtHoTenKH.setEditable(taoMoi);
        txtSdtKH.setEditable(taoMoi);

        if (taoMoi) {
            txtMaKH.setText("KH" + String.format("%04d", (int) (Math.random() * 9000) + 1000));
            txtHoTenKH.setText("");
            txtSdtKH.setText("");
        } else {
            KhachHangInfo kh = (KhachHangInfo) cboKhachHang.getSelectedItem();
            if (kh != null) {
                txtMaKH.setText(kh.maKH);
                txtHoTenKH.setText(kh.hoTen);
                txtSdtKH.setText(kh.soDienThoai);
            }
        }
        capNhatTomTatDonVe();
    }

    public void napSuatVaSoDoGhe(SuatChieuInfo suat) {
        this.suatDangBan = suat;
        mapGhePhong.clear();
        gheDaBanSuat.clear();
        gheDaDatSuat.clear();
        gheBaoTriPhong.clear();
        panelSoDoGhe.removeAll();
        panelSoDoGhe.setBackground(GiaoDienHoTro.NEN_NHE);

        if (suat == null) {
            return;
        }

        List<GheNgoi> dsGhe = gheNgoiDAO.getByPhong(suat.maPhong);
        for (GheNgoi g : dsGhe) {
            if (g == null || g.getViTriHienThi() == null || g.getViTriHienThi().isBlank()) {
                continue;
            }
            String viTri = g.getViTriHienThi().trim().toUpperCase();
            mapGhePhong.put(viTri, g);
            if ("BAO_TRI".equalsIgnoreCase(g.getTrangThai())) {
                gheBaoTriPhong.add(viTri);
            }
        }

        for (VeXemPhim ve : veXemPhimDAO.layTheoMaLichChieu(suat.maLichChieu)) {
            if (ve == null || ve.getMaSoGhe() == null || ve.getMaSoGhe().isBlank()) {
                continue;
            }
            String viTri = ve.getMaSoGhe().trim().toUpperCase();
            if ("DA_BAN".equalsIgnoreCase(ve.getTrangThai())) {
                gheDaBanSuat.add(viTri);
            } else if ("DA_DAT".equalsIgnoreCase(ve.getTrangThai())) {
                gheDaDatSuat.add(viTri);
            }
        }

        gheDangChon.removeIf(v -> gheDaBanSuat.contains(v) || gheDaDatSuat.contains(v) || gheBaoTriPhong.contains(v));

        int soGheMax = dsGhe.stream().mapToInt(GheNgoi::getSoGhe).max().orElse(8);
        Set<String> cacHang = new LinkedHashSet<>();
        for (String viTri : mapGhePhong.keySet()) {
            String hang = viTri.replaceAll("\\d+", "");
            if (!hang.isBlank()) {
                cacHang.add(hang);
            }
        }

        panelSoDoGhe.setLayout(new GridLayout(Math.max(cacHang.size(), 1), Math.max(soGheMax, 1), 8, 8));

        for (String hang : cacHang) {
            for (int cot = 1; cot <= soGheMax; cot++) {
                String viTri = hang + cot;
                GheNgoi g = mapGhePhong.get(viTri);
                if (g == null) {
                    panelSoDoGhe.add(Box.createGlue());
                    continue;
                }

                boolean daBan = gheDaBanSuat.contains(viTri);
                boolean daDat = gheDaDatSuat.contains(viTri);
                boolean baoTri = gheBaoTriPhong.contains(viTri);
                boolean dangChon = gheDangChon.contains(viTri);
                boolean isVip = "VIP".equalsIgnoreCase(g.getLoaiGhe());
                long gia = tinhGiaMotGhe(g, suat);

                JButton btn = new JButton(viTri);
                btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
                btn.setFocusPainted(false);
                btn.setOpaque(true);
                btn.setContentAreaFilled(true);
                btn.setBorderPainted(true);
                btn.setPreferredSize(new Dimension(58, 42));

                if (daBan) {
                    btn.setBackground(GiaoDienHoTro.MAU_DA_BAN);
                    btn.setForeground(Color.WHITE);
                    btn.setEnabled(false);
                    btn.setBorder(BorderFactory.createLineBorder(new Color(127, 29, 29), 1));
                    btn.setToolTipText(viTri + " - Đã bán");
                } else if (daDat) {
                    btn.setBackground(GiaoDienHoTro.MAU_DA_DAT);
                    btn.setForeground(Color.WHITE);
                    btn.setEnabled(false);
                    btn.setBorder(BorderFactory.createLineBorder(new Color(76, 29, 149), 1));
                    btn.setToolTipText(viTri + " - Đã đặt");
                } else if (baoTri) {
                    btn.setBackground(GiaoDienHoTro.MAU_BAO_TRI);
                    btn.setForeground(Color.WHITE);
                    btn.setEnabled(false);
                    btn.setBorder(BorderFactory.createLineBorder(GiaoDienHoTro.CHU_XAM, 1));
                    btn.setToolTipText(viTri + " - Bảo trì");
                } else if (dangChon) {
                    btn.setBackground(GiaoDienHoTro.MAU_DANG_CHON);
                    btn.setForeground(Color.WHITE);
                    btn.setBorder(BorderFactory.createLineBorder(GiaoDienHoTro.CHU_DEN, 2));
                    btn.setToolTipText(viTri + " (" + (isVip ? "VIP" : "Thường") + " - " + GiaoDienHoTro.dinhDangTien(gia) + ") - Đang chọn");
                } else {
                    btn.setBackground(isVip ? GiaoDienHoTro.MAU_TRONG_VIP : GiaoDienHoTro.MAU_TRONG_THUONG);
                    btn.setForeground(Color.WHITE);
                    btn.setBorder(BorderFactory.createLineBorder(isVip ? new Color(120, 53, 15) : new Color(20, 83, 45), 1));
                    btn.setToolTipText(viTri + " (" + (isVip ? "VIP" : "Thường") + " - " + GiaoDienHoTro.dinhDangTien(gia) + ") - Trống");
                }

                btn.addActionListener(e -> {
                    if (e == null) {
                        return;
                    }
                    if (gheDaBanSuat.contains(viTri) || gheDaDatSuat.contains(viTri) || gheBaoTriPhong.contains(viTri)) {
                        JOptionPane.showMessageDialog(ownerFrame, "Ghế " + viTri + " đã có người giữ hoặc đã bán.");
                        return;
                    }
                    if (gheDangChon.contains(viTri)) {
                        gheDangChon.remove(viTri);
                    } else {
                        gheDangChon.add(viTri);
                    }
                    napSuatVaSoDoGhe(suatDangBan);
                });

                panelSoDoGhe.add(btn);
            }
        }

        lblThongTinSuatBan.setText("Phim: " + suat.tenPhim
                + "  |  Phòng: " + suat.tenPhong + " (" + suat.maPhong + ")"
                + "  |  Ngày: " + suat.ngayChieu
                + "  |  Giờ: " + suat.gioBatDau + " - " + suat.gioKetThuc);

        long tongTien = tinhTongTienDangChon();
        lblTongTienTamTinh.setText("Ghế đang chọn: " + gheDangChon
                + "  |  Số ghế: " + gheDangChon.size()
                + "  |  Tổng tiền: " + GiaoDienHoTro.dinhDangTien(tongTien));

        capNhatTomTatDonVe();
        panelSoDoGhe.revalidate();
        panelSoDoGhe.repaint();
    }

    private long tinhGiaMotGhe(GheNgoi g, SuatChieuInfo suat) {
        if (g != null && "VIP".equalsIgnoreCase(g.getLoaiGhe())) {
            return suat != null ? suat.giaVip : 115_000L;
        }
        return suat != null ? suat.giaThuong : 90_000L;
    }

    private long tinhTongTienDangChon() {
        long tong = 0L;
        for (String viTri : gheDangChon) {
            tong += tinhGiaMotGhe(mapGhePhong.get(viTri), suatDangBan);
        }
        return tong;
    }

    private void capNhatTomTatDonVe() {
        if (suatDangBan == null) {
            txtTomTatDonVe.setText("");
            return;
        }
        long tongTien = tinhTongTienDangChon();
        txtTomTatDonVe.setText(
                "Rạp: " + GiaoDienHoTro.TEN_RAP + "\n" +
                "Phim: " + suatDangBan.tenPhim + "\n" +
                "Ngày chiếu: " + suatDangBan.ngayChieu + "\n" +
                "Giờ chiếu: " + suatDangBan.gioBatDau + " - " + suatDangBan.gioKetThuc + "\n" +
                "Phòng chiếu: " + suatDangBan.tenPhong + " (" + suatDangBan.maPhong + ")\n" +
                "Danh sách ghế: " + (gheDangChon.isEmpty() ? "(Chưa chọn)" : gheDangChon) + "\n" +
                "Giá vé: Thường " + GiaoDienHoTro.dinhDangTien(suatDangBan.giaThuong)
                        + " | VIP " + GiaoDienHoTro.dinhDangTien(suatDangBan.giaVip) + "\n" +
                "Tổng tiền: " + GiaoDienHoTro.dinhDangTien(tongTien) + "\n" +
                "Khách hàng: " + txtHoTenKH.getText().trim() + " (" + txtSdtKH.getText().trim() + ")"
        );
    }

    private void thucHienBanVe() {
        if (taiKhoanHienTai == null || !taiKhoanHienTai.duocBanVe()) {
            JOptionPane.showMessageDialog(ownerFrame, "Tài khoản hiện tại không có quyền thực hiện bán vé.");
            return;
        }
        if (suatDangBan == null) {
            JOptionPane.showMessageDialog(ownerFrame, "Vui lòng chọn lịch chiếu.");
            return;
        }
        if (gheDangChon.isEmpty()) {
            JOptionPane.showMessageDialog(ownerFrame, "Vui lòng chọn ít nhất một ghế trống.");
            return;
        }

        Set<String> gheBiTrung = new HashSet<>();
        for (VeXemPhim ve : veXemPhimDAO.layTheoMaLichChieu(suatDangBan.maLichChieu)) {
            if (ve != null && ("DA_BAN".equalsIgnoreCase(ve.getTrangThai()) || "DA_DAT".equalsIgnoreCase(ve.getTrangThai()))
                    && ve.getMaSoGhe() != null) {
                String g = ve.getMaSoGhe().trim().toUpperCase();
                if (gheDangChon.contains(g)) {
                    gheBiTrung.add(g);
                }
            }
        }
        if (!gheBiTrung.isEmpty()) {
            JOptionPane.showMessageDialog(ownerFrame, "Ghế " + gheBiTrung + " vừa được bán/đặt trên suất này. Đang tải lại sơ đồ.");
            napSuatVaSoDoGhe(suatDangBan);
            return;
        }

        String maKH = txtMaKH.getText().trim().toUpperCase();
        String hoTenKH = txtHoTenKH.getText().trim();
        String sdtKH = txtSdtKH.getText().trim();

        if (chkKhachMoi.isSelected()) {
            if (maKH.isEmpty() || hoTenKH.isEmpty() || sdtKH.isEmpty()) {
                JOptionPane.showMessageDialog(ownerFrame, "Vui lòng nhập đầy đủ Mã KH, Họ tên và Số điện thoại cho khách mới.");
                return;
            }
            if (!luuKhachHangMoi(maKH, hoTenKH, sdtKH)) {
                JOptionPane.showMessageDialog(ownerFrame, "Không thể lưu khách hàng mới vào CSDL.");
                return;
            }
            taiDanhSachKhachHang();
        } else if (maKH.isEmpty()) {
            maKH = "KH001";
        }

        long tongTien = tinhTongTienDangChon();
        int xacNhan = JOptionPane.showConfirmDialog(
                ownerFrame,
                "Xác nhận bán vé cho suất " + suatDangBan.maLichChieu
                        + "\nGhế: " + gheDangChon
                        + "\nTổng tiền: " + GiaoDienHoTro.dinhDangTien(tongTien) + "?",
                "Xác nhận giao dịch bán vé",
                JOptionPane.YES_NO_OPTION
        );
        if (xacNhan != JOptionPane.YES_OPTION) {
            return;
        }

        String maVeChinh = "VE" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
        List<String> gheDaLuu = new ArrayList<>();

        for (String viTri : gheDangChon) {
            GheNgoi g = mapGhePhong.get(viTri);
            long giaGhe = tinhGiaMotGhe(g, suatDangBan);
            String maGheDB = suatDangBan.maPhong + "-" + viTri;
            String maVeTungGhe = gheDangChon.size() == 1 ? maVeChinh : (maVeChinh + "-" + viTri);

            if (luuMotVeVaoCSDL(maVeTungGhe, suatDangBan.maLichChieu, maGheDB, maKH, taiKhoanHienTai.maTK, giaGhe)) {
                gheDaLuu.add(viTri);
            }
        }

        if (gheDaLuu.isEmpty()) {
            JOptionPane.showMessageDialog(ownerFrame, "Bán vé thất bại. Vui lòng kiểm tra dữ liệu suất chiếu/ghế trong CSDL.",
                    "Lỗi lưu vé", JOptionPane.ERROR_MESSAGE);
            return;
        }

        HoaDonVeInfo hoaDon = new HoaDonVeInfo(
                maVeChinh,
                GiaoDienHoTro.TEN_RAP,
                suatDangBan.tenPhim,
                suatDangBan.ngayChieu,
                suatDangBan.gioBatDau + " - " + suatDangBan.gioKetThuc,
                suatDangBan.tenPhong,
                String.join(", ", gheDaLuu),
                hoTenKH.isEmpty() ? "Khách lẻ" : hoTenKH,
                sdtKH.isEmpty() ? "-" : sdtKH,
                taiKhoanHienTai.hoTen,
                new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date()),
                tongTien,
                "DA_BAN"
        );

        gheDangChon.clear();
        napSuatVaSoDoGhe(suatDangBan);
        if (onBanVeThanhCong != null) {
            onBanVeThanhCong.run();
        }

        JOptionPane.showMessageDialog(ownerFrame, "Bán vé thành công! Mã vé: " + maVeChinh);
        hienThiCuaSoInVe(hoaDon);
    }

    private boolean luuKhachHangMoi(String maKH, String hoTen, String sdt) {
        String sql = "IF NOT EXISTS (SELECT 1 FROM KhachHang WHERE MaKH = ?) " +
                     "INSERT INTO KhachHang(MaKH, HoTen, SoDienThoai) VALUES(?, ?, ?)";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKH);
            ps.setString(2, maKH);
            ps.setString(3, hoTen);
            ps.setString(4, sdt);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean luuMotVeVaoCSDL(String maVe, String maLichChieu, String maGhe, String maKH, int maNV, long giaVe) {
        String sql = "INSERT INTO VeXemPhim(MaVe, MaLichChieu, MaGhe, MaKH, MaNV, GiaVe, NgayBan, TrangThai) " +
                     "VALUES(?, ?, ?, ?, ?, ?, GETDATE(), 'DA_BAN')";
        try (Connection conn = database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maVe);
            ps.setString(2, maLichChieu);
            ps.setString(3, maGhe);
            ps.setString(4, maKH);
            ps.setInt(5, maNV);
            ps.setBigDecimal(6, BigDecimal.valueOf(giaVe));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void hienThiCuaSoInVe(HoaDonVeInfo hd) {
        JDialog dialog = new JDialog(ownerFrame, "In Vé Xem Phim - " + hd.maVe, true);
        dialog.setSize(480, 460);
        dialog.setLocationRelativeTo(ownerFrame);
        dialog.setLayout(new BorderLayout(10, 10));

        JTextArea areaVe = new JTextArea();
        areaVe.setEditable(false);
        areaVe.setBackground(GiaoDienHoTro.NEN_TRANG);
        areaVe.setForeground(GiaoDienHoTro.CHU_DEN);
        areaVe.setFont(new Font("Consolas", Font.PLAIN, 12));
        areaVe.setBorder(new EmptyBorder(14, 16, 14, 16));
        areaVe.setText(dinhDangNoiDungVe(hd));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        actions.setBackground(GiaoDienHoTro.NEN_NHE);

        JButton btnInMayIn = GiaoDienHoTro.taoNut("In vé", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        JButton btnXuatFile = GiaoDienHoTro.taoNut("Xuất file (.txt)", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);
        JButton btnDong = GiaoDienHoTro.taoNut("Đóng", GiaoDienHoTro.NEN_NUT, GiaoDienHoTro.CHU_DEN);

        btnInMayIn.addActionListener(e -> {
            if (e != null) {
                try {
                    if (areaVe.print()) {
                        JOptionPane.showMessageDialog(dialog, "Đã gửi lệnh in vé.");
                    }
                } catch (PrinterException ex) {
                    JOptionPane.showMessageDialog(dialog, "Không thể in: " + ex.getMessage());
                }
            }
        });

        btnXuatFile.addActionListener(e -> {
            if (e != null) {
                xuatVeRaFile(dialog, hd);
            }
        });
        btnDong.addActionListener(e -> {
            if (e != null) {
                dialog.dispose();
            }
        });

        actions.add(btnInMayIn);
        actions.add(btnXuatFile);
        actions.add(btnDong);

        dialog.add(new JScrollPane(areaVe), BorderLayout.CENTER);
        dialog.add(actions, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private String dinhDangNoiDungVe(HoaDonVeInfo hd) {
        return "========================================\n" +
               "       " + hd.tenRap + "\n" +
               "           VÉ XEM PHIM ĐIỆN TỬ\n" +
               "========================================\n" +
               "Mã vé        : " + hd.maVe + "\n" +
               "Ngày bán     : " + hd.ngayBan + "\n" +
               "Phim         : " + hd.tenPhim + "\n" +
               "Ngày chiếu   : " + hd.ngayChieu + "\n" +
               "Giờ chiếu    : " + hd.gioChieu + "\n" +
               "Phòng chiếu  : " + hd.tenPhong + "\n" +
               "Số ghế       : " + hd.danhSachGhe + "\n" +
               "Khách hàng   : " + hd.tenKhachHang + " (" + hd.sdtKhachHang + ")\n" +
               "Nhân viên    : " + hd.tenNhanVien + "\n" +
               "Tổng tiền    : " + GiaoDienHoTro.dinhDangTien(hd.tongTien) + "\n" +
               "Trạng thái   : " + hd.trangThai + "\n" +
               "========================================\n" +
               "  Vui lòng giữ vé khi vào phòng chiếu!\n";
    }

    private void xuatVeRaFile(JDialog parent, HoaDonVeInfo hd) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(hd.maVe + "_VeXemPhim.txt"));
        if (chooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
            File f = chooser.getSelectedFile();
            try (Writer writer = new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8)) {
                writer.write(dinhDangNoiDungVe(hd));
                JOptionPane.showMessageDialog(parent, "Đã xuất vé thành công tại:\n" + f.getAbsolutePath());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(parent, "Lỗi xuất file: " + ex.getMessage());
            }
        }
    }
}
