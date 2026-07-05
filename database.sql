-- Chạy script này trong SQL Server Management Studio (SSMS) để khởi tạo Database

CREATE DATABASE QuanLySachDB;
GO

USE QuanLySachDB;
GO

-- Bảng lưu trữ thông tin Sách
CREATE TABLE Sach (
    idSach VARCHAR(20) PRIMARY KEY,
    tenSach NVARCHAR(255) NOT NULL,
    soLuong INT DEFAULT 0,
    donGia DECIMAL(18, 2) DEFAULT 0,
    tenTacGia NVARCHAR(255),
    theLoai NVARCHAR(100),
    soLanMuon INT DEFAULT 0
);
GO

-- Bảng thông tin Phiếu Mượn (nếu cần phát triển thêm)
CREATE TABLE PhieuMuon (
    maPhieuMuon VARCHAR(20) PRIMARY KEY,
    idSach VARCHAR(20) FOREIGN KEY REFERENCES Sach(idSach),
    tenNguoiMuon NVARCHAR(255),
    ngayMuon DATETIME DEFAULT GETDATE(),
    ngayTra DATETIME,
    soDienThoaiNguoiMuon VARCHAR(15),
    diaChiNha NVARCHAR(255)
);
GO

-- Chèn dữ liệu mẫu vào bảng Sach
INSERT INTO Sach (idSach, tenSach, soLuong, donGia, tenTacGia, theLoai, soLanMuon) VALUES
('S01', N'Lập trình Java cơ bản', 10, 150000, N'Nguyễn Văn A', N'CNTT', 25),
('S02', N'Cấu trúc dữ liệu', 0, 90000, N'Lê Bá B', N'CNTT', 18),
('S03', N'Đắc nhân tâm', 5, 120000, N'Dale Carnegie', N'Kỹ năng', 30),
('S04', N'Lập trình Python', 8, 180000, N'Trần Văn C', N'CNTT', 22),
('S05', N'Nhà giả kim', 3, 95000, N'Paulo Coelho', N'Văn học', 15),
('S06', N'Tôi tài giỏi bạn cũng thế', 2, 110000, N'Adam Khoo', N'Kỹ năng', 12),
('S07', N'Mạng máy tính', 0, 200000, N'Phạm Văn D', N'CNTT', 5),
('S08', N'Harry Potter', 7, 250000, N'J.K. Rowling', N'Văn học', 35),
('S09', N'Trí tuệ nhân tạo', 1, 300000, N'Hoàng Văn E', N'CNTT', 8),
('S10', N'Doraemon tập 1', 6, 25000, N'Fujiko F Fujio', N'Truyện', 2),
('S11', N'Sapiens - Lược sử loài người', 15, 250000, N'Yuval Noah Harari', N'Lịch sử', 45),
('S12', N'Nghệ thuật tinh tế của việc đếch quan tâm', 4, 125000, N'Mark Manson', N'Tâm lý học', 38),
('S13', N'Clean Code', 6, 320000, N'Robert C. Martin', N'CNTT', 50),
('S14', N'Think and Grow Rich', 0, 110000, N'Napoleon Hill', N'Kinh tế', 27),
('S15', N'Hoàng tử bé', 20, 75000, N'Antoine de Saint-Exupéry', N'Văn học', 60),
('S16', N'Tâm lý học tội phạm', 3, 155000, N'Stanton E. Samenow', N'Tâm lý học', 19),
('S17', N'Vũ trụ', 2, 180000, N'Carl Sagan', N'Khoa học', 14),
('S18', N'Cha giàu cha nghèo', 8, 105000, N'Robert Kiyosaki', N'Kinh tế', 41),
('S19', N'Dế Mèn phiêu lưu ký', 12, 45000, N'Tô Hoài', N'Thiếu nhi', 33),
('S20', N'Cây cam ngọt của tôi', 0, 95000, N'José Mauro de Vasconcelos', N'Văn học', 21),
('S21', N'Nhật ký trong tù', 5, 85000, N'Hồ Chí Minh', N'Văn học', 11),
('S22', N'Hành trình về phương Đông', 9, 140000, N'Baird T. Spalding', N'Kỹ năng', 29),
('S23', N'Design Patterns', 3, 280000, N'Gang of Four', N'CNTT', 17),
('S24', N'Doraemon tập 2', 5, 25000, N'Fujiko F Fujio', N'Truyện', 4),
('S25', N'Thám tử lừng danh Conan tập 1', 1, 22000, N'Gosho Aoyama', N'Truyện', 16);
GO
