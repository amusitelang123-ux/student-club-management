package com.club.controller;

import com.club.dto.ApiResponse;
import com.club.dto.LoginRequest;
import com.club.entity.Admin;
import com.club.entity.Student;
import com.club.service.AdminService;
import com.club.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

@RestController
public class LoginController {

    private final AdminService adminService;
    private final StudentService studentService;

    public LoginController(AdminService adminService, StudentService studentService) {
        this.adminService = adminService;
        this.studentService = studentService;
    }

    @PostMapping("/admin/login")
    public ApiResponse<?> adminLogin(@RequestBody LoginRequest request, HttpSession session) {
        Admin admin = adminService.login(request.getUsername(), request.getPassword());
        if (admin == null) {
            return ApiResponse.error(401, "管理员用户名或密码错误");
        }
        session.setAttribute("admin", admin);
        return ApiResponse.success("登录成功", admin);
    }

    @PostMapping("/admin/logout")
    public ApiResponse<?> adminLogout(HttpSession session) {
        session.invalidate();
        return ApiResponse.success("已退出登录", null);
    }

    @PostMapping("/user/login")
    public ApiResponse<?> userLogin(@RequestBody LoginRequest request, HttpSession session) {
        Student student = studentService.login(request.getUsername(), request.getPassword());
        if (student == null) {
            return ApiResponse.error(401, "学号或密码错误");
        }
        session.setAttribute("student", student);
        return ApiResponse.success("登录成功", student);
    }

    @PostMapping("/user/logout")
    public ApiResponse<?> userLogout(HttpSession session) {
        session.invalidate();
        return ApiResponse.success("已退出登录", null);
    }
}
