/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet điều phối các thao tác đặt vé, bán vé, hủy vé và xem danh sách vé xem phim
 */
package dieukhien;

import doituong.GiaVe;
import doituong.TaiKhoan;
import doituong.VeXemPhim;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.GiaVeDAO;
import truyvandulieu.KhachHangDAO;
import truyvandulieu.LichChieuDAO;
import truyvandulieu.VeXemPhimDAO;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/QuanLyVe")
public class QuanLyVeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final VeXemPhimDAO veDAO = new VeXemPhimDAO();
    private final LichChieuDAO lichChieuDAO = new LichChieuDAO();
    private final KhachHangDAO khachHangDAO = new KhachHangDAO();
    private final GiaVeDAO giaVeDAO = new GiaVeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("huy".equals(action) && req.getParameter("id") != null) {
            veDAO.huyVe(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/QuanLyVe");
            return;
        }
        req.setAttribute("dsVe", veDAO.layTatCa());
        req.setAttribute("dsLichChieu", lichChieuDAO.layTatCa());
        req.setAttribute("dsKhachHang", khachHangDAO.layTatCa());
        req.setAttribute("dsGiaVe", giaVeDAO.layTatCa());
        req.getRequestDispatcher("/WEB-INF/giaodien/quanlyve.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        TaiKhoan tk = (TaiKhoan) req.getSession().getAttribute("taiKhoanDangNhap");
        int maLc = Integer.parseInt(req.getParameter("maLc"));
        int maGhe = Integer.parseInt(req.getParameter("maGhe"));
        int maGia = Integer.parseInt(req.getParameter("maGia"));
        String maKhStr = req.getParameter("maKh");

        GiaVe gv = giaVeDAO.timTheoId(maGia);
        BigDecimal gia = (gv != null) ? gv.getDonGia() : BigDecimal.ZERO;

        VeXemPhim v = new VeXemPhim();
        v.setMaLc(maLc);
        v.setMaGhe(maGhe);
        v.setMaKh((maKhStr == null || maKhStr.isEmpty()) ? null : Integer.parseInt(maKhStr));
        v.setMaGia(maGia);
        v.setMaTk(tk.getMaTk());
        v.setGiaThanhToan(gia);

        boolean ok = veDAO.datVe(v);
        if (!ok) {
            req.setAttribute("loiDatVe", "Ghế này đã được đặt cho suất chiếu đã chọn hoặc xảy ra lỗi!");
            req.setAttribute("dsVe", veDAO.layTatCa());
            req.setAttribute("dsLichChieu", lichChieuDAO.layTatCa());
            req.setAttribute("dsKhachHang", khachHangDAO.layTatCa());
            req.setAttribute("dsGiaVe", giaVeDAO.layTatCa());
            req.getRequestDispatcher("/WEB-INF/giaodien/quanlyve.jsp").forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/QuanLyVe");
    }
}
