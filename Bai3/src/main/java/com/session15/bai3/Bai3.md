1. Input / Output
*Input (từ URL)
?page=1
&size=10
&status=DELIVERED
&sortBy=createdAt
&direction=desc

| Param     | Ý nghĩa        |
| --------- | -------------- |
| page      | số trang       |
| size      | số item/trang  |
| status    | trạng thái đơn |
| sortBy    | cột sắp xếp    |
| direction | asc / desc     |

*Output (Model → View)
orders      → danh sách đơn hàng
currentPage → trang hiện tại
totalPages  → tổng số trang
totalItems  → tổng số đơn
status      → trạng thái filter
sortBy      → cột sort
direction   → hướng sort

2.Giải pháp sử dụng

| Tính năng  | Spring Data dùng |
| ---------- | ---------------- |
| Phân trang | `Page`           |
| Điều hướng | `Pageable`       |
| Sắp xếp    | `Sort`           |

3.Luồng xử lý
Browser (URL)
↓
Controller (nhận param)
↓
Service (validate + xử lý bẫy)
↓
Repository (query DB bằng Page)
↓
Controller (add model)
↓
View (Thymeleaf)

Xử lý bãy dữ liệu
-Bẫy 1: page âm hoặc quá lớn
+Cách xử lý:
if (page < 0) page = 0;

if (page >= totalPages) page = totalPages - 1;

Bẫy 2: sortBy không hợp lệ
Whitelist:

List<String> allowedSort = List.of("createdAt", "totalAmount");

if (!allowedSort.contains(sortBy)) {
sortBy = "createdAt";
}