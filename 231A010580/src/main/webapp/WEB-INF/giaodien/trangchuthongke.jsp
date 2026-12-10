<%--
  Họ và tên sinh viên: Nguyễn Phương Đạt
  MSSV: 231A010580
  Mô tả chức năng của file: Trang chủ hiển thị tổng quan hệ thống và các số liệu thống kê, báo cáo
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Trang chủ &amp; Thống kê</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/tainguyen/css/giaodien.css">
</head>
<body>
<jsp:include page="dungchung/thanhdieuhuong.jsp"/>
<div class="layout">
    <jsp:include page="dungchung/menubentrai.jsp"/>
    <div class="content">
        <div class="cards">
            <div class="card">
                <h3>TỔNG DOANH THU</h3>
                <p><%= request.getAttribute("tongDoanhThu") != null ? request.getAttribute("tongDoanhThu") : 0 %> đ</p>
            </div>
            <div class="card">
                <h3>TỔNG VÉ ĐÃ BÁN</h3>
                <p><%= request.getAttribute("tongVeDaBan") != null ? request.getAttribute("tongVeDaBan") : 0 %></p>
            </div>
            <div class="card">
                <h3>SỐ LƯỢNG PHIM</h3>
                <p><%= request.getAttribute("tongPhim") != null ? request.getAttribute("tongPhim") : 0 %></p>
            </div>
            <div class="card">
                <h3>KHÁCH HÀNG</h3>
                <p><%= request.getAttribute("tongKhachHang") != null ? request.getAttribute("tongKhachHang") : 0 %></p>
            </div>
        </div>
        <div class="panel">
            <h2>Báo cáo tổng quan</h2>
            <p>Số liệu được tổng hợp từ các giao dịch vé ở trạng thái <strong>DA_BAN</strong>.</p>
        </div>
    </div>
</div>
</body>
</html>
