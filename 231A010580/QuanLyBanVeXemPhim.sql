/*
 * Họ và tên sinh viên: Nguyễn Phương Đạt
 * MSSV: 231A010580
 * Mô tả chức năng của file: Kịch bản khởi tạo CSDL SQL Server, bảng, ràng buộc và dữ liệu mẫu dùng chung cho ứng dụng Desktop và Web
 */

CREATE DATABASE QuanLyBanVeXemPhim;
GO

USE QuanLyBanVeXemPhim;
GO

-- 1. Bảng Tài khoản
CREATE TABLE TaiKhoan (
    MaTK INT IDENTITY(1,1) PRIMARY KEY,
    Username VARCHAR(50) NOT NULL UNIQUE,
    PasswordHash VARCHAR(255) NOT NULL,
    HoTen NVARCHAR(100) NOT NULL,
    VaiTro NVARCHAR(30) NOT NULL CHECK (VaiTro IN ('QUAN_TRI_VIEN', 'NHAN_VIEN_BAN_VE')),
    TrangThaiHoatDong BIT NOT NULL DEFAULT 1
);
GO

-- 2. Bảng Phim
CREATE TABLE Phim (
    MaPhim VARCHAR(20) PRIMARY KEY,
    TenPhim NVARCHAR(150) NOT NULL,
    TheLoai NVARCHAR(100) NOT NULL,
    ThoiLuong INT NOT NULL CHECK (ThoiLuong > 0),
    DaoDien NVARCHAR(100) NOT NULL,
    DienVien NVARCHAR(255),
    NgonNgu NVARCHAR(50) DEFAULT N'Tiếng Việt / Phụ đề Việt',
    NgayKhoiChieu DATE NOT NULL,
    NgayKetThuc DATE NULL,
    PhanLoaiDoTuoi VARCHAR(10) NOT NULL DEFAULT 'P',
    MoTa NVARCHAR(MAX),
    PosterUrl NVARCHAR(255),
    TrangThai NVARCHAR(30) NOT NULL CHECK (TrangThai IN ('SAP_CHIEU', 'DANG_CHIEU', 'NGUNG_CHIEU'))
);
GO

-- 3. Bảng Phòng chiếu
CREATE TABLE PhongChieu (
    MaPhong VARCHAR(20) PRIMARY KEY,
    TenPhong NVARCHAR(100) NOT NULL,
    SucChua INT NOT NULL CHECK (SucChua > 0),
    SoHang INT NOT NULL CHECK (SoHang > 0),
    SoGheMoiHang INT NOT NULL CHECK (SoGheMoiHang > 0),
    LoaiPhong NVARCHAR(50) NOT NULL DEFAULT '2D',
    TrangThaiHoatDong BIT NOT NULL DEFAULT 1
);
GO

-- 4. Bảng Ghế ngồi
CREATE TABLE GheNgoi (
    MaGhe VARCHAR(20) PRIMARY KEY,
    MaPhong VARCHAR(20) NOT NULL REFERENCES PhongChieu(MaPhong) ON DELETE CASCADE,
    HangGhe VARCHAR(5) NOT NULL,
    SoGhe INT NOT NULL,
    LoaiGhe NVARCHAR(20) NOT NULL CHECK (LoaiGhe IN ('THUONG', 'VIP')),
    TrangThaiHoatDong BIT NOT NULL DEFAULT 1,
    CONSTRAINT UQ_Phong_Hang_So UNIQUE (MaPhong, HangGhe, SoGhe)
);
GO

-- 5. Bảng Lịch chiếu
CREATE TABLE LichChieu (
    MaLichChieu VARCHAR(20) PRIMARY KEY,
    MaPhim VARCHAR(20) NOT NULL REFERENCES Phim(MaPhim),
    MaPhong VARCHAR(20) NOT NULL REFERENCES PhongChieu(MaPhong),
    NgayChieu DATE NOT NULL,
    GioBatDau TIME NOT NULL,
    GioKetThuc TIME NOT NULL,
    GiaVeCoBan DECIMAL(12,2) NOT NULL CHECK (GiaVeCoBan >= 0),
    TrangThai NVARCHAR(30) NOT NULL DEFAULT 'HIEU_LUC' CHECK (TrangThai IN ('HIEU_LUC', 'KET_THUC', 'HUY'))
);
GO

