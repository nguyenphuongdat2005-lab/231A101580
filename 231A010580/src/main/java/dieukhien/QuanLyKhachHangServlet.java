/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet điều phối các thao tác thêm, sửa, xóa và quản lý thông tin khách hàng
 */

package dieukhien;

import doituong.KhachHang;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.KhachHangDAO;
import java.io.IOException;

@WebServlet("/QuanLyKhachHang")
public class QuanLyKhachHangServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final KhachHangDAO khachHangDAO = new KhachHangDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("xoa".equals(action) && req.getParameter("id") != null) {
            khachHangDAO.xoa(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/QuanLyKhachHang");
            return;
        }
        req.setAttribute("dsKhachHang", khachHangDAO.layTatCa());
        req.getRequestDispatcher("/WEB-INF/giaodien/quanlykhachhang.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String maStr = req.getParameter("maKh");
        KhachHang kh = new KhachHang();
        kh.setHoTen(req.getParameter("hoTen"));
        kh.setSoDienThoai(req.getParameter("soDienThoai"));
        kh.setEmail(req.getParameter("email"));
        String diemStr = req.getParameter("diemTichLuy");
        kh.setDiemTichLuy((diemStr == null || diemStr.isEmpty()) ? 0 : Integer.parseInt(diemStr));

        if (maStr == null || maStr.isEmpty()) {
            khachHangDAO.them(kh);
        } else {
            kh.setMaKh(Integer.parseInt(maStr));
            khachHangDAO.capNhat(kh);
        }
        resp.sendRedirect(req.getContextPath() + "/QuanLyKhachHang");
    }
}
