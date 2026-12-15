import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // Chỉ xử lý khi chạm vào góc trên-trái của một mảnh ruộng mới
                if (land[r][c] == 1) {
                    int r1 = r;
                    int c1 = c;
                    int r2 = r;
                    int c2 = c;

                    // 1. Mở rộng sang phải hết cỡ để tìm cột cuối (c2)
                    while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                        c2++;
                    }

                    // 2. Mở rộng xuống dưới hết cỡ để tìm hàng cuối (r2)
                    while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                        r2++;
                    }

                    // 3. Lưu tọa độ 2 góc [r1, c1, r2, c2]
                    result.add(new int[]{r1, c1, r2, c2});

                    // 4. Đánh dấu toàn bộ mảnh ruộng này thành 0 (đã duyệt)
                    for (int i = r1; i <= r2; i++) {
                        for (int j = c1; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }
                }
            }
        }

        // Chuyển List<int[]> sang mảng 2 chiều int[][] đúng kiểu trả về
        return result.toArray(new int[result.size()][]);
    }
}
