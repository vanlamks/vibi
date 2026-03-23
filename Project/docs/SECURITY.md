Chống SQL Injection và các biện pháp bảo mật cho Vibi

1. Nguyên tắc chung
- Luôn validate và sanitize dữ liệu ở server-side (không chỉ client-side).
- Dùng truy vấn tham số hoá (prepared statements) hoặc stored procedures có tham số typed.
- Tránh build SQL động bằng concat string. Nếu bắt buộc, phải whitelist và escape mọi input.

2. Ở tầng Backend (Java Spring Boot)
- Sử dụng `JdbcTemplate` hoặc `NamedParameterJdbcTemplate` với tham số.
- Khi gọi stored procedure, dùng `SimpleJdbcCall` hoặc `CallableStatement` với tham số.
- Sử dụng ORM (JPA/Hibernate) tránh raw queries; khi cần native query, dùng parameter binding.

3. Ở tầng Database
- Stored procedures phải nhận tham số typed và thực thi logic không dùng dynamic SQL.
- Tạo một tài khoản DB dành cho ứng dụng với quyền tối thiểu (chỉ EXECUTE trên các proc cần thiết).

4. Ở tầng Frontend
- Thực hiện validation cơ bản (required, format) để giảm gọi API không hợp lệ.
- Encode output khi render HTML (tránh XSS).
- Sử dụng CSRF token cho form nếu dùng cookie-based auth.

5. Kiểm tra và logging
- Log các yêu cầu nghi ngờ (nhưng không log thông tin nhạy cảm như mật khẩu thô).
- Sử dụng báo cáo lỗi và cảnh báo khi phát hiện pattern injection.

6. Công cụ bổ trợ
- Sử dụng prepared statements scanners, static analysis, và chạy penetration test định kỳ.
