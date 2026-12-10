<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Giao diện quản lý bảng giá vé xem phim
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, doituong.GiaVe" %>
<%
    @SuppressWarnings("unchecked")
    List<GiaVe> dsGiaVe = (List<GiaVe>) request.getAttribute("dsGiaVe");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý giá vé</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="panel">
            <h2>Thêm bảng giá vé</h2>
            <form action="${pageContext.request.contextPath}/QuanLyGiaVe" method="post">
                <div class="form-grid">
                    <input type="text" name="tenLoaiVe" placeholder="Tên loại vé" required>
                    <select name="loaiGhe">
                        <option value="THUONG">THUONG</option>
                        <option value="VIP">VIP</option>
                        <option value="DOI">DOI</option>
                    </select>
                    <select name="loaiNgay">
                        <option value="NGAY_THUONG">NGAY_THUONG</option>
                        <option value="CUOI_TUAN">CUOI_TUAN</option>
                    </select>
                    <input type="number" step="1000" name="donGia" placeholder="Đơn giá (VNĐ)" required>
                </div>
                <button type="submit">Thêm giá vé</button>
            </form>
        </div>

        <div class="panel">
            <h2>Danh sách giá vé</h2>
            <table>
                <thead><tr><th>Mã</th><th>Tên loại vé</th><th>Loại ghế</th><th>Loại ngày</th><th>Đơn giá</th><th>Thao tác</th></tr></thead>
                <tbody>
                <% if (dsGiaVe != null) { for (GiaVe gv : dsGiaVe) { %>
                    <tr>
                        <td><%= gv.getMaGia() %></td>
                        <td><%= gv.getTenLoaiVe() %></td>
                        <td><%= gv.getLoaiGhe() %></td>
                        <td><%= gv.getLoaiNgay() %></td>
                        <td><%= gv.getDonGia() %> đ</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/QuanLyGiaVe?action=xoa&id=<%= gv.getMaGia() %>"
                               onclick="return confirm('Xóa mức giá này?')">Xóa</a>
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
