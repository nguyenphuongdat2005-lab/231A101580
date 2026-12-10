<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Trang giao diện đăng nhập vào hệ thống quản lý bán vé xem phim trên web
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - Quản lý bán vé xem phim</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<div class="login-box">
    <h2>Đăng nhập hệ thống</h2>
    <% if (request.getAttribute("loiDangNhap") != null) { %>
        <div class="error"><%= request.getAttribute("loiDangNhap") %></div>
    <% } %>
    <form action="${pageContext.request.contextPath}/DangNhap" method="post">
        <div class="field">
            <label>Tên đăng nhập</label>
            <input type="text" name="tenDangNhap" required>
        </div>
        <div class="field">
            <label>Mật khẩu</label>
            <input type="password" name="matKhau" required>
        </div>
        <button type="submit" style="width:100%;">Đăng nhập</button>
    </form>
</div>
</body>
</html>
