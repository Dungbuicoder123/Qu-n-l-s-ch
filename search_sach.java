// package test;

import java.util.ArrayList;
import java.util.Date;

public class search_sach extends quanlisach {

    // 1. Access modifiers (private, public)
    private String tuKhoaGanNhat;

    // 2. Constructor mặc định
    public search_sach() {
        super();
        this.tuKhoaGanNhat = "";
    }

    // 2. Constructor đầy đủ tham số
    public search_sach(String idSach, String tenSach, int soLuong, double donGia, String tenTacGia, String tenNguoiMuon, String theLoai, Date ngayMuon, Date ngayTra, String soDienThoaiNguoiMuon, String diaChiNha, String tuKhoaGanNhat) {
        super(idSach, tenSach, soLuong, donGia, tenTacGia, tenNguoiMuon, theLoai, ngayMuon, ngayTra, soDienThoaiNguoiMuon, diaChiNha);
        // 3. Từ khóa this
        this.tuKhoaGanNhat = tuKhoaGanNhat; 
    }


    // 5. Phương thức xuất thông tin đối tượng
    public void xuatThongTin() {
        System.out.println("=== THÔNG TIN TÌM KIẾM SÁCH ===");
        System.out.println("ID Sách: " + this.idSach);
        System.out.println("Tên Sách: " + this.tenSach);
        System.out.println("Từ khóa tìm kiếm gần nhất: " + this.tuKhoaGanNhat);
    }

    // ==========================================
    // IMPLEMENT ABSTRACT METHODS
    // ==========================================

    @Override
    public ArrayList<quanlisach> search_sach(ArrayList<quanlisach> danhSach, String str) {
        this.tuKhoaGanNhat = str;
        ArrayList<quanlisach> ketQua = new ArrayList<>();

        if (str == null || str.trim().isEmpty()) {
            System.out.println("[!] Vui lòng nhập từ khóa để tìm kiếm!");
            return ketQua;
        }

        String keyword = str.toLowerCase().trim();

        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                            🔍 KẾT QUẢ TÌM KIẾM SÁCH                                          ║");
        System.out.println("║  Từ khóa: \"" + str.trim() + "\"");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════╣");

        for (quanlisach sach : danhSach) {
            if (sach == null) continue;

            boolean matched = false;

            // Tìm theo tên sách
            if (sach.tenSach != null && sach.tenSach.toLowerCase().contains(keyword)) {
                matched = true;
            }
            // Tìm theo tên tác giả
            if (!matched && sach.tenTacGia != null && sach.tenTacGia.toLowerCase().contains(keyword)) {
                matched = true;
            }
            // Tìm theo thể loại
            if (!matched && sach.theLoai != null && sach.theLoai.toLowerCase().contains(keyword)) {
                matched = true;
            }
            // Tìm theo mã sách
            if (!matched && sach.idSach != null && sach.idSach.toLowerCase().contains(keyword)) {
                matched = true;
            }

            if (matched) {
                ketQua.add(sach);
            }
        }

        // Hiển thị kết quả
        if (ketQua.isEmpty()) {
            System.out.println("║  ❌ Không tìm thấy cuốn sách nào phù hợp với từ khóa \"" + str.trim() + "\"");
        } else {
            System.out.println("║  ✅ Tìm thấy " + ketQua.size() + " kết quả:");
            System.out.println("║  ────────────────────────────────────────────────────────────────────────────────────────────");
            int stt = 1;
            for (quanlisach sach : ketQua) {
                System.out.println("║  " + stt + ". " + sach.toString());
                stt++;
            }
        }

        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════╝");
        return ketQua;
    }

    @Override
    public boolean check_ton_kho(ArrayList<quanlisach> danhSach, String str) {
        // Không thuộc trách nhiệm của lớp này
        return false;
    }

    @Override
    public void check_trend_sach(ArrayList<quanlisach> danhSach, String str) {
        // Không thuộc trách nhiệm của lớp này
    }

    // Phương thức tìm kiếm sách cũ (Giữ lại nếu cần)
    public void timKiemSach(ArrayList<quanlisach> danhSach, String tuKhoa) {
        search_sach(danhSach, tuKhoa);
    }
}
