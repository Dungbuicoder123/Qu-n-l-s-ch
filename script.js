// Mock Data (Dữ liệu giả lập lấy từ file quanlisach.java của bạn)
const mockBooks = [
    { idSach: "S01", tenSach: "Lập trình Java cơ bản", soLuong: 10, donGia: 150000, tenTacGia: "Nguyễn Văn A", theLoai: "CNTT", soLanMuon: 25 },
    { idSach: "S02", tenSach: "Cấu trúc dữ liệu", soLuong: 0, donGia: 90000, tenTacGia: "Lê Bá B", theLoai: "CNTT", soLanMuon: 18 },
    { idSach: "S03", tenSach: "Đắc nhân tâm", soLuong: 5, donGia: 120000, tenTacGia: "Dale Carnegie", theLoai: "Kỹ năng", soLanMuon: 30 },
    { idSach: "S04", tenSach: "Lập trình Python", soLuong: 8, donGia: 180000, tenTacGia: "Trần Văn C", theLoai: "CNTT", soLanMuon: 22 },
    { idSach: "S05", tenSach: "Nhà giả kim", soLuong: 3, donGia: 95000, tenTacGia: "Paulo Coelho", theLoai: "Văn học", soLanMuon: 15 },
    { idSach: "S06", tenSach: "Tôi tài giỏi bạn cũng thế", soLuong: 2, donGia: 110000, tenTacGia: "Adam Khoo", theLoai: "Kỹ năng", soLanMuon: 12 },
    { idSach: "S07", tenSach: "Mạng máy tính", soLuong: 0, donGia: 200000, tenTacGia: "Phạm Văn D", theLoai: "CNTT", soLanMuon: 5 },
    { idSach: "S08", tenSach: "Harry Potter", soLuong: 7, donGia: 250000, tenTacGia: "J.K. Rowling", theLoai: "Văn học", soLanMuon: 35 },
    { idSach: "S09", tenSach: "Trí tuệ nhân tạo", soLuong: 1, donGia: 300000, tenTacGia: "Hoàng Văn E", theLoai: "CNTT", soLanMuon: 8 },
    { idSach: "S10", tenSach: "Doraemon tập 1", soLuong: 6, donGia: 25000, tenTacGia: "Fujiko F Fujio", theLoai: "Truyện", soLanMuon: 2 },
    { idSach: "S11", tenSach: "Sapiens - Lược sử loài người", soLuong: 15, donGia: 250000, tenTacGia: "Yuval Noah Harari", theLoai: "Lịch sử", soLanMuon: 45 },
    { idSach: "S12", tenSach: "Nghệ thuật tinh tế của việc đếch quan tâm", soLuong: 4, donGia: 125000, tenTacGia: "Mark Manson", theLoai: "Tâm lý học", soLanMuon: 38 },
    { idSach: "S13", tenSach: "Clean Code", soLuong: 6, donGia: 320000, tenTacGia: "Robert C. Martin", theLoai: "CNTT", soLanMuon: 50 },
    { idSach: "S14", tenSach: "Think and Grow Rich", soLuong: 0, donGia: 110000, tenTacGia: "Napoleon Hill", theLoai: "Kinh tế", soLanMuon: 27 },
    { idSach: "S15", tenSach: "Hoàng tử bé", soLuong: 20, donGia: 75000, tenTacGia: "Antoine de Saint-Exupéry", theLoai: "Văn học", soLanMuon: 60 },
    { idSach: "S16", tenSach: "Tâm lý học tội phạm", soLuong: 3, donGia: 155000, tenTacGia: "Stanton E. Samenow", theLoai: "Tâm lý học", soLanMuon: 19 },
    { idSach: "S17", tenSach: "Vũ trụ", soLuong: 2, donGia: 180000, tenTacGia: "Carl Sagan", theLoai: "Khoa học", soLanMuon: 14 },
    { idSach: "S18", tenSach: "Cha giàu cha nghèo", soLuong: 8, donGia: 105000, tenTacGia: "Robert Kiyosaki", theLoai: "Kinh tế", soLanMuon: 41 },
    { idSach: "S19", tenSach: "Dế Mèn phiêu lưu ký", soLuong: 12, donGia: 45000, tenTacGia: "Tô Hoài", theLoai: "Thiếu nhi", soLanMuon: 33 },
    { idSach: "S20", tenSach: "Cây cam ngọt của tôi", soLuong: 0, donGia: 95000, tenTacGia: "José Mauro de Vasconcelos", theLoai: "Văn học", soLanMuon: 21 },
    { idSach: "S21", tenSach: "Nhật ký trong tù", soLuong: 5, donGia: 85000, tenTacGia: "Hồ Chí Minh", theLoai: "Văn học", soLanMuon: 11 },
    { idSach: "S22", tenSach: "Hành trình về phương Đông", soLuong: 9, donGia: 140000, tenTacGia: "Baird T. Spalding", theLoai: "Kỹ năng", soLanMuon: 29 },
    { idSach: "S23", tenSach: "Design Patterns", soLuong: 3, donGia: 280000, tenTacGia: "Gang of Four", theLoai: "CNTT", soLanMuon: 17 },
    { idSach: "S24", tenSach: "Doraemon tập 2", soLuong: 5, donGia: 25000, tenTacGia: "Fujiko F Fujio", theLoai: "Truyện", soLanMuon: 4 },
    { idSach: "S25", tenSach: "Thám tử lừng danh Conan tập 1", soLuong: 1, donGia: 22000, tenTacGia: "Gosho Aoyama", theLoai: "Truyện", soLanMuon: 16 }
];

