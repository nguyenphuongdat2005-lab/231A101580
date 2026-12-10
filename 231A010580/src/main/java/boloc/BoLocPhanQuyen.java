/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng : kiểm tra trạng thái đăng nhập và phân quyền người dùng trước khi truy cập các tài nguyên/chức năng được bảo vệ trên web
 */

package boloc;

import doituong.TaiKhoan;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class BoLocPhanQuyen implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String uri = req.getRequestURI();
        String ctx = req.getContextPath();
        String path = uri.substring(ctx.length());

        // Cho phép truy cập trang đăng nhập, servlet đăng nhập và tài nguyên tĩnh
        if (path.equals("/") || path.equals("/dangnhap.jsp") || path.equals("/DangNhap")
                || path.startsWith("/tainguyen/")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        TaiKhoan tk = (session != null) ? (TaiKhoan) session.getAttribute("taiKhoanDangNhap") : null;

        if (tk == null) {
            resp.sendRedirect(ctx + "/dangnhap.jsp");
            return;
        }

        // Chỉ ADMIN mới được quản lý tài khoản và giá vé
        if ((path.startsWith("/QuanLyTaiKhoan") || path.startsWith("/QuanLyGiaVe"))
                && !"ADMIN".equalsIgnoreCase(tk.getVaiTro())) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Bạn không có quyền truy cập chức năng này.");
            return;
        }

        chain.doFilter(request, response);
    }
}
