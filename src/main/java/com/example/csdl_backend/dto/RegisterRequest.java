package com.example.csdl_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank
    @Size(min = 3, max = 20)
    private String username;

    @NotBlank
    @Size(min = 6)
    private String password;

    @NotBlank
    @Email
    private String email;

    private String role = "USER"; // Mặc định là USER

    // THÊM GETTER THỦ CÔNG (BẮT BUỘC)
    public String getRole() {
        return role;
    }

    // GETTER & SETTER KHÁC (BẮT BUỘC)
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public void setRole(String role) { this.role = role; }
}