<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Giao diện quản lý danh sách và thông tin các phòng chiếu phim
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, doituong.PhongChieu" %>
<%
    @SuppressWarnings("unchecked")
    List<PhongChieu> dsPhong = (List<PhongChieu>) request.getAttribute("dsPhong");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý phòng chiếu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="panel">
            <h2>Thêm phòng chiếu</h2>
            <form action="${pageContext.request.contextPath}/QuanLyPhongChieu" method="post">
                <div class="form-grid">
                    <input type="text" name="tenPhong" placeholder="Tên phòng (VD: Phòng 01)" required>
                    <input type="number" name="soHang" placeholder="Số hàng ghế" min="1" required>
                    <input type="number" name="soCot" placeholder="Số cột ghế" min="1" required>
                    <select name="trangThai">
                        <option value="HOAT_DONG">Hoạt động</option>
                        <option value="BAO_TRI">Bảo trì</option>
                    </select>
                </div>
                <button type="submit">Lưu phòng chiếu</button>
            </form>
        </div>
        <div class="panel">
            <h2>Danh sách phòng chiếu</h2>
            <table>
                <thead>
                <tr><th>Mã</th><th>Tên phòng</th><th>Hàng x Cột</th><th>Trạng thái</th><th>Thao tác</th></tr>
                </thead>
                <tbody>
                <% if (dsPhong != null) { for (PhongChieu pc : dsPhong) { %>
                    <tr>
                        <td><%= pc.getMaPhong() %></td>
                        <td><%= pc.getTenPhong() %></td>
                        <td><%= pc.getSoHang() %> x <%= pc.getSoCot() %></td>
                        <td><%= pc.getTrangThai() %></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/QuanLyGheNgoi?maPhong=<%= pc.getMaPhong() %>">Xem ghế</a> |
                            <a href="${pageContext.request.contextPath}/QuanLyPhongChieu?action=xoa&id=<%= pc.getMaPhong() %>"
                               onclick="return confirm('Xóa phòng chiếu này?')">Xóa</a>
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
