/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet điều phối các thao tác quản lý thông tin phòng chiếu phim
 */

package dieukhien;

import doituong.PhongChieu;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.PhongChieuDAO;
import java.io.IOException;

@WebServlet("/QuanLyPhongChieu")
public class QuanLyPhongChieuServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final PhongChieuDAO phongChieuDAO = new PhongChieuDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("xoa".equals(action) && req.getParameter("id") != null) {
            phongChieuDAO.xoa(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/QuanLyPhongChieu");
            return;
        }
        req.setAttribute("dsPhong", phongChieuDAO.layTatCa());
        req.getRequestDispatcher("/WEB-INF/giaodien/quanlyphongchieu.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String maStr = req.getParameter("maPhong");
        PhongChieu pc = new PhongChieu();
        pc.setTenPhong(req.getParameter("tenPhong"));
        pc.setSoHang(Integer.parseInt(req.getParameter("soHang")));
        pc.setSoCot(Integer.parseInt(req.getParameter("soCot")));
        pc.setTrangThai(req.getParameter("trangThai"));

        if (maStr == null || maStr.isEmpty()) {
            phongChieuDAO.them(pc);
        } else {
            pc.setMaPhong(Integer.parseInt(maStr));
            phongChieuDAO.capNhat(pc);
        }
        resp.sendRedirect(req.getContextPath() + "/QuanLyPhongChieu");
    }
}
