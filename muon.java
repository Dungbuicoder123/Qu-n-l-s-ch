// package test;

import java.util.ArrayList;
import java.util.Date;

public class muon extends quanlisach {
    
    private String maPhieuMuon;

    public muon() {
        super();
        this.maPhieuMuon = "PM000";
    }

    // 2. Constructor đầy đủ tham số
    public muon(String idSach, String tenSach, int soLuong, double donGia, String tenTacGia, String tenNguoiMuon, String theLoai, Date ngayMuon, Date ngayTra, String soDienThoaiNguoiMuon, String diaChiNha, String maPhieuMuon) {
        super(idSach, tenSach, soLuong, donGia, tenTacGia, tenNguoiMuon, theLoai, ngayMuon, ngayTra, soDienThoaiNguoiMuon, diaChiNha);
        // 3. Từ khóa this
        this.maPhieuMuon = maPhieuMuon; 
    }


    // 5. Phương thức xuất thông tin đối tượng
    public void xuatThongTin() {
        System.out.println("=== THÔNG TIN PHIẾU MƯỢN ===");
        System.out.println("Mã phiếu mượn: " + this.maPhieuMuon);
        System.out.println("Sách mượn: " + this.tenSach);
        System.out.println("Người mượn: " + this.tenNguoiMuon);
        System.out.println("Ngày mượn: " + this.ngayMuon);
    }

    // ==========================================
    // IMPLEMENT ABSTRACT METHODS
    // ==========================================

    @Override
    public ArrayList<quanlisach> search_sach(ArrayList<quanlisach> danhSach, String str) {
        // Không thuộc trách nhiệm của lớp này
        return new ArrayList<>();
    }

    @Override
    public boolean check_ton_kho(ArrayList<quanlisach> danhSach, String str) {
        // Không thuộc trách nhiệm của lớp này
        return false;
    }

