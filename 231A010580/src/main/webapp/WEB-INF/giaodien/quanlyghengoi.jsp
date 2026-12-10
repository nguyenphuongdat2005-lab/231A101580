<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Giao diện quản lý sơ đồ, danh sách và trạng thái ghế ngồi theo phòng chiếu
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, doituong.PhongChieu, doituong.GheNgoi" %>
<%
    @SuppressWarnings("unchecked")
    List<PhongChieu> dsPhong = (List<PhongChieu>) request.getAttribute("dsPhong");
    @SuppressWarnings("unchecked")
    List<GheNgoi> dsGhe = (List<GheNgoi>) request.getAttribute("dsGhe");
    Integer maPhongChon = (Integer) request.getAttribute("maPhongChon");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý ghế ngồi</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="panel">
            <h2>Chọn phòng chiếu</h2>
            <form action="${pageContext.request.contextPath}/QuanLyGheNgoi" method="get">
                <select name="maPhong" onchange="this.form.submit()">
                    <% if (dsPhong != null) { for (PhongChieu pc : dsPhong) { %>
                        <option value="<%= pc.getMaPhong() %>" <%= (maPhongChon != null && maPhongChon == pc.getMaPhong()) ? "selected" : "" %>>
                            <%= pc.getTenPhong() %>
                        </option>
                    <% } } %>
                </select>
            </form>
        </div>

        <div class="panel">
            <h2>Thêm ghế ngồi</h2>
            <form action="${pageContext.request.contextPath}/QuanLyGheNgoi" method="post">
                <input type="hidden" name="maPhong" value="<%= maPhongChon != null ? maPhongChon : 0 %>">
                <div class="form-grid">
                    <input type="text" name="maSoGhe" placeholder="Mã ghế (VD: A1)" required>
                    <select name="loaiGhe">
                        <option value="THUONG">THUONG</option>
                        <option value="VIP">VIP</option>
                        <option value="DOI">DOI</option>
                    </select>
                    <select name="trangThai">
                        <option value="TRONG">TRONG</option>
                        <option value="BAO_TRI">BAO_TRI</option>
                    </select>
                </div>
                <button type="submit">Thêm ghế</button>
            </form>
        </div>

        <div class="panel">
            <h2>Danh sách ghế</h2>
            <table>
                <thead><tr><th>Mã ghế</th><th>Số ghế</th><th>Loại ghế</th><th>Trạng thái</th></tr></thead>
                <tbody>
                <% if (dsGhe != null) { for (GheNgoi g : dsGhe) { %>
                    <tr>
                        <td><%= g.getMaGhe() %></td>
                        <td><%= g.getMaSoGhe() %></td>
                        <td><%= g.getLoaiGhe() %></td>
                        <td><%= g.getTrangThai() %></td>
                    </tr>
                <% } } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>