// Navigation Logic
document.querySelectorAll('.nav-item').forEach(item => {
    item.addEventListener('click', (e) => {
        e.preventDefault();
        
        // Remove active class from all nav items
        document.querySelectorAll('.nav-item').forEach(nav => nav.classList.remove('active'));
        // Add active class to clicked item
        e.currentTarget.classList.add('active');
        
        // Hide all sections
        document.querySelectorAll('.view-section').forEach(section => section.classList.remove('active'));
        
        // Show target section
        const targetId = e.currentTarget.getAttribute('data-target');
        document.getElementById(targetId).classList.add('active');

        // Load data if needed
        if (targetId === 'dashboard') {
            loadAllBooks();
        }
    });
});

// Format Currency
function formatCurrency(amount) {
    return new Intl.NumberFormat('vi-VN', { style: 'currency', currency: 'VND' }).format(amount);
}

// Show Toast Notification
function showToast(message, isError = false) {
    const toast = document.getElementById('toast');
    toast.textContent = message;
    toast.style.background = isError ? '#EF4444' : '#10B981';
    toast.classList.remove('hidden');
    
    setTimeout(() => {
        toast.classList.add('hidden');
    }, 3000);
}

// 1. Dashboard: Load All Books
function loadAllBooks() {
    const tbody = document.getElementById('books-table-body');
    tbody.innerHTML = '';
    
    if (mockBooks.length === 0) {
        tbody.innerHTML = '<tr><td colspan="7" class="text-center">Không có dữ liệu sách.</td></tr>';
        return;
    }

    mockBooks.forEach(book => {
        const tr = document.createElement('tr');
        
        // Badge for stock
        let stockBadge = '';
        if (book.soLuong === 0) stockBadge = '<span class="badge badge-danger">Hết hàng</span>';
        else if (book.soLuong <= 2) stockBadge = `<span class="badge badge-warning">${book.soLuong} (Sắp hết)</span>`;
        else stockBadge = `<span class="badge badge-success">${book.soLuong}</span>`;

        tr.innerHTML = `
            <td><strong>${book.idSach}</strong></td>
            <td>${book.tenSach}</td>
            <td>${book.tenTacGia}</td>
            <td>${book.theLoai}</td>
            <td>${formatCurrency(book.donGia)}</td>
            <td>${stockBadge}</td>
            <td>${book.soLanMuon}</td>
        `;
        tbody.appendChild(tr);
    });
}