-- 6. Bảng Giá vé
CREATE TABLE GiaVe (
    MaGiaVe INT IDENTITY(1,1) PRIMARY KEY,
    LoaiGhe NVARCHAR(20) NOT NULL CHECK (LoaiGhe IN ('THUONG', 'VIP')),
    NgayApDung DATE NULL,
    GioBatDau TIME NULL,
    GioKetThuc TIME NULL,
    DinhDangChieu NVARCHAR(30) NULL,
    DonGia DECIMAL(12,2) NOT NULL CHECK (DonGia >= 0)
);
GO

-- 7. Bảng Khách hàng
CREATE TABLE KhachHang (
    MaKH VARCHAR(20) PRIMARY KEY,
    HoTen NVARCHAR(100) NOT NULL,
    NgaySinh DATE NULL,
    GioiTinh NVARCHAR(10) NULL,
    SoDienThoai VARCHAR(20) NOT NULL UNIQUE,
    Email VARCHAR(100) NULL,
    NgayDangKy DATE NOT NULL DEFAULT CAST(GETDATE() AS DATE)
);
GO

-- 8. Bảng Vé xem phim
CREATE TABLE VeXemPhim (
    MaVe VARCHAR(30) PRIMARY KEY,
    MaLichChieu VARCHAR(20) NOT NULL REFERENCES LichChieu(MaLichChieu),
    MaGhe VARCHAR(20) NOT NULL REFERENCES GheNgoi(MaGhe),
    MaKH VARCHAR(20) NOT NULL REFERENCES KhachHang(MaKH),
    MaNV INT NOT NULL REFERENCES TaiKhoan(MaTK),
    GiaVe DECIMAL(12,2) NOT NULL,
    NgayBan DATETIME NOT NULL DEFAULT GETDATE(),
    TrangThai NVARCHAR(20) NOT NULL DEFAULT 'DA_BAN' CHECK (TrangThai IN ('DA_BAN', 'DA_DAT', 'DA_HUY'))
);
GO

-- Index lọc chống bán trùng ghế đang giữ chỗ / đã bán trên cùng một suất chiếu
CREATE UNIQUE INDEX UX_VeXemPhim_KhongTrungGhe
ON VeXemPhim(MaLichChieu, MaGhe)
WHERE TrangThai IN ('DA_BAN', 'DA_DAT');
GO

-- =========================================================================
-- DỮ LIỆU MẪU KHỞI TẠO
-- =========================================================================

INSERT INTO TaiKhoan (Username, PasswordHash, HoTen, VaiTro, TrangThaiHoatDong) VALUES
('admin', '123456', N'Nguyễn Phương Đạt (Quản trị)', 'QUAN_TRI_VIEN', 1),
('nhanvien01', '123456', N'Nguyễn Phương Đạt', 'NHAN_VIEN_BAN_VE', 1),
('nhanvien02', '123456', N'Nguyễn Phương Đạt', 'NHAN_VIEN_BAN_VE', 1),
('nhanvien_dat', '123456', N'Nguyễn Phương Đạt', 'NHAN_VIEN_BAN_VE', 0);
GO

INSERT INTO Phim (MaPhim, TenPhim, TheLoai, ThoiLuong, DaoDien, DienVien, NgonNgu, NgayKhoiChieu, NgayKetThuc, PhanLoaiDoTuoi, MoTa, PosterUrl, TrangThai) VALUES
('PH001', N'Lật Mặt 8: Vòng Tay Nắng', N'Tâm lý, Gia đình', 135, N'Lý Hải', N'Lý Hải, Võ Thành Tâm, Tiết Cương', N'Tiếng Việt', DATEADD(DAY, -5, CAST(GETDATE() AS DATE)), DATEADD(DAY, 30, CAST(GETDATE() AS DATE)), 'T13', N'Câu chuyện cảm động về tình cảm gia đình miền Trung.', 'poster_latmat8.jpg', 'DANG_CHIEU'),
('PH002', N'Thám Tử Lừng Danh Conan: Ngôi Sao 5 Cánh', N'Hoạt hình, Trinh thám', 111, N'Chika Nagaoka', N'Minami Takayama, Kappei Yamaguchi', N'Tiếng Nhật - Phụ đề Việt', DATEADD(DAY, -2, CAST(GETDATE() AS DATE)), DATEADD(DAY, 25, CAST(GETDATE() AS DATE)), 'P', N'Conan và Kaito Kid đối đầu tại Hokkaido để truy tìm thanh kiếm cổ.', 'poster_conan.jpg', 'DANG_CHIEU'),
('PH003', N'Dune: Hành Tinh Cát - Phần 2', N'Khoa học viễn tưởng, Hành động', 166, N'Denis Villeneuve', N'Timothée Chalamet, Zendaya', N'Tiếng Anh - Phụ đề Việt', DATEADD(DAY, -10, CAST(GETDATE() AS DATE)), DATEADD(DAY, 20, CAST(GETDATE() AS DATE)), 'T16', N'Paul Atreides hợp lực cùng người Fremen trên hành trình báo thù.', 'poster_dune2.jpg', 'DANG_CHIEU'),
('PH004', N'Biệt Đội Siêu Anh Hùng: Kỷ Nguyên Mới', N'Hành động, Phiêu lưu', 145, N'Anthony Russo', N'Robert Downey Jr., Chris Evans', N'Tiếng Anh - Phụ đề Việt', DATEADD(DAY, 15, CAST(GETDATE() AS DATE)), DATEADD(DAY, 60, CAST(GETDATE() AS DATE)), 'T13', N'Bom tấn siêu anh hùng sắp ra mắt.', 'poster_avengers.jpg', 'SAP_CHIEU'),
('PH005', N'Đào, Phở và Piano', N'Lịch sử, Chiến tranh', 100, N'Phi Tiến Sơn', N'Doãn Quốc Đam, Cao Thị Thùy Linh', N'Tiếng Việt', DATEADD(DAY, -60, CAST(GETDATE() AS DATE)), DATEADD(DAY, -10, CAST(GETDATE() AS DATE)), 'T13', N'Bản hùng ca Hà Nội mùa đông năm 1946.', 'poster_daophopiano.jpg', 'NGUNG_CHIEU');
GO

