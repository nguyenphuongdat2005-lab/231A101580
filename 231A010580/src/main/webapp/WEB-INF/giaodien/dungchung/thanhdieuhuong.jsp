<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="doituong.TaiKhoan" %>
<%
    TaiKhoan tkTop = (TaiKhoan) session.getAttribute("taiKhoanDangNhap");
%>
<div class="topbar">
    <div><strong>RẠP CHIẾU PHIM - QUẢN LÝ BÁN VÉ</strong></div>
    <div>
        <% if (tkTop != null) { %>
            <span>Xin chào, <strong><%= tkTop.getHoTen() %></strong> (<%= tkTop.getVaiTro() %>)</span>
            <a href="${pageContext.request.contextPath}/DangXuat">Đăng xuất</a>
        <% } %>
    </div>
</div>
