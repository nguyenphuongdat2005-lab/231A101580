/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet điều phối các thao tác quản lý danh sách và trạng thái ghế ngồi theo phòng chiếu
 */
package dieukhien;

import doituong.GheNgoi;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.GheNgoiDAO;
import truyvandulieu.PhongChieuDAO;
import java.io.IOException;

@WebServlet("/QuanLyGheNgoi")
public class QuanLyGheNgoiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final GheNgoiDAO gheNgoiDAO = new GheNgoiDAO();
    private final PhongChieuDAO phongChieuDAO = new PhongChieuDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        var dsPhong = phongChieuDAO.layTatCa();
        int maPhong = 0;
        if (req.getParameter("maPhong") != null) {
            maPhong = Integer.parseInt(req.getParameter("maPhong"));
        } else if (!dsPhong.isEmpty()) {
            maPhong = dsPhong.get(0).getMaPhong();
        }

        req.setAttribute("dsPhong", dsPhong);
        req.setAttribute("maPhongChon", maPhong);
        req.setAttribute("dsGhe", maPhong > 0 ? gheNgoiDAO.layTheoPhong(maPhong) : null);
        req.getRequestDispatcher("/WEB-INF/giaodien/quanlyghengoi.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String mode = req.getParameter("mode");
        int maPhong = Integer.parseInt(req.getParameter("maPhong"));

        if ("capnhat".equals(mode)) {
            int maGhe = Integer.parseInt(req.getParameter("maGhe"));
            gheNgoiDAO.capNhatTrangThai(maGhe, req.getParameter("loaiGhe"), req.getParameter("trangThai"));
        } else {
            GheNgoi g = new GheNgoi();
            g.setMaPhong(maPhong);
            g.setMaSoGhe(req.getParameter("maSoGhe"));
            g.setLoaiGhe(req.getParameter("loaiGhe"));
            g.setTrangThai(req.getParameter("trangThai"));
            gheNgoiDAO.them(g);
        }
        resp.sendRedirect(req.getContextPath() + "/QuanLyGheNgoi?maPhong=" + maPhong);
    }
}
