# Phân tích bài 2 - Chặn hành động bằng ngoại lệ

## Tại sao chỉ in log trong `@Before` không thể chặn phương thức gốc?

`@Before` advice chạy **trước** method mục tiêu. Nếu advice chỉ `System.out.println(...)` rồi kết thúc bình thường, AOP xem như không có lỗi gì và sẽ tiếp tục cho method gốc chạy.

Nói cách khác, lệnh in log chỉ tạo tác dụng quan sát (side effect), không thay đổi luồng điều khiển của chương trình.

Để ngăn method gốc thực thi, advice phải:

1. **Ném ngoại lệ (throw Exception)** trong `@Before`, hoặc
2. Dùng `@Around` và chủ động không gọi `proceed()`.

Trong bài này, cách đúng là ném `RuntimeException` khi role hiện tại không phải `ADMIN`. Khi ngoại lệ được ném ra, luồng chạy dừng ngay tại advice và method `add*` không được thực thi.

