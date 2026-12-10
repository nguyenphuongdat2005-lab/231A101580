/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Servlet tổng hợp số liệu thống kê doanh thu, vé bán ra và chuyển dữ liệu sang trang báo cáo
 */
package dieukhien;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import truyvandulieu.ThongKeDAO;
import java.io.IOException;

@WebServlet("/ThongKeBaoCao")
public class ThongKeBaoCaoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ThongKeDAO thongKeDAO = new ThongKeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("tongDoanhThu", thongKeDAO.tinhTongDoanhThu());
        req.setAttribute("tongVeDaBan", thongKeDAO.demTongVeDaBan());
        req.setAttribute("tongPhim", thongKeDAO.demTongPhim());
        req.setAttribute("tongKhachHang", thongKeDAO.demTongKhachHang());
        req.getRequestDispatcher("/WEB-INF/giaodien/trangchuthongke.jsp").forward(req, resp);
    }
}