    @Override
    public void check_trend_sach(ArrayList<quanlisach> danhSach, String str) {
        if (str == null || str.trim().isEmpty()) {
            System.out.println("[!] Vui lòng nhập thể loại, tên sách, hoặc 'all' để xem xu hướng!");
            return;
        }

        String keyword = str.toLowerCase().trim();

        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                            📊 XU HƯỚNG MƯỢN ĐỌC SÁCH                                          ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════╣");

        // Trường hợp 1: Xem tổng hợp tất cả
        if (keyword.equals("all")) {
            System.out.println("║  🏆 BẢNG XẾP HẠNG SÁCH ĐƯỢC MƯỢN NHIỀU NHẤT (TOÀN BỘ KHO)");
            System.out.println("║  ────────────────────────────────────────────────────────────────────────────────────────────");

            // Sắp xếp theo soLanMuon giảm dần
            ArrayList<quanlisach> sorted = new ArrayList<>(danhSach);
            sorted.sort((a, b) -> b.soLanMuon - a.soLanMuon);

            int stt = 1;
            int tong = 0;
            for (quanlisach sach : sorted) {
                if (sach == null) continue;
                String medal = "";
                if (stt == 1) medal = "🥇";
                else if (stt == 2) medal = "🥈";
                else if (stt == 3) medal = "🥉";
                else medal = "   ";

                // Thanh biểu đồ đơn giản
                String bar = "";
                int barLen = Math.min(sach.soLanMuon, 30);
                for (int i = 0; i < barLen; i++) bar += "█";

                System.out.printf("║  %s %2d. %-25s | %3d lần | %s%n",
                        medal, stt, sach.tenSach, sach.soLanMuon, bar);
                tong += sach.soLanMuon;
                stt++;
            }

            System.out.println("║  ────────────────────────────────────────────────────────────────────────────────────────────");
            System.out.println("║  📈 Tổng lượt mượn toàn hệ thống: " + tong + " lượt");

        } else {
            // Trường hợp 2: Tìm theo thể loại hoặc tên sách cụ thể
            ArrayList<quanlisach> ketQua = new ArrayList<>();

            for (quanlisach sach : danhSach) {
                if (sach == null) continue;

                // Khớp theo thể loại
                if (sach.theLoai != null && sach.theLoai.toLowerCase().contains(keyword)) {
                    ketQua.add(sach);
                }
                // Khớp theo tên sách
                else if (sach.tenSach != null && sach.tenSach.toLowerCase().contains(keyword)) {
                    ketQua.add(sach);
                }
            }

            if (ketQua.isEmpty()) {
                System.out.println("║  ❌ Không tìm thấy sách/thể loại nào phù hợp với \"" + str.trim() + "\"");
            } else {
                System.out.println("║  📖 Xu hướng cho: \"" + str.trim() + "\" (" + ketQua.size() + " kết quả)");
                System.out.println("║  ────────────────────────────────────────────────────────────────────────────────────────────");

                // Sắp xếp giảm dần theo số lần mượn
                ketQua.sort((a, b) -> b.soLanMuon - a.soLanMuon);

                // Tính trung bình để đánh giá trend
                int tongLuot = 0;
                for (quanlisach s : ketQua) tongLuot += s.soLanMuon;
                double trungBinh = ketQua.size() > 0 ? (double) tongLuot / ketQua.size() : 0;

                int stt = 1;
                for (quanlisach sach : ketQua) {
                    String trangThai;
                    if (sach.soLanMuon >= trungBinh * 1.5) {
                        trangThai = "🔥 HOT";
                    } else if (sach.soLanMuon >= trungBinh) {
                        trangThai = "📈 Phổ biến";
                    } else if (sach.soLanMuon > 0) {
                        trangThai = "📉 Ít mượn";
                    } else {
                        trangThai = "⬜ Chưa ai mượn";
                    }

                    // Thanh biểu đồ
                    String bar = "";
                    int barLen = Math.min(sach.soLanMuon, 25);
                    for (int i = 0; i < barLen; i++) bar += "█";

                    System.out.printf("║  %2d. %-25s | %-12s | %3d lần | %-12s | %s%n",
                            stt, sach.tenSach, sach.theLoai, sach.soLanMuon, trangThai, bar);
                    stt++;
                }

                System.out.println("║  ────────────────────────────────────────────────────────────────────────────────────────────");
                System.out.printf("║  📊 Trung bình mượn: %.1f lần/sách | Tổng: %d lượt%n", trungBinh, tongLuot);

                // Đánh giá xu hướng chung
                if (trungBinh >= 15) {
                    System.out.println("║  🔥 Đánh giá: Thể loại/sách này đang RẤT HOT!");
                } else if (trungBinh >= 8) {
                    System.out.println("║  📈 Đánh giá: Mức độ quan tâm KHÁC KHÁ TỐT.");
                } else if (trungBinh >= 3) {
                    System.out.println("║  🟡 Đánh giá: Mức độ quan tâm TRUNG BÌNH.");
                } else {
                    System.out.println("║  📉 Đánh giá: Thể loại/sách này ÍT ĐƯỢC QUAN TÂM.");
                }
            }
        }

        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════╝");
    }

    // Các hàm gốc của bạn giữ nguyên
    public boolean kiemTraCoTheMuon(ArrayList<quanlisach> danhSachKho, String tenSachCanMuon) {
        for (quanlisach sach : danhSachKho) {
            if (sach.tenSach.equalsIgnoreCase(tenSachCanMuon)) {
                if (sach.soLuong > 0) {
                    System.out.println(">> [HỢP LỆ] Sách '" + sach.tenSach + "' còn " + sach.soLuong + " cuốn. Có thể mượn!");
                    return true;
                } else {
                    System.out.println(">> [TỪ CHỐI] Tìm thấy sách '" + sach.tenSach + "' nhưng số lượng trong kho đã hết (0)!");
                    return false;
                }
            }
        }
        System.out.println(">> [TỪ CHỐI] Không tìm thấy sách nào có tên '" + tenSachCanMuon + "' trong hệ thống!");
        return false;
    }

    public boolean kiemTraCoTheMuonTheoId(ArrayList<quanlisach> danhSachKho, String idSachCanMuon) {
        for (quanlisach sach : danhSachKho) {
            if (sach.idSach.equalsIgnoreCase(idSachCanMuon)) {
                return sach.soLuong > 0;
            }
        }
        return false;
    }
}
