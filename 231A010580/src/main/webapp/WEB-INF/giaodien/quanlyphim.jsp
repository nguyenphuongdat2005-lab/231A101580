<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Giao diện quản lý danh sách phim có thêm, sửa, xóa, tìm kiếm phim
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, doituong.Phim" %>
<%
    @SuppressWarnings("unchecked")
    List<Phim> dsPhim = (List<Phim>) request.getAttribute("dsPhim");
    Phim phimSua = (Phim) request.getAttribute("phimSua");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý phim</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="panel">
            <h2><%= phimSua != null ? "Cập nhật phim" : "Thêm phim mới" %></h2>
            <form action="${pageContext.request.contextPath}/QuanLyPhim" method="post">
                <% if (phimSua != null) { %>
                    <input type="hidden" name="maPhim" value="<%= phimSua.getMaPhim() %>">
                <% } %>
                <div class="form-grid">
                    <input type="text" name="tenPhim" placeholder="Tên phim" required
                           value="<%= phimSua != null ? phimSua.getTenPhim() : "" %>">
                    <input type="text" name="theLoai" placeholder="Thể loại" required
                           value="<%= phimSua != null ? phimSua.getTheLoai() : "" %>">
                    <input type="number" name="thoiLuong" placeholder="Thời lượng (phút)" required
                           value="<%= phimSua != null ? phimSua.getThoiLuong() : "" %>">
                    <input type="text" name="gioiHanTuoi" placeholder="Giới hạn tuổi (P, T13, T16, T18)"
                           value="<%= phimSua != null ? phimSua.getGioiHanTuoi() : "P" %>">
                    <select name="trangThai">
                        <option value="DANG_CHIEU" <%= (phimSua != null && "DANG_CHIEU".equals(phimSua.getTrangThai())) ? "selected" : "" %>>Đang chiếu</option>
                        <option value="SAP_CHIEU" <%= (phimSua != null && "SAP_CHIEU".equals(phimSua.getTrangThai())) ? "selected" : "" %>>Sắp chiếu</option>
                        <option value="NGUNG_CHIEU" <%= (phimSua != null && "NGUNG_CHIEU".equals(phimSua.getTrangThai())) ? "selected" : "" %>>Ngừng chiếu</option>
                    </select>
                    <input type="text" name="moTa" placeholder="Mô tả ngắn"
                           value="<%= phimSua != null && phimSua.getMoTa() != null ? phimSua.getMoTa() : "" %>">
                </div>
                <button type="submit"><%= phimSua != null ? "Lưu cập nhật" : "Thêm phim" %></button>
            </form>
        </div>

        <div class="panel">
            <h2>Danh sách phim</h2>
            <table>
                <thead>
                <tr>
                    <th>Mã</th><th>Tên phim</th><th>Thể loại</th><th>Thời lượng</th><th>Tuổi</th><th>Trạng thái</th><th>Thao tác</th>
                </tr>
                </thead>
                <tbody>
                <% if (dsPhim != null) { for (Phim p : dsPhim) { %>
                    <tr>
                        <td><%= p.getMaPhim() %></td>
                        <td><%= p.getTenPhim() %></td>
                        <td><%= p.getTheLoai() %></td>
                        <td><%= p.getThoiLuong() %> phút</td>
                        <td><%= p.getGioiHanTuoi() %></td>
                        <td><%= p.getTrangThai() %></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/QuanLyPhim?action=sua&id=<%= p.getMaPhim() %>">Sửa</a> |
                            <a href="${pageContext.request.contextPath}/QuanLyPhim?action=xoa&id=<%= p.getMaPhim() %>"
                               onclick="return confirm('Xóa phim này?')">Xóa</a>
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
