Backend README — Kết nối tới SQL Server và gọi Stored Procedures

1) Cấu hình (application.properties)
spring.datasource.url=jdbc:sqlserver://<DB_HOST>:1433;databaseName=<DB_NAME>
spring.datasource.username=<APP_DB_USER>
spring.datasource.password=<APP_DB_PASSWORD>
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

2) Gợi ý thiết kế
- Dùng `JdbcTemplate` hoặc `NamedParameterJdbcTemplate` cho truy vấn tham số.
- Dùng `SimpleJdbcCall` để gọi stored procedures an toàn.

3) Ví dụ Java (Spring) gọi stored procedure an toàn

```java
// Autowire JdbcTemplate
@Service
public class UserService {
    private final JdbcTemplate jdbcTemplate;

    public UserService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int addUser(String username, String passwordHash) {
        SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withProcedureName("usp_AddUser");
        MapSqlParameterSource in = new MapSqlParameterSource()
            .addValue("Username", username)
            .addValue("PasswordHash", passwordHash);
        Map<String, Object> out = call.execute(in);
        Object id = out.get("NewId");
        return id == null ? -1 : ((Number) id).intValue();
    }
}
```

4) Bảo mật
- Validate input trên server trước khi gọi DB.
- Hash mật khẩu bằng bcrypt/argon2 trước khi lưu.
- Dùng connection pooling (HikariCP) và tài khoản DB quyền tối thiểu.
