API Spec - Backend endpoints mapping to stored procedures

Base URL: `/api`

1) GET /api/users
- Mô tả: Lấy danh sách người dùng, hỗ trợ tìm kiếm.
- Query params: `search` (optional)
- Backend: gọi `sp_GetAllUsers()` hoặc `sp_GetUserById` khi cần
- Response: 200 OK, JSON array of users

2) POST /api/users
- Mô tả: Thêm người dùng mới
- Body (JSON): { "email": string, "fullName": string, "password": string }
- Backend: gọi `sp_RegisterUser(@FullName,@Email,@Phone,@Address,@PlainPassword,@RoleName)`
- Response: 201 Created, { "id": newId }

3) PUT /api/users/{id}
- Mô tả: Cập nhật thông tin người dùng
- Path param: `id` (int)
- Body: { "fullName": string, "phone": string, "address": string, "roleId": int }
- Backend: gọi `sp_UpdateUser(@UserId, @FullName, @Phone, @Address, @RoleId)`

4) DELETE /api/users/{id}
- Mô tả: Xoá người dùng
- Backend: gọi `sp_DeleteUser(@UserId)`

5) POST /api/log
- Mô tả: Ghi log sự kiện (internal)
- Body: { "level": "INFO|WARN|ERROR", "message": string }
- Backend: ghi vào `AuditLogs` hoặc gọi `sp_LogAIRequest` cho AI logs

Validation rules (server-side):
- `email`: non-empty, valid email format, length <= 150.
- `password`: enforce minimal length and complexity; SP handles hashing in this schema.