// 2. Search Books (mô phỏng search_sach.java)
function searchBooks() {
    const keyword = document.getElementById('searchInput').value.trim().toLowerCase();
    if (!keyword) {
        showToast('Vui lòng nhập từ khóa tìm kiếm', true);
        return;
    }

    const tbody = document.getElementById('search-results-body');
    
    const results = mockBooks.filter(book => 
        book.tenSach.toLowerCase().includes(keyword) || 
        book.tenTacGia.toLowerCase().includes(keyword) ||
        book.theLoai.toLowerCase().includes(keyword) ||
        book.idSach.toLowerCase().includes(keyword)
    );

    tbody.innerHTML = '';
    if (results.length === 0) {
        tbody.innerHTML = `<tr><td colspan="6" class="text-center">Không tìm thấy sách nào phù hợp với "${keyword}"</td></tr>`;
        return;
    }

    results.forEach(book => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td><strong>${book.idSach}</strong></td>
            <td>${book.tenSach}</td>
            <td>${book.tenTacGia}</td>
            <td>${book.theLoai}</td>
            <td>${formatCurrency(book.donGia)}</td>
            <td>${book.soLuong}</td>
        `;
        tbody.appendChild(tr);
    });
}

// Enable Enter key for search
document.getElementById('searchInput').addEventListener('keypress', function (e) {
    if (e.key === 'Enter') searchBooks();
});

// 3. Check Stock (mô phỏng check_ton_kho trong QuanLiKhoSach.java)
function checkStock() {
    const keyword = document.getElementById('stockInput').value.trim().toLowerCase();
    if (!keyword) {
        showToast('Vui lòng nhập tên sách cần kiểm tra', true);
        return;
    }

    const resultDiv = document.getElementById('stock-result');
    resultDiv.classList.add('hidden');

    const book = mockBooks.find(b => b.tenSach.toLowerCase().includes(keyword));

    resultDiv.classList.remove('hidden');
    resultDiv.classList.remove('success', 'error');

    if (book) {
        if (book.soLuong > 0) {
            resultDiv.classList.add('success');
            resultDiv.innerHTML = `
                <h3>✅ CÒN HÀNG</h3>
                <div class="result-details">
                    <p><strong>Sách:</strong> ${book.tenSach} (${book.idSach})</p>
                    <p><strong>Số lượng còn:</strong> ${book.soLuong} cuốn</p>
                    <p><strong>Giá:</strong> ${formatCurrency(book.donGia)}</p>
                    <p><em>Bạn có thể mượn cuốn sách này!</em></p>
                </div>
            `;
        } else {
            resultDiv.classList.add('error');
            resultDiv.innerHTML = `
                <h3>❌ HẾT HÀNG</h3>
                <div class="result-details">
                    <p><strong>Sách:</strong> ${book.tenSach} (${book.idSach})</p>
                    <p><strong>Số lượng:</strong> 0 cuốn</p>
                    <p><em>Sách đã hết, vui lòng liên hệ thủ thư để đặt trước!</em></p>
                </div>
            `;
        }
    } else {
        resultDiv.classList.add('error');
        resultDiv.innerHTML = `
            <h3>❓ KHÔNG TÌM THẤY</h3>
            <p>Không tìm thấy sách nào có tên "${keyword}" trong hệ thống.</p>
        `;
    }
}

document.getElementById('stockInput').addEventListener('keypress', function (e) {
    if (e.key === 'Enter') checkStock();
});

// 4. Trends (mô phỏng check_trend_sach trong muon.java)
function checkTrends() {
    const keyword = document.getElementById('trendInput').value.trim().toLowerCase();
    if (!keyword) {
        showToast('Vui lòng nhập từ khóa hoặc "all"', true);
        return;
    }

    const container = document.getElementById('trend-table-container');
    const tbody = document.getElementById('trend-results-body');
    const summary = document.getElementById('trend-summary');
    
    container.classList.add('hidden');
    summary.classList.add('hidden');

    let results = [];
    let title = "";

    if (keyword === 'all') {
        results = [...mockBooks];
        title = "🏆 BẢNG XẾP HẠNG SÁCH ĐƯỢC MƯỢN NHIỀU NHẤT (TOÀN BỘ KHO)";
    } else {
        results = mockBooks.filter(b => 
            b.tenSach.toLowerCase().includes(keyword) || 
            b.theLoai.toLowerCase().includes(keyword)
        );
        title = `📖 Xu hướng cho: "${keyword}"`;
    }

    if (results.length === 0) {
        showToast(`Không tìm thấy dữ liệu xu hướng cho "${keyword}"`, true);
        return;
    }

    // Sort by soLanMuon descending
    results.sort((a, b) => b.soLanMuon - a.soLanMuon);

    container.classList.remove('hidden');
    summary.classList.remove('hidden');
    
    let tongLuot = results.reduce((sum, book) => sum + book.soLanMuon, 0);
    let trungBinh = (tongLuot / results.length).toFixed(1);

    summary.innerHTML = `
        <h3>${title}</h3>
        <p>Tổng lượt mượn: <strong>${tongLuot}</strong> | Trung bình: <strong>${trungBinh}</strong> lượt/sách</p>
    `;

    tbody.innerHTML = '';
    const maxLuot = Math.max(...results.map(b => b.soLanMuon));

    results.forEach((book, index) => {
        const tr = document.createElement('tr');
        
        // Calculate percentage for trend bar
        const percent = maxLuot > 0 ? (book.soLanMuon / maxLuot) * 100 : 0;
        
        let medal = (index + 1);
        if (index === 0) medal = '🥇 1';
        else if (index === 1) medal = '🥈 2';
        else if (index === 2) medal = '🥉 3';

        tr.innerHTML = `
            <td><strong>${medal}</strong></td>
            <td>${book.tenSach}</td>
            <td>${book.theLoai}</td>
            <td><strong>${book.soLanMuon}</strong></td>
            <td>
                <div class="trend-bar-container">
                    <div class="trend-bar-fill" style="width: ${percent}%"></div>
                </div>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

document.getElementById('trendInput').addEventListener('keypress', function (e) {
    if (e.key === 'Enter') checkTrends();
});

// Initialize dashboard on load
document.addEventListener('DOMContentLoaded', () => {
    loadAllBooks();
});
