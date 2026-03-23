RECODE / Ghi chú sửa code

- 2026-03-23: Tạo bộ tài liệu kiến trúc, API và security (ARCHITECTURE.md, API_SPEC.md, SECURITY.md).
- Thêm ví dụ stored procedures an toàn (Project/Database/DB_PROCEDURES.sql).
- Thêm README hướng dẫn Backend/Frontend kết nối an toàn tới DB.

Ghi chú khi chỉnh code:
- Không dùng string concatenation để build SQL.
- Mọi thay đổi DB schema phải kèm stored procedure mới và kiểm tra quyền execute.
