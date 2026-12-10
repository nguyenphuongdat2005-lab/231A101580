/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet xử lý xác thực thông tin đăng nhập, khởi tạo session và điều hướng người dùng
 */

package dieukhien;

import doituong.TaiKhoan;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import truyvandulieu.TaiKhoanDAO;
import java.io.IOException;

@WebServlet("/DangNhap")
public class DangNhapServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/dangnhap.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String tenDangNhap = req.getParameter("tenDangNhap");
        String matKhau = req.getParameter("matKhau");

        TaiKhoan tk = taiKhoanDAO.dangNhap(tenDangNhap, matKhau);
        if (tk != null) {
            HttpSession session = req.getSession(true);
            session.setAttribute("taiKhoanDangNhap", tk);
            resp.sendRedirect(req.getContextPath() + "/ThongKeBaoCao");
        } else {
            req.setAttribute("loiDangNhap", "Tên đăng nhập hoặc mật khẩu không đúng, hoặc tài khoản đã bị khóa.");
            req.getRequestDispatcher("/dangnhap.jsp").forward(req, resp);
        }
    }
}
