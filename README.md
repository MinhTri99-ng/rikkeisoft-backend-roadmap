# 🚀 Java Backend & Algorithms Roadmap (Target: Rikkeisoft 04/2027)

Kho lưu trữ quá trình rèn luyện tư duy giải thuật (NeetCode 150 / Blind 75), cấu trúc dữ liệu và kỹ thuật phát triển Backend với **Java 17/21 & Spring Boot**.

---

## 🧠 Quy trình 5 Bước "Giải Phẫu" Một Bài Toán Bất Kỳ

1. **Đọc "từ khóa vàng" trong đề:**
   * *Mảng con / Chuỗi con liền kề (Subarray/Substring)* $\rightarrow$ Sliding Window, Prefix/Suffix Array, DP.
   * *Mảng đã sắp xếp / Tìm giá trị tối ưu min-max* $\rightarrow$ Two Pointers, Binary Search.
   * *Ma trận 2D / Mạng lưới / Quan hệ phụ thuộc* $\rightarrow$ BFS, DFS, Topological Sort, Union-Find.
   * *Liệt kê tất cả tổ hợp / hoán vị ($N \le 20$)* $\rightarrow$ Backtracking.
2. **Kiểm tra giới hạn kích thước ($N$):**
   * $N \le 10^5$ $\rightarrow$ Bắt buộc độ phức tạp **$O(N)$** hoặc **$O(N \log N)$** (loại bỏ ngay vòng lặp lồng nhau $O(N^2)$).
3. **Chạy tay trên ví dụ nhỏ:** Tìm quy luật chuyển trạng thái hoặc "điểm nối" giữa các phần dữ liệu.
4. **Chọn cấu trúc dữ liệu lưu trữ:** Dùng HashMap, Stack, Queue, Heap hoặc mảng phụ (`left[]`, `right[]`, `dp[]`) để tránh tính toán lặp lại.
5. **Rà soát trường hợp biên (Edge Cases):** Mảng rỗng, mảng 1 phần tử, dữ liệu đã sắp xếp sẵn, hoặc phần tử ở đầu/cuối mảng.

---

## 🗺️ Bản Đồ 5 Thuật Toán Cốt Lõi & 12 Kỹ Thuật Giải Bài (Patterns)

### I. 5 Nhóm Thuật Toán Cốt Lõi
* **Searching & Sorting:** Binary Search, Quick Sort, Merge Sort.
* **Graph & Tree Traversal:** BFS (loang theo chiều rộng), DFS (đệ quy/ngăn xếp chiều sâu), Dijkstra, Topological Sort, Union-Find.
* **Dynamic Programming (DP):** Quy hoạch động 1D/2D, Knapsack, LIS.
* **Greedy:** Tham lam chọn phương án tối ưu cục bộ tại mỗi bước (thường sắp xếp trước).
* **Backtracking:** Quay lui thử sai toàn bộ không gian trạng thái.

### II. 12 Kỹ Thuật (Patterns) Thực Chiến

| STT | Kỹ thuật (Pattern) | Dấu hiệu nhận biết trong đề bài | Bài tập tiêu biểu |
| :--- | :--- | :--- | :--- |
| **01** | **Hash Map / Hash Set** | Tra cứu nhanh $O(1)$, đếm tần suất, kiểm tra trùng lặp, tìm cặp tổng bằng $K$. | Two Sum, Group Anagrams |
| **02** | **Two Pointers** | Mảng/chuỗi đã sắp xếp, duyệt từ 2 đầu vào giữa, kiểm tra đối xứng. | 3Sum, Container With Most Water |
| **03** | **Sliding Window** | Tìm **mảng con / chuỗi con liền kề** dài nhất hoặc ngắn nhất thỏa điều kiện. | Longest Substring Without Repeating Characters |
| **04** | **Prefix / Suffix Array** | Tính tổng đoạn liên tục, hoặc **sửa/xóa tối đa 1 phần tử** để nối 2 nửa trái – phải. | Product of Array Except Self, **LC 3738** |
| **05** | **Monotonic Stack** | Tìm phần tử lớn hơn / nhỏ hơn gần nhất bên trái hoặc bên phải. | Daily Temperatures, Largest Rectangle in Histogram |
| **06** | **Binary Search on Answer** | Tìm giá trị tối ưu $X$ trong khoảng `[min, max]` qua hàm kiểm tra `canDo(X)`. | Koko Eating Bananas |
| **07** | **Fast & Slow Pointers** | Linked List phát hiện chu trình hoặc tìm điểm chính giữa. | Linked List Cycle |
| **08** | **Heap / Priority Queue** | Từ khóa **"Top K..."**, **"K phần tử lớn/nhỏ nhất"**, tìm trung vị luồng dữ liệu. | Kth Largest Element in an Array |
| **09** | **Intervals** | Danh sách khoảng `[start, end]`, gộp khoảng chồng chéo, xếp lịch. | Merge Intervals, Meeting Rooms II |
| **10** | **Trie** | Từ điển lớn, gợi ý tự động hoàn thành (Autocomplete), tiền tố chung. | Implement Trie, Word Search II |
| **11** | **Bit Manipulation** | Số xuất hiện lẻ lần (`XOR`), kiểm tra lũy thừa của 2, tối ưu trạng thái bit. | Single Number, Number of 1 Bits |
| **12** | **Union-Find** | Kiểm tra kết nối động giữa các đỉnh, đếm thành phần liên thông. | Number of Connected Components |

---

## 📂 Cấu Trúc Thư Mục
* `algorithms/`: Lời giải chi tiết các bài toán LeetCode / NeetCode bằng Java (kèm phân tích độ phức tạp Time/Space).
