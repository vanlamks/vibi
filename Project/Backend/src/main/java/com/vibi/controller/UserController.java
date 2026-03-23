package com.vibi.controller;

import com.vibi.model.User;
import com.vibi.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @PostMapping("/users")
    public ResponseEntity<?> addUser(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String fullName = body.getOrDefault("fullName", email);
        String password = body.get("password");
        int id = userService.addUser(email, password);
        return ResponseEntity.created(URI.create("/api/users/" + id)).body(Map.of("id", id));
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<?> updateUser(@PathVariable int id, @RequestBody Map<String, Object> body) {
        String fullName = (String) body.get("fullName");
        String phone = (String) body.get("phone");
        String address = (String) body.get("address");
        Integer roleId = body.get("roleId") == null ? null : (Integer) body.get("roleId");
        int updated = userService.updateUser(id, fullName, phone, address, roleId);
        return ResponseEntity.ok(Map.of("updated", updated));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable int id) {
        int deleted = userService.deleteUser(id);
        return ResponseEntity.ok(Map.of("deleted", deleted));
    }

    @PostMapping("/log")
    public ResponseEntity<?> log(@RequestBody Map<String, String> body) {
        userService.logEvent(body.get("level"), body.get("message"));
        return ResponseEntity.ok().build();
    }
}
