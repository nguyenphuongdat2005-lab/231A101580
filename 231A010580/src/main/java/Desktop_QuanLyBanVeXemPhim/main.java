/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Lớp khởi chạy chính của ứng dụng Desktop quản lý bán vé xem phimm
 */

package Desktop_QuanLyBanVeXemPhim;

import doituong.GheNgoi;
import doituong.VeXemPhim;
import truyvandulieu.GheNgoiDAO;
import truyvandulieu.VeXemPhimDAO;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class main {
    private final GheNgoiDAO gheNgoiDAO = new GheNgoiDAO();
    private final VeXemPhimDAO veXemPhimDAO = new VeXemPhimDAO();

    private Map<String, GheNgoi> mapGheHienTai = new HashMap<>();
    private Set<String> tapHopSoGheHienTai = new HashSet<>();

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        main ungDung = new main();
        ungDung.khoiChay("P01", "LC003");
        ungDung.moCuaSo("P01", "LC003");
    }

    public void moCuaSo(String maPhong, String maLichChieu) {
        SwingUtilities.invokeLater(() -> {
            CuaSoQuanLyGheVaVe cuaSo = new CuaSoQuanLyGheVaVe(maPhong, maLichChieu);
            cuaSo.setVisible(true);
        });
    }

    public void khoiChay(String maPhong, String maLichChieu) {
        xuLyDanhSachGhe(maPhong);
        inDanhSachGheDaBanTheoSuat(maLichChieu);
        datLaiTrangThai();
    }

    public void xuLyDanhSachGhe(String maPhong) {
        List<GheNgoi> danhSachGhe = gheNgoiDAO.getByPhong(maPhong);
        if (danhSachGhe == null || danhSachGhe.isEmpty()) {
            System.out.println("Phòng chiếu " + maPhong + " chưa có ghế ngồi.");
            return;
        }

        int soGheLonNhat = danhSachGhe.stream()
                .mapToInt(GheNgoi::getSoGhe)
                .max()
                .orElse(0);

        Map<String, GheNgoi> mapGhe = new HashMap<>();
        Set<String> tapHopGhe = new HashSet<>();

        for (GheNgoi ghe : danhSachGhe) {
            if (ghe == null) {
                continue;
            }
            String viTri = ghe.getViTriHienThi();
            if (viTri != null && !viTri.isBlank()) {
                mapGhe.put(viTri.trim().toUpperCase(), ghe);
            }
            tapHopGhe.add(String.valueOf(ghe.getSoGhe()));
        }

        this.mapGheHienTai = mapGhe;
        this.tapHopSoGheHienTai = tapHopGhe;

        System.out.println("Phòng " + maPhong
                + " | Tổng ghế: " + danhSachGhe.size()
                + " | Số ghế lớn nhất: " + soGheLonNhat
                + " | Số mục Map: " + mapGhe.size()
                + " | Số phần tử Set: " + tapHopGhe.size());
    }

    public GheNgoi timGheTheoViTri(String viTri) {
        if (viTri == null || viTri.isBlank()) {
            return null;
        }
        return mapGheHienTai.get(viTri.trim().toUpperCase());
    }

    public void inDanhSachGheDaBanTheoSuat(String maLichChieu) {
        Set<String> gheDaBan = new HashSet<>();
        for (VeXemPhim ve : veXemPhimDAO.layTheoMaLichChieu(maLichChieu)) {
            if (ve != null
                    && "DA_BAN".equalsIgnoreCase(ve.getTrangThai())
                    && ve.getMaSoGhe() != null
                    && !ve.getMaSoGhe().isBlank()) {
                gheDaBan.add(ve.getMaSoGhe().trim().toUpperCase());
            }
        }
        System.out.println("Suất chiếu " + maLichChieu + " - Ghế đã bán: " + gheDaBan);
    }

    public void datLaiTrangThai() {
        mapGheHienTai.clear();
        tapHopSoGheHienTai.clear();
    }
}
