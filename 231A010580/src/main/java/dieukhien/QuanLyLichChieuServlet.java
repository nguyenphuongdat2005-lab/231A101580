/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet điều phối các thao tác lập, cập nhật, xóa và tra cứu lịch chiếu phim
 */
package dieukhien;

import doituong.LichChieu;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.LichChieuDAO;
import truyvandulieu.PhimDAO;
import truyvandulieu.PhongChieuDAO;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

@WebServlet("/QuanLyLichChieu")
public class QuanLyLichChieuServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final LichChieuDAO lichChieuDAO = new LichChieuDAO();
    private final PhimDAO phimDAO = new PhimDAO();
    private final PhongChieuDAO phongChieuDAO = new PhongChieuDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("xoa".equals(action) && req.getParameter("id") != null) {
            lichChieuDAO.xoa(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/QuanLyLichChieu");
            return;
        }
        req.setAttribute("dsLichChieu", lichChieuDAO.layTatCa());
        req.setAttribute("dsPhim", phimDAO.layTatCa());
        req.setAttribute("dsPhong", phongChieuDAO.layTatCa());
        req.getRequestDispatcher("/WEB-INF/giaodien/quanlylichchieu.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        LichChieu lc = new LichChieu();
        lc.setMaPhim(Integer.parseInt(req.getParameter("maPhim")));
        lc.setMaPhong(Integer.parseInt(req.getParameter("maPhong")));
        lc.setNgayChieu(Date.valueOf(req.getParameter("ngayChieu")));

        String batDau = req.getParameter("gioBatDau");
        String ketThuc = req.getParameter("gioKetThuc");
        if (batDau.length() == 5) batDau += ":00";
        if (ketThuc.length() == 5) ketThuc += ":00";

        lc.setGioBatDau(Time.valueOf(batDau));
        lc.setGioKetThuc(Time.valueOf(ketThuc));

        lichChieuDAO.them(lc);
        resp.sendRedirect(req.getContextPath() + "/QuanLyLichChieu");
    }
}