INSERT INTO PhongChieu (MaPhong, TenPhong, SucChua, SoHang, SoGheMoiHang, LoaiPhong, TrangThaiHoatDong) VALUES
('P01', N'Phòng Chiếu 01 (2D Standard)', 40, 5, 8, '2D', 1),
('P02', N'Phòng Chiếu 02 (3D Dolby)', 48, 6, 8, '3D', 1),
('P03', N'Phòng Chiếu 03 (IMAX Laser)', 60, 6, 10, 'IMAX', 1);
GO

-- Tự động sinh ghế cho P01 (5 hàng A-E, mỗi hàng 8 ghế; hàng C, D là VIP)
DECLARE @r INT = 1, @c INT, @hang CHAR(1), @maghe VARCHAR(20), @loaighe VARCHAR(20);
WHILE @r <= 5
BEGIN
    SET @hang = CHAR(64 + @r);
    SET @c = 1;
    WHILE @c <= 8
    BEGIN
        SET @maghe = 'P01-' + @hang + CAST(@c AS VARCHAR(2));
        SET @loaighe = CASE WHEN @hang IN ('C', 'D') THEN 'VIP' ELSE 'THUONG' END;
        INSERT INTO GheNgoi (MaGhe, MaPhong, HangGhe, SoGhe, LoaiGhe, TrangThaiHoatDong)
        VALUES (@maghe, 'P01', @hang, @c, @loaighe, 1);
        SET @c = @c + 1;
    END
    SET @r = @r + 1;
END
GO

-- Tự động sinh ghế cho P02 (6 hàng A-F, mỗi hàng 8 ghế; hàng C, D, E là VIP)
DECLARE @r2 INT = 1, @c2 INT, @hang2 CHAR(1), @maghe2 VARCHAR(20), @loaighe2 VARCHAR(20);
WHILE @r2 <= 6
BEGIN
    SET @hang2 = CHAR(64 + @r2);
    SET @c2 = 1;
    WHILE @c2 <= 8
    BEGIN
        SET @maghe2 = 'P02-' + @hang2 + CAST(@c2 AS VARCHAR(2));
        SET @loaighe2 = CASE WHEN @hang2 IN ('C', 'D', 'E') THEN 'VIP' ELSE 'THUONG' END;
        INSERT INTO GheNgoi (MaGhe, MaPhong, HangGhe, SoGhe, LoaiGhe, TrangThaiHoatDong)
        VALUES (@maghe2, 'P02', @hang2, @c2, @loaighe2, 1);
        SET @c2 = @c2 + 1;
    END
    SET @r2 = @r2 + 1;
END
GO

