package com.club.controller;

import com.club.dto.ApiResponse;
import com.club.entity.Admin;
import com.club.entity.Student;
import com.club.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ApiResponse<List<Student>> list(@RequestParam(required = false) String keyword) {
        return ApiResponse.success(studentService.search(keyword));
    }

    @GetMapping("/{id}")
    public ApiResponse<Student> get(@PathVariable Long id) {
        return studentService.findById(id)
                .map(ApiResponse::success)
                .orElse(ApiResponse.error(404, "学生不存在"));
    }

    @PostMapping
    public ApiResponse<Student> add(@RequestBody Student student) {
        if (studentService.findByStudentNo(student.getStudentNo()).isPresent()) {
            return ApiResponse.error(400, "学号已存在");
        }
        return ApiResponse.success("添加成功", studentService.save(student));
    }

    @PutMapping("/{id}")
    public ApiResponse<Student> update(@PathVariable Long id, @RequestBody Student student) {
        try {
            return ApiResponse.success("更新成功", studentService.update(id, student));
        } catch (RuntimeException e) {
            return ApiResponse.error(404, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        try {
            studentService.delete(id, admin.getUsername());
            return ApiResponse.success("删除成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.error(404, e.getMessage());
        }
    }
}
