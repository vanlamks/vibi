package com.vibi.service;

import com.vibi.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final JdbcTemplate jdbcTemplate;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(JdbcTemplate jdbcTemplate, BCryptPasswordEncoder passwordEncoder) {
        this.jdbcTemplate = jdbcTemplate;
        this.passwordEncoder = passwordEncoder;
    }

    // Call stored procedure sp_GetAllUsers
    public List<User> getUsers() {
        SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withSchemaName("dbo").withProcedureName("sp_GetAllUsers");
        Map<String, Object> out = call.execute();
        Object rs = out.get("#result-set-1");
        List<User> users = new ArrayList<>();
        if (rs instanceof List) {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> rows = (List<Map<String, Object>>) rs;
            for (Map<String, Object> row : rows) {
                users.add(mapRow(row));
            }
        }
        return users;
    }

    // Register user by calling sp_RegisterUser (maps username -> Email + FullName)
    public int addUser(String username, String password) {
        // username is treated as Email and FullName for demo purposes
        SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withSchemaName("dbo").withProcedureName("sp_RegisterUser");
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("FullName", username)
                .addValue("Email", username)
                .addValue("PlainPassword", password)
                .addValue("Phone", null)
                .addValue("Address", null)
                .addValue("RoleName", "User");
        Map<String, Object> out = call.execute(params);
        Object newId = out.get("NewUserId");
        if (newId instanceof Number) return ((Number) newId).intValue();
        return -1;
    }

    public int updateUser(int userId, String fullName, String phone, String address, Integer roleId) {
        SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withSchemaName("dbo").withProcedureName("sp_UpdateUser");
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("UserId", userId)
                .addValue("FullName", fullName)
                .addValue("Phone", phone)
                .addValue("Address", address)
                .addValue("RoleId", roleId);
        Map<String, Object> out = call.execute(params);
        // SP returns a message; return 1 to indicate success
        return 1;
    }

    public int deleteUser(int userId) {
        SimpleJdbcCall call = new SimpleJdbcCall(jdbcTemplate).withSchemaName("dbo").withProcedureName("sp_DeleteUser");
        MapSqlParameterSource params = new MapSqlParameterSource().addValue("UserId", userId);
        call.execute(params);
        return 1;
    }

    public void logEvent(String level, String message) {
        // Use AuditLogs insert directly if needed; here insert into AuditLogs
        jdbcTemplate.update("INSERT INTO AuditLogs (TableName, OperationType, OldValues, NewValues, CreatedAt) VALUES (?,?,?,?,?)",
                "Application", level, null, message, LocalDateTime.now());
    }

    private User mapRow(Map<String, Object> row) {
        User u = new User();
        u.setUserId(((Number) row.getOrDefault("UserId", row.get("userId"))).intValue());
        u.setFullName((String) row.getOrDefault("FullName", row.get("fullName")));
        u.setEmail((String) row.getOrDefault("Email", row.get("email")));
        u.setPhone((String) row.getOrDefault("Phone", row.get("phone")));
        u.setAddress((String) row.getOrDefault("Address", row.get("address")));
        Object isActive = row.getOrDefault("IsActive", row.get("isActive"));
        if (isActive != null) u.setIsActive(((Number) isActive).intValue() == 1);
        u.setRoleName((String) row.getOrDefault("RoleName", row.get("roleName")));
        // CreatedAt/LastLoginAt may come as java.sql.Timestamp
        Object ca = row.getOrDefault("CreatedAt", row.get("createdAt"));
        if (ca instanceof java.sql.Timestamp) u.setCreatedAt(((java.sql.Timestamp) ca).toLocalDateTime());
        Object la = row.getOrDefault("LastLoginAt", row.get("lastLoginAt"));
        if (la instanceof java.sql.Timestamp) u.setLastLoginAt(((java.sql.Timestamp) la).toLocalDateTime());
        Object ua = row.getOrDefault("UpdatedAt", row.get("updatedAt"));
        if (ua instanceof java.sql.Timestamp) u.setUpdatedAt(((java.sql.Timestamp) ua).toLocalDateTime());
        return u;
    }
}