-- Tự động sinh ghế cho P03 (6 hàng A-F, mỗi hàng 10 ghế; hàng C, D, E là VIP)
DECLARE @r3 INT = 1, @c3 INT, @hang3 CHAR(1), @maghe3 VARCHAR(20), @loaighe3 VARCHAR(20);
WHILE @r3 <= 6
BEGIN
    SET @hang3 = CHAR(64 + @r3);
    SET @c3 = 1;
    WHILE @c3 <= 10
    BEGIN
        SET @maghe3 = 'P03-' + @hang3 + CAST(@c3 AS VARCHAR(2));
        SET @loaighe3 = CASE WHEN @hang3 IN ('C', 'D', 'E') THEN 'VIP' ELSE 'THUONG' END;
        INSERT INTO GheNgoi (MaGhe, MaPhong, HangGhe, SoGhe, LoaiGhe, TrangThaiHoatDong)
        VALUES (@maghe3, 'P03', @hang3, @c3, @loaighe3, 1);
        SET @c3 = @c3 + 1;
    END
    SET @r3 = @r3 + 1;
END
GO

-- Lịch chiếu mẫu (luôn có suất chiếu hiệu lực hôm nay và ngày mai để test ngay)
INSERT INTO LichChieu (MaLichChieu, MaPhim, MaPhong, NgayChieu, GioBatDau, GioKetThuc, GiaVeCoBan, TrangThai) VALUES
('LC001', 'PH001', 'P01', CAST(GETDATE() AS DATE), '09:00:00', '11:15:00', 75000, 'HIEU_LUC'),
('LC002', 'PH001', 'P01', CAST(GETDATE() AS DATE), '14:00:00', '16:15:00', 85000, 'HIEU_LUC'),
('LC003', 'PH001', 'P01', CAST(GETDATE() AS DATE), '19:30:00', '21:45:00', 95000, 'HIEU_LUC'),
('LC004', 'PH002', 'P02', CAST(GETDATE() AS DATE), '18:00:00', '19:55:00', 90000, 'HIEU_LUC'),
('LC005', 'PH003', 'P03', CAST(GETDATE() AS DATE), '20:00:00', '22:50:00', 120000, 'HIEU_LUC'),
('LC006', 'PH001', 'P01', DATEADD(DAY, 1, CAST(GETDATE() AS DATE)), '19:00:00', '21:15:00', 90000, 'HIEU_LUC'),
('LC007', 'PH002', 'P02', DATEADD(DAY, 1, CAST(GETDATE() AS DATE)), '20:00:00', '21:55:00', 95000, 'HIEU_LUC');
GO

-- Bảng giá vé chuẩn
INSERT INTO GiaVe (LoaiGhe, NgayApDung, GioBatDau, GioKetThuc, DinhDangChieu, DonGia) VALUES
('THUONG', NULL, '08:00:00', '17:00:00', '2D', 75000),
('VIP',    NULL, '08:00:00', '17:00:00', '2D', 95000),
('THUONG', NULL, '17:00:01', '23:59:59', '2D', 90000),
('VIP',    NULL, '17:00:01', '23:59:59', '2D', 115000),
('THUONG', NULL, '08:00:00', '23:59:59', '3D', 110000),
('VIP',    NULL, '08:00:00', '23:59:59', '3D', 135000),
('THUONG', NULL, '08:00:00', '23:59:59', 'IMAX', 140000),
('VIP',    NULL, '08:00:00', '23:59:59', 'IMAX', 175000);
GO

-- Khách hàng mẫu
INSERT INTO KhachHang (MaKH, HoTen, NgaySinh, GioiTinh, SoDienThoai, Email, NgayDangKy) VALUES
('KH001', N'Nguyễn Văn Hùng', '1999-05-12', N'Nam', '0909123456', 'hungnv@gmail.com', CAST(GETDATE() AS DATE)),
('KH002', N'Trần Thị Thu Thảo', '2002-08-20', N'Nữ', '0918234567', 'thaottt@gmail.com', CAST(GETDATE() AS DATE)),
('KH003', N'Lê Quốc Bảo', '2005-01-15', N'Nam', '0987654321', 'baolq@gmail.com', CAST(GETDATE() AS DATE));
GO

-- Vé mẫu đã bán và đặt trước để hiển thị sơ đồ ghế & thống kê
INSERT INTO VeXemPhim (MaVe, MaLichChieu, MaGhe, MaKH, MaNV, GiaVe, NgayBan, TrangThai) VALUES
('VE20260001', 'LC003', 'P01-C4', 'KH001', 2, 115000, GETDATE(), 'DA_BAN'),
('VE20260002', 'LC003', 'P01-C5', 'KH001', 2, 115000, GETDATE(), 'DA_BAN'),
('VE20260003', 'LC003', 'P01-B3', 'KH002', 2, 90000,  GETDATE(), 'DA_DAT'),
('VE20260004', 'LC005', 'P03-D5', 'KH003', 3, 175000, GETDATE(), 'DA_BAN');
GO