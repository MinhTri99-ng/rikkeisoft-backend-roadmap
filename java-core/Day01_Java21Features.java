import java.util.Optional;

/**
 * GHI CHÚ NGÀY 1: JAVA 17/21 CORE FEATURES
 * Mục tiêu: Hiểu và áp dụng Record, Sealed Interface, Optional trong Backend.
 */

// 1. SEALED INTERFACE: Giới hạn quyền kế thừa (chỉ các class sau từ khóa 'permits' mới được triển khai)
sealed interface KetQuaThanhToan permits ThanhCong, ThatBai, DangXuLy {}

// 2. RECORD: Class chứa dữ liệu bất biến (Immutable DTO)
// Tự động sinh constructor, getter không có chữ 'get' (vd: s.maGiaoDich()), equals(), hashCode(), toString()
record ThanhCong(String maGiaoDich, long soTienVnd) implements KetQuaThanhToan {}
record ThatBai(String maLoi, String lyDo) implements KetQuaThanhToan {}
record DangXuLy(String maGiaoDich) implements KetQuaThanhToan {}

public class Day01_Java21Features {
    public static void main(String[] args) {
        // --- PHẦN 1: SEALED + RECORD + SWITCH EXPRESSION ---
        KetQuaThanhToan ketQua = xuLyThanhToan(250_000);

        // Vì KetQuaThanhToan là 'sealed', Java biết chắc chỉ có đúng 3 trường hợp này (không cần nhánh default)
        String thongBao = switch (ketQua) {
            case ThanhCong tc -> "Giao dịch thành công! Mã: " + tc.maGiaoDich() + " | Số tiền: " + tc.soTienVnd() + "đ";
            case ThatBai tb   -> "Giao dịch thất bại [" + tb.maLoi() + "]: " + tb.lyDo();
            case DangXuLy dxl -> "Giao dịch " + dxl.maGiaoDich() + " đang chờ ngân hàng xác nhận...";
        };
        System.out.println(thongBao);

        // --- PHẦN 2: OPTIONAL (CHỐNG LỖI NULLPOINTEREXCEPTION) ---
        // Giả lập tìm email người dùng trong DB (ID = 99 không tồn tại -> trả về Optional.empty())
        String emailGuiThongBao = timEmailTheoId(99)
                .map(String::trim)                // Nếu có giá trị thì cắt khoảng trắng
                .map(String::toLowerCase)         // Chuyển thành chữ thường
                .orElse("support@rikkeisoft.com"); // Nếu rỗng (null) thì lấy giá trị dự phòng an toàn

        System.out.println("Gửi biên lai tới: " + emailGuiThongBao);
    }

    static KetQuaThanhToan xuLyThanhToan(long soTien) {
        if (soTien <= 0) {
            return new ThatBai("ERR_INVALID_AMOUNT", "Số tiền thanh toán phải lớn hơn 0");
        }
        return new ThanhCong("TXN_20261213_99", soTien);
    }

    static Optional<String> timEmailTheoId(int userId) {
        if (userId == 1) {
            return Optional.of("TriLe.Backend@Rikkeisoft.com");
        }
        return Optional.empty(); // Thay vì trả về 'null' gây nguy hiểm
    }
}
