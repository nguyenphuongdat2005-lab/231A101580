<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Giao diện quản lý vé xem phim và thao tác bán/tra cứu vé
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, doituong.VeXemPhim, doituong.LichChieu, doituong.KhachHang, doituong.GiaVe" %>
<%
    @SuppressWarnings("unchecked")
    List<VeXemPhim> dsVe = (List<VeXemPhim>) request.getAttribute("dsVe");
    @SuppressWarnings("unchecked")
    List<LichChieu> dsLichChieu = (List<LichChieu>) request.getAttribute("dsLichChieu");
    @SuppressWarnings("unchecked")
    List<KhachHang> dsKhachHang = (List<KhachHang>) request.getAttribute("dsKhachHang");
    @SuppressWarnings("unchecked")
    List<GiaVe> dsGiaVe = (List<GiaVe>) request.getAttribute("dsGiaVe");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý bán vé</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="panel">
            <h2>Đặt / Xuất vé xem phim</h2>
            <% if (request.getAttribute("loiDatVe") != null) { %>
                <div class="error"><%= request.getAttribute("loiDatVe") %></div>
            <% } %>
            <form action="${pageContext.request.contextPath}/QuanLyVe" method="post">
                <div class="form-grid">
                    <select name="maLc" required>
                        <option value="">-- Chọn lịch chiếu --</option>
                        <% if (dsLichChieu != null) { for (LichChieu lc : dsLichChieu) { %>
                            <option value="<%= lc.getMaLc() %>">#<%= lc.getMaLc() %> - <%= lc.getTenPhim() %> (<%= lc.getNgayChieu() %> <%= lc.getGioBatDau() %>)</option>
                        <% } } %>
                    </select>
                    <input type="number" name="maGhe" placeholder="Mã ghế (ma_ghe)" required>
                    <select name="maGia" required>
                        <option value="">-- Chọn loại giá vé --</option>
                        <% if (dsGiaVe != null) { for (GiaVe gv : dsGiaVe) { %>
                            <option value="<%= gv.getMaGia() %>"><%= gv.getTenLoaiVe() %> - <%= gv.getDonGia() %> đ</option>
                        <% } } %>
                    </select>
                    <select name="maKh">
                        <option value="">-- Khách vãng lai --</option>
                        <% if (dsKhachHang != null) { for (KhachHang kh : dsKhachHang) { %>
                            <option value="<%= kh.getMaKh() %>"><%= kh.getHoTen() %> (<%= kh.getSoDienThoai() %>)</option>
                        <% } } %>
                    </select>
                </div>
                <button type="submit">Xuất vé</button>
            </form>
        </div>

        <div class="panel">
            <h2>Danh sách vé đã xuất</h2>
            <table>
                <thead>
                <tr><th>Mã vé</th><th>Phim</th><th>Phòng</th><th>Mã ghế</th><th>Khách hàng</th><th>Giá</th><th>Trạng thái</th><th>Thao tác</th></tr>
                </thead>
                <tbody>
                <% if (dsVe != null) { for (VeXemPhim v : dsVe) { %>
                    <tr>
                        <td><%= v.getMaVe() %></td>
                        <td><%= v.getTenPhim() %></td>
                        <td><%= v.getTenPhong() %></td>
                        <td><%= v.getMaSoGhe() %></td>
                        <td><%= v.getTenKhachHang() != null ? v.getTenKhachHang() : "Khách lẻ" %></td>
                        <td><%= v.getGiaThanhToan() %> đ</td>
                        <td><%= v.getTrangThai() %></td>
                        <td>
                            <% if ("DA_BAN".equals(v.getTrangThai())) { %>
                                <a href="${pageContext.request.contextPath}/QuanLyVe?action=huy&id=<%= v.getMaVe() %>"
                                   onclick="return confirm('Hủy vé này?')">Hủy vé</a>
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
