<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Giao diện quản lý thông tin khách hàng
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, doituong.KhachHang" %>
<%
    @SuppressWarnings("unchecked")
    List<KhachHang> dsKhachHang = (List<KhachHang>) request.getAttribute("dsKhachHang");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý khách hàng</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="panel">
            <h2>Thêm khách hàng</h2>
            <form action="${pageContext.request.contextPath}/QuanLyKhachHang" method="post">
                <div class="form-grid">
                    <input type="text" name="hoTen" placeholder="Họ tên khách hàng" required>
                    <input type="text" name="soDienThoai" placeholder="Số điện thoại" required>
                    <input type="email" name="email" placeholder="Email">
                    <input type="number" name="diemTichLuy" placeholder="Điểm tích lũy" value="0">
                </div>
                <button type="submit">Lưu khách hàng</button>
            </form>
        </div>

        <div class="panel">
            <h2>Danh sách khách hàng</h2>
            <table>
                <thead><tr><th>Mã</th><th>Họ tên</th><th>Số điện thoại</th><th>Email</th><th>Điểm tích lũy</th><th>Thao tác</th></tr></thead>
                <tbody>
                <% if (dsKhachHang != null) { for (KhachHang kh : dsKhachHang) { %>
                    <tr>
                        <td><%= kh.getMaKh() %></td>
                        <td><%= kh.getHoTen() %></td>
                        <td><%= kh.getSoDienThoai() %></td>
                        <td><%= kh.getEmail() != null ? kh.getEmail() : "" %></td>
                        <td><%= kh.getDiemTichLuy() %></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/QuanLyKhachHang?action=xoa&id=<%= kh.getMaKh() %>"
                               onclick="return confirm('Xóa khách hàng này?')">Xóa</a>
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
