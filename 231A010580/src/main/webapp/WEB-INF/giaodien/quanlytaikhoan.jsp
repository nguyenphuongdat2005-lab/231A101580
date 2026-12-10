<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Giao diện quản lý tài khoản người dùng và phân quyền trên hệ thống
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, doituong.TaiKhoan" %>
<%
    @SuppressWarnings("unchecked")
    List<TaiKhoan> dsTaiKhoan = (List<TaiKhoan>) request.getAttribute("dsTaiKhoan");
    TaiKhoan tkSua = (TaiKhoan) request.getAttribute("tkSua");
    TaiKhoan tkHienTai = (TaiKhoan) session.getAttribute("taiKhoanDangNhap");
    String thongBao = (String) request.getAttribute("thongBao");
    String loiThaoTac = (String) request.getAttribute("loiThaoTac");
    boolean dangSua = (tkSua != null);
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý tài khoản</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="panel">
            <h2><%= dangSua ? "Cập nhật tài khoản #" + tkSua.getMaTk() : "Thêm tài khoản" %></h2>

            <% if (thongBao != null) { %>
                <div style="color:#166534;background:#dcfce7;padding:10px;border-radius:5px;margin-bottom:12px;">
                    <%= thongBao %>
                </div>
            <% } %>

            <% if (loiThaoTac != null) { %>
                <div class="error"><%= loiThaoTac %></div>
            <% } %>

            <form action="${pageContext.request.contextPath}/QuanLyTaiKhoan" method="post">
                <% if (dangSua) { %>
                    <input type="hidden" name="maTk" value="<%= tkSua.getMaTk() %>">
                <% } %>
                <div class="form-grid">
                    <input type="text" name="tenDangNhap" placeholder="Tên đăng nhập" required
                           value="<%= dangSua ? tkSua.getTenDangNhap() : "" %>"
                           <%= dangSua ? "readonly" : "" %>>

                    <input type="password" name="matKhau"
                           placeholder="<%= dangSua ? "Mật khẩu mới (để trống nếu giữ nguyên)" : "Mật khẩu" %>"
                           <%= dangSua ? "" : "required" %>>

                    <input type="text" name="hoTen" placeholder="Họ tên" required
                           value="<%= dangSua ? tkSua.getHoTen() : "" %>">

                    <select name="vaiTro">
                        <option value="NHAN_VIEN" <%= (dangSua && "NHAN_VIEN".equals(tkSua.getVaiTro())) ? "selected" : "" %>>NHAN_VIEN</option>
                        <option value="ADMIN" <%= (dangSua && "ADMIN".equals(tkSua.getVaiTro())) ? "selected" : "" %>>ADMIN</option>
                    </select>

                    <select name="trangThai">
                        <option value="1" <%= (!dangSua || tkSua.isTrangThai()) ? "selected" : "" %>>Hoạt động</option>
                        <option value="0" <%= (dangSua && !tkSua.isTrangThai()) ? "selected" : "" %>>Khóa</option>
                    </select>
                </div>

                <button type="submit"><%= dangSua ? "Lưu cập nhật" : "Tạo tài khoản" %></button>
                <% if (dangSua) { %>
                    <a href="${pageContext.request.contextPath}/QuanLyTaiKhoan" style="margin-left:10px;">Hủy sửa</a>
                <% } %>
            </form>
        </div>

        <div class="panel">
            <h2>Danh sách tài khoản</h2>
            <table>
                <thead>
                <tr>
                    <th>Mã</th>
                    <th>Tên đăng nhập</th>
                    <th>Họ tên</th>
                    <th>Vai trò</th>
                    <th>Trạng thái</th>
                    <th>Thao tác</th>
                </tr>
                </thead>
                <tbody>
                <% if (dsTaiKhoan != null) { for (TaiKhoan tk : dsTaiKhoan) {
                       boolean laChinhMinh = (tkHienTai != null && tkHienTai.getMaTk() == tk.getMaTk());
                %>
                    <tr>
                        <td><%= tk.getMaTk() %></td>
                        <td><%= tk.getTenDangNhap() %></td>
                        <td><%= tk.getHoTen() %></td>
                        <td><%= tk.getVaiTro() %></td>
                        <td><%= tk.isTrangThai() ? "Hoạt động" : "Bị khóa" %></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/QuanLyTaiKhoan?action=sua&id=<%= tk.getMaTk() %>">Sửa</a>
                            <% if (!laChinhMinh) { %>
                                | <a href="${pageContext.request.contextPath}/QuanLyTaiKhoan?action=xoa&id=<%= tk.getMaTk() %>"
                                     onclick="return confirm('Xóa tài khoản <%= tk.getTenDangNhap() %>?')">Xóa</a>
                            <% } %>
                        </td>
                    </tr>
                <% } } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>
