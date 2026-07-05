// package test;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Date;

public abstract class quanlisach {
    
    protected String idSach;
    protected String tenSach;
    protected int soLuong;
    protected double donGia;
    protected String tenTacGia;
    protected String tenNguoiMuon;
    protected String theLoai;
    protected Date ngayMuon; 
    protected Date ngayTra;
    protected String soDienThoaiNguoiMuon;
    protected String diaChiNha;
    protected int soLanMuon; 

    
    public quanlisach() {
    }

    // Khởi tạo đầy đủ tham số
    public quanlisach(String idSach, String tenSach, int soLuong, double donGia, String tenTacGia, String tenNguoiMuon, String theLoai, Date ngayMuon, Date ngayTra, String soDienThoaiNguoiMuon, String diaChiNha) {
        this.idSach = idSach;
        this.tenSach = tenSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.tenTacGia = tenTacGia;
        this.tenNguoiMuon = tenNguoiMuon;
        this.theLoai = theLoai;
        this.ngayMuon = ngayMuon;
        this.ngayTra = ngayTra;
        this.soDienThoaiNguoiMuon = soDienThoaiNguoiMuon;
        this.diaChiNha = diaChiNha;
        this.soLanMuon = 0;
    }

    // Khởi tạo có soLanMuon (dùng để tạo dữ liệu test trend)
    public quanlisach(String idSach, String tenSach, int soLuong, double donGia, String tenTacGia, String theLoai, int soLanMuon) {
        this.idSach = idSach;
        this.tenSach = tenSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.tenTacGia = tenTacGia;
        this.theLoai = theLoai;
        this.soLanMuon = soLanMuon;
    }

    // Tăng số lần mượn lên 1 (khi có người mượn sách)
    public void tangSoLanMuon() { this.soLanMuon++; }


   
    @Override
    public String toString() {
        return String.format("| %-5s | %-30s | %-20s | %-12s | SL: %-3d | Giá: %,.0fđ | Mượn: %d lần |",
                idSach != null ? idSach : "N/A",
                tenSach != null ? tenSach : "N/A",
                tenTacGia != null ? tenTacGia : "N/A",
                theLoai != null ? theLoai : "N/A",
                soLuong, donGia, soLanMuon);
    }

    

    public abstract ArrayList<quanlisach> search_sach(ArrayList<quanlisach> danhSach, String str);

    public abstract boolean check_ton_kho(ArrayList<quanlisach> danhSach, String str);

    public abstract void check_trend_sach(ArrayList<quanlisach> danhSach, String str);

    // ==========================================
    // MAIN TEST - CHẠY THỬ CHƯƠNG TRÌNH
    // ==========================================

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Tạo kho sách giả lập với dữ liệu phong phú
        ArrayList<quanlisach> khoSach = new ArrayList<>();

        // Sử dụng lớp con QuanLiKhoSach để tạo dữ liệu giả do quan_li_sach là abstract
        khoSach.add(new QuanLiKhoSach("S01", "Lap trinh Java co ban",       10, 150000, "Nguyen Van A",   "CNTT",     25));
        khoSach.add(new QuanLiKhoSach("S02", "Cau truc du lieu",             0, 90000,  "Le Ba B",        "CNTT",     18));
        khoSach.add(new QuanLiKhoSach("S03", "Dac nhan tam",                 5, 120000, "Dale Carnegie",  "Ky nang",  30));
        khoSach.add(new QuanLiKhoSach("S04", "Lap trinh Python",             8, 180000, "Tran Van C",     "CNTT",     22));
        khoSach.add(new QuanLiKhoSach("S05", "Nha gia kim",                  3, 95000,  "Paulo Coelho",   "Van hoc",  15));
        khoSach.add(new QuanLiKhoSach("S06", "Toi tai gioi ban cung the",    2, 110000, "Adam Khoo",      "Ky nang",  12));
        khoSach.add(new QuanLiKhoSach("S07", "Mang may tinh",                0, 200000, "Pham Van D",     "CNTT",      5));
        khoSach.add(new QuanLiKhoSach("S08", "Harry Potter",                 7, 250000, "J.K. Rowling",   "Van hoc",  35));
        khoSach.add(new QuanLiKhoSach("S09", "Tri tue nhan tao",             1, 300000, "Hoang Van E",    "CNTT",      8));
        khoSach.add(new QuanLiKhoSach("S10", "Doraemon tap 1",               6, 25000,  "Fujiko F Fujio", "Truyen",    2));

        // Đối tượng để gọi các hàm abstract đã được override
        search_sach searcher = new search_sach();
        QuanLiKhoSach qlKho = new QuanLiKhoSach();
        muon muonSach = new muon();

        // 2. Menu chính
        int luaChon;
        do {
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║        📚 HỆ THỐNG QUẢN LÝ SÁCH 📚            ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║  1. 🔍 Tìm kiếm sách     (search_sach)       ║");
            System.out.println("║  2. 📦 Kiểm tra tồn kho   (check_ton_kho)    ║");
            System.out.println("║  3. 📊 Xu hướng mượn sách (check_trend_sach) ║");
            System.out.println("║  4. 📋 Hiển thị toàn bộ kho sách             ║");
            System.out.println("║  0. 🚪 Thoát chương trình                    ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.print("👉 Nhập lựa chọn: ");

            try {
                luaChon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                luaChon = -1;
            }

            switch (luaChon) {
                case 1:
                    System.out.print("Nhập từ khóa tìm kiếm (tên sách, tác giả, thể loại, mã): ");
                    String tuKhoa = sc.nextLine();
                    searcher.search_sach(khoSach, tuKhoa);
                    break;

                case 2:
                    System.out.print("Nhập tên sách cần kiểm tra tồn kho: ");
                    String tenSach = sc.nextLine();
                    boolean conHang = qlKho.check_ton_kho(khoSach, tenSach);
                    System.out.println(">> Kết quả: " + (conHang ? "CÓ THỂ MƯỢN ✅" : "KHÔNG THỂ MƯỢN ❌"));
                    break;

                case 3:
                    System.out.println("Nhập thể loại (vd: CNTT, Ky nang, Van hoc),");
                    System.out.println("hoặc tên sách cụ thể, hoặc 'all' để xem tổng hợp:");
                    System.out.print("👉 ");
                    String trend = sc.nextLine();
                    muonSach.check_trend_sach(khoSach, trend);
                    break;

                case 4:
                    System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════════════════════════╗");
                    System.out.println("║                            📋 TOÀN BỘ KHO SÁCH                                                ║");
                    System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════╣");
                    int stt = 1;
                    for (quanlisach sach : khoSach) {
                        System.out.println("║  " + stt + ". " + sach.toString());
                        stt++;
                    }
                    System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════╝");
                    break;

                case 0:
                    System.out.println("\n👋 Cảm ơn bạn đã sử dụng hệ thống! Hẹn gặp lại.");
                    break;

                default:
                    System.out.println("⚠️ Lựa chọn không hợp lệ! Vui lòng nhập lại.");
                    break;
            }
        } while (luaChon != 0);

        sc.close();
    }
}