package com.club.controller;

import com.club.dto.ApiResponse;
import com.club.dto.MemberVO;
import com.club.entity.Admin;
import com.club.entity.Student;
import com.club.service.MemberService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // ========== 管理员接口 ==========

    @GetMapping("/admin/member")
    public ApiResponse<List<MemberVO>> adminList(@RequestParam(required = false) String keyword) {
        return ApiResponse.success(memberService.searchVO(keyword));
    }

    @GetMapping("/admin/member/club/{clubId}")
    public ApiResponse<List<MemberVO>> adminListByClub(@PathVariable Long clubId) {
        return ApiResponse.success(memberService.findByClubIdVO(clubId));
    }

    @PostMapping("/admin/member")
    public ApiResponse<MemberVO> add(@RequestBody Map<String, Object> body) {
        Long studentId = Long.valueOf(body.get("studentId").toString());
        Long clubId = Long.valueOf(body.get("clubId").toString());
        String role = (String) body.getOrDefault("role", "member");
        try {
            return ApiResponse.success("添加成功", memberService.join(studentId, clubId, role));
        } catch (RuntimeException e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @PutMapping("/admin/member/{id}/role")
    public ApiResponse<MemberVO> updateRole(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            return ApiResponse.success("更新成功", memberService.updateRole(id, body.get("role")));
        } catch (RuntimeException e) {
            return ApiResponse.error(404, e.getMessage());
        }
    }

    @DeleteMapping("/admin/member/{id}")
    public ApiResponse<?> delete(@PathVariable Long id, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        try {
            memberService.delete(id, admin.getUsername());
            return ApiResponse.success("删除成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.error(404, e.getMessage());
        }
    }

    // ========== 用户接口 ==========

    @GetMapping("/user/member/my")
    public ApiResponse<List<MemberVO>> myMemberships(HttpSession session) {
        Student student = (Student) session.getAttribute("student");
        return ApiResponse.success(memberService.findByStudentIdVO(student.getId()));
    }

    @PostMapping("/user/member/join")
    public ApiResponse<MemberVO> join(@RequestBody Map<String, Object> body, HttpSession session) {
        Student student = (Student) session.getAttribute("student");
        Long clubId = Long.valueOf(body.get("clubId").toString());
        try {
            return ApiResponse.success("加入成功", memberService.join(student.getId(), clubId, "member"));
        } catch (RuntimeException e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }
}
