<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Giao diện quản lý lịch chiếu phim theo từng phim và phòng chiếu
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, doituong.LichChieu, doituong.Phim, doituong.PhongChieu" %>
<%
    @SuppressWarnings("unchecked")
    List<LichChieu> dsLichChieu = (List<LichChieu>) request.getAttribute("dsLichChieu");
    @SuppressWarnings("unchecked")
    List<Phim> dsPhim = (List<Phim>) request.getAttribute("dsPhim");
    @SuppressWarnings("unchecked")
    List<PhongChieu> dsPhong = (List<PhongChieu>) request.getAttribute("dsPhong");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý lịch chiếu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="panel">
            <h2>Thêm lịch chiếu</h2>
            <form action="${pageContext.request.contextPath}/QuanLyLichChieu" method="post">
                <div class="form-grid">
                    <select name="maPhim" required>
                        <option value="">-- Chọn phim --</option>
                        <% if (dsPhim != null) { for (Phim p : dsPhim) { %>
                            <option value="<%= p.getMaPhim() %>"><%= p.getTenPhim() %></option>
                        <% } } %>
                    </select>
                    <select name="maPhong" required>
                        <option value="">-- Chọn phòng --</option>
                        <% if (dsPhong != null) { for (PhongChieu pc : dsPhong) { %>
                            <option value="<%= pc.getMaPhong() %>"><%= pc.getTenPhong() %></option>
                        <% } } %>
                    </select>
                    <input type="date" name="ngayChieu" required>
                    <input type="time" name="gioBatDau" required>
                    <input type="time" name="gioKetThuc" required>
                </div>
                <button type="submit">Thêm lịch chiếu</button>
            </form>
        </div>

        <div class="panel">
            <h2>Danh sách lịch chiếu</h2>
            <table>
                <thead><tr><th>Mã</th><th>Phim</th><th>Phòng</th><th>Ngày chiếu</th><th>Giờ chiếu</th><th>Thao tác</th></tr></thead>
                <tbody>
                <% if (dsLichChieu != null) { for (LichChieu lc : dsLichChieu) { %>
                    <tr>
                        <td><%= lc.getMaLc() %></td>
                        <td><%= lc.getTenPhim() %></td>
                        <td><%= lc.getTenPhong() %></td>
                        <td><%= lc.getNgayChieu() %></td>
                        <td><%= lc.getGioBatDau() %> - <%= lc.getGioKetThuc() %></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/QuanLyLichChieu?action=xoa&id=<%= lc.getMaLc() %>"
                               onclick="return confirm('Xóa lịch chiếu này?')">Xóa</a>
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
