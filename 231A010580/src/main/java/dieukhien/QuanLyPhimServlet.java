/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet điều phối các thao tác thêm, sửa, xóa, tìm kiếm và hiển thị danh sách phim
 */

package dieukhien;

import doituong.Phim;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.PhimDAO;
import java.io.IOException;

@WebServlet("/QuanLyPhim")
public class QuanLyPhimServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final PhimDAO phimDAO = new PhimDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("xoa".equals(action) && req.getParameter("id") != null) {
            phimDAO.xoa(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/QuanLyPhim");
            return;
        }
        if ("sua".equals(action) && req.getParameter("id") != null) {
            req.setAttribute("phimSua", phimDAO.timTheoId(Integer.parseInt(req.getParameter("id"))));
        }
        req.setAttribute("dsPhim", phimDAO.layTatCa());
        req.getRequestDispatcher("/WEB-INF/giaodien/quanlyphim.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String maStr = req.getParameter("maPhim");
        Phim p = new Phim();
        p.setTenPhim(req.getParameter("tenPhim"));
        p.setTheLoai(req.getParameter("theLoai"));
        p.setThoiLuong(Integer.parseInt(req.getParameter("thoiLuong")));
        p.setGioiHanTuoi(req.getParameter("gioiHanTuoi"));
        p.setMoTa(req.getParameter("moTa"));
        p.setTrangThai(req.getParameter("trangThai"));

        if (maStr == null || maStr.isEmpty()) {
            phimDAO.them(p);
        } else {
            p.setMaPhim(Integer.parseInt(maStr));
            phimDAO.capNhat(p);
        }
        resp.sendRedirect(req.getContextPath() + "/QuanLyPhim");
    }
}
