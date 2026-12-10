/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet điều phối các thao tác thiết lập, cập nhật và quản lý bảng giá vé.
 */

package dieukhien;

import doituong.GiaVe;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.GiaVeDAO;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/QuanLyGiaVe")
public class QuanLyGiaVeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final GiaVeDAO giaVeDAO = new GiaVeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("xoa".equals(action) && req.getParameter("id") != null) {
            giaVeDAO.xoa(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/QuanLyGiaVe");
            return;
        }
        req.setAttribute("dsGiaVe", giaVeDAO.layTatCa());
        req.getRequestDispatcher("/WEB-INF/giaodien/quanlygiave.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String maStr = req.getParameter("maGia");
        GiaVe gv = new GiaVe();
        gv.setTenLoaiVe(req.getParameter("tenLoaiVe"));
        gv.setLoaiGhe(req.getParameter("loaiGhe"));
        gv.setLoaiNgay(req.getParameter("loaiNgay"));
        gv.setDonGia(new BigDecimal(req.getParameter("donGia")));

        if (maStr == null || maStr.isEmpty()) {
            giaVeDAO.them(gv);
        } else {
            gv.setMaGia(Integer.parseInt(maStr));
            giaVeDAO.capNhat(gv);
        }
        resp.sendRedirect(req.getContextPath() + "/QuanLyGiaVe");
    }
}
