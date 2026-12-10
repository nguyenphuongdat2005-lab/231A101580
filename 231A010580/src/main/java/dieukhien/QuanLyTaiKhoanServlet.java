/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet điều phối các thao tác quản lý tài khoản người dùng và phân quyền hệ thống
 */
package dieukhien;

import doituong.TaiKhoan;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.TaiKhoanDAO;
import java.io.IOException;
import java.util.List;

@WebServlet("/QuanLyTaiKhoan")
public class QuanLyTaiKhoanServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String idParam = req.getParameter("id");

        if ("xoa".equals(action) && idParam != null) {
            int idXoa = Integer.parseInt(idParam);
            TaiKhoan tkHienTai = (TaiKhoan) req.getSession().getAttribute("taiKhoanDangNhap");
            if (tkHienTai != null && tkHienTai.getMaTk() == idXoa) {
                req.setAttribute("loiThaoTac", "Không thể xóa tài khoản đang đăng nhập.");
            } else if (!taiKhoanDAO.xoa(idXoa)) {
                req.setAttribute("loiThaoTac", "Không thể xóa tài khoản (có thể đã phát sinh dữ liệu vé).");
            } else {
                req.setAttribute("thongBao", "Đã xóa tài khoản thành công.");
            }
        }

        List<TaiKhoan> dsTaiKhoan = taiKhoanDAO.layTatCa();
        if ("sua".equals(action) && idParam != null) {
            int idSua = Integer.parseInt(idParam);
            for (TaiKhoan item : dsTaiKhoan) {
                if (item.getMaTk() == idSua) {
                    req.setAttribute("tkSua", item);
                    break;
                }
            }
        }

        req.setAttribute("dsTaiKhoan", dsTaiKhoan);
        req.getRequestDispatcher("/WEB-INF/giaodien/quanlytaikhoan.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String maStr = req.getParameter("maTk");
        TaiKhoan tk = new TaiKhoan();
        tk.setTenDangNhap(req.getParameter("tenDangNhap").trim());
        tk.setMatKhau(req.getParameter("matKhau"));
        tk.setHoTen(req.getParameter("hoTen").trim());
        tk.setVaiTro(req.getParameter("vaiTro"));
        tk.setTrangThai("1".equals(req.getParameter("trangThai")) || "true".equals(req.getParameter("trangThai")));

        boolean ok;
        if (maStr == null || maStr.isEmpty()) {
            ok = taiKhoanDAO.them(tk);
        } else {
            tk.setMaTk(Integer.parseInt(maStr));
            ok = taiKhoanDAO.capNhat(tk);
        }

        if (!ok) {
            req.setAttribute("loiThaoTac", "Thao tác thất bại. Kiểm tra lại tên đăng nhập có bị trùng không.");
            req.setAttribute("dsTaiKhoan", taiKhoanDAO.layTatCa());
            req.getRequestDispatcher("/WEB-INF/giaodien/quanlytaikhoan.jsp").forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/QuanLyTaiKhoan");
    }
}
