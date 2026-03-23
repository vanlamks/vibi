Tổng quan kiến trúc dự án Vibi

1. Mục tiêu
- Hệ thống gồm Backend (Java Spring Boot) và Frontend (Single Page App) kết nối tới SQL Server (file `nw.sql`).
- Mục tiêu chính: ngăn chặn tấn công injection (SQL/Command/Script), đảm bảo dữ liệu an toàn.

2. Thành phần
- Database: SQL Server, các bảng và thủ tục lưu trong `Project/Database/nw.sql` và `Project/Database/DB_PROCEDURES.sql`.
- Backend: Spring Boot exposes REST API, gọi stored procedures thay vì xây dựng dynamic SQL ở tầng ứng dụng.
- Frontend: gọi API Backend, thực hiện validation ở client và server.

3. Luồng hoạt động chính
- Frontend -> Backend: gọi REST API (JSON) với dữ liệu đã validate cơ bản.
- Backend: validate sâu, map tới stored procedure (sử dụng PreparedStatement / SimpleJdbcCall), trả JSON.
- Database: stored procedures nhận tham số typed, xử lý logic, không dùng dynamic SQL.

4. Stored procedures mẫu (tên đề xuất)
- `usp_GetUsers(@Search NVARCHAR(100))`
- `usp_AddUser(@Username NVARCHAR(50), @PasswordHash NVARCHAR(200))`
- `usp_UpdateUser(@Id INT, @Username NVARCHAR(50))`
- `usp_DeleteUser(@Id INT)`
- `usp_LogEvent(@Level NVARCHAR(10), @Message NVARCHAR(MAX))`

5. Bảo mật & quyền truy cập DB
- Dùng tài khoản DB có quyền tối thiểu (chỉ execute trên proc, không cấp quyền trực tiếp trên bảng khi có thể).
- Không build SQL động bằng concat; nếu cần, validate/whitelist đầu vào rồi dùng sp an toàn.

6. Ghi chú
- Mọi endpoint quan trọng phải enforce server-side validation, rate-limiting và logging.
- Xem `SECURITY.md` để biết các biện pháp chống injection chi tiết.
