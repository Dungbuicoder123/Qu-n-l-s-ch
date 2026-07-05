// package test;

import java.util.ArrayList;
import java.util.Date;

public class QuanLiKhoSach extends quanlisach {

    private String nguoiQuanLyKho;

    public QuanLiKhoSach() {
        super();
        this.nguoiQuanLyKho = "Chưa có";
    }

    // 2. Constructor đầy đủ tham số
    public QuanLiKhoSach(String idSach, String tenSach, int soLuong, double donGia, String tenTacGia, String tenNguoiMuon, String theLoai, Date ngayMuon, Date ngayTra, String soDienThoaiNguoiMuon, String diaChiNha, String nguoiQuanLyKho) {
        super(idSach, tenSach, soLuong, donGia, tenTacGia, tenNguoiMuon, theLoai, ngayMuon, ngayTra, soDienThoaiNguoiMuon, diaChiNha);
        // 3. Từ khóa this
        this.nguoiQuanLyKho = nguoiQuanLyKho;
    }
    
    // Constructor hỗ trợ dữ liệu test trend
    public QuanLiKhoSach(String idSach, String tenSach, int soLuong, double donGia, String tenTacGia, String theLoai, int soLanMuon) {
        super(idSach, tenSach, soLuong, donGia, tenTacGia, theLoai, soLanMuon);
        this.nguoiQuanLyKho = "Chưa có";
    }


    // 5. Phương thức xuất thông tin đối tượng
    public void xuatThongTin() {
        System.out.println("=== THÔNG TIN QUẢN LÝ KHO ===");
        System.out.println("ID Sách: " + this.idSach);
        System.out.println("Tên Sách: " + this.tenSach);
        System.out.println("Người quản lý kho: " + this.nguoiQuanLyKho);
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
        if (str == null || str.trim().isEmpty()) {
            System.out.println("[!] Vui lòng nhập tên sách để kiểm tra tồn kho!");
            return false;
        }

        String keyword = str.toLowerCase().trim();

        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                            📦 KIỂM TRA TỒN KHO                                                ║");
        System.out.println("║  Sách cần kiểm tra: \"" + str.trim() + "\"");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════╣");

        boolean timThay = false;
        boolean conHang = false;

        for (quanlisach sach : danhSach) {
            if (sach == null) continue;

            if (sach.tenSach != null && sach.tenSach.toLowerCase().contains(keyword)) {
                timThay = true;

                if (sach.soLuong > 0) {
                    System.out.println("║  ✅ CÒN HÀNG");
                    System.out.println("║  📖 Tên sách : " + sach.tenSach);
                    System.out.println("║  🆆 Mã sách  : " + sach.idSach);
                    System.out.println("║  📚 Số lượng  : " + sach.soLuong + " cuốn");
                    System.out.println("║  💰 Đơn giá   : " + String.format("%,.0f", sach.donGia) + "đ");

                    // Đánh giá mức tồn kho
                    if (sach.soLuong <= 2) {
                        System.out.println("║  ⚠️  CẢNH BÁO: Sắp hết hàng! Cần nhập thêm.");
                    } else if (sach.soLuong <= 5) {
                        System.out.println("║  🟡 Tồn kho ở mức THẤP.");
                    } else {
                        System.out.println("║  🟢 Tồn kho ở mức ĐỦ.");
                    }
                    conHang = true;
                } else {
                    System.out.println("║  ❌ HẾT HÀNG");
                    System.out.println("║  📖 Tên sách : " + sach.tenSach);
                    System.out.println("║  🆆 Mã sách  : " + sach.idSach);
                    System.out.println("║  📚 Số lượng  : 0 cuốn");
                    System.out.println("║  ⛔ Không thể mượn! Vui lòng liên hệ thủ thư để đặt trước.");
                }
            }
        }

        if (!timThay) {
            System.out.println("║  ❓ Không tìm thấy sách \"" + str.trim() + "\" trong hệ thống kho.");
            System.out.println("║  💡 Gợi ý: Kiểm tra lại tên sách hoặc dùng search_sach() để tìm.");
        }

        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════╝");
        return conHang;
    }

    @Override
    public void check_trend_sach(ArrayList<quanlisach> danhSach, String str) {
        // Không thuộc trách nhiệm của lớp này
    }

    // Hàm tìm và liệt kê tất cả các sách đã hết hàng
    public ArrayList<quanlisach> lietKeSachHetHang(ArrayList<quanlisach> danhSachKho) {
        ArrayList<quanlisach> dsHetHang = new ArrayList<>();

        for (quanlisach sach : danhSachKho) {
            if (sach.soLuong <= 0) { 
                dsHetHang.add(sach);
            }
        }

        System.out.println("\n======= DANH SÁCH SÁCH ĐÃ HẾT HÀNG =======");
        if (dsHetHang.isEmpty()) {
            System.out.println(">> Tuyệt vời! Hiện tại không có sách nào bị hết hàng.");
        } else {
            int stt = 1;
            for (quanlisach sach : dsHetHang) {
                System.out.println(stt + ". Mã: " + sach.idSach 
                                   + " - Tên sách: " + sach.tenSach 
                                   + " (Thể loại: " + sach.theLoai + ")");
                stt++;
            }
            System.out.println("------------------------------------------");
            System.out.println("Tổng số đầu sách cần nhập thêm: " + dsHetHang.size());
        }
        
        return dsHetHang;
    }
}
