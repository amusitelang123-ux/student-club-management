package com.club.controller;

import com.club.dto.ApiResponse;
import com.club.entity.Admin;
import com.club.entity.Club;
import com.club.service.ClubService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ClubController {

    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }

    // ========== 管理员接口 ==========

    @GetMapping("/admin/club")
    public ApiResponse<List<Club>> adminList(@RequestParam(required = false) String keyword) {
        return ApiResponse.success(clubService.search(keyword));
    }

    @GetMapping("/admin/club/{id}")
    public ApiResponse<Club> adminGet(@PathVariable Long id) {
        return clubService.findById(id)
                .map(ApiResponse::success)
                .orElse(ApiResponse.error(404, "社团不存在"));
    }

    @PostMapping("/admin/club")
    public ApiResponse<Club> add(@RequestBody Club club) {
        return ApiResponse.success("添加成功", clubService.save(club));
    }

    @PutMapping("/admin/club/{id}")
    public ApiResponse<Club> update(@PathVariable Long id, @RequestBody Club club) {
        try {
            return ApiResponse.success("更新成功", clubService.update(id, club));
        } catch (RuntimeException e) {
            return ApiResponse.error(404, e.getMessage());
        }
    }

    @DeleteMapping("/admin/club/{id}")
    public ApiResponse<?> delete(@PathVariable Long id, HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        try {
            clubService.delete(id, admin.getUsername());
            return ApiResponse.success("删除成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.error(404, e.getMessage());
        }
    }

    // ========== 用户接口 ==========

    @GetMapping("/user/club")
    public ApiResponse<List<Club>> userList(@RequestParam(required = false) String keyword) {
        return ApiResponse.success(clubService.search(keyword));
    }

    @GetMapping("/user/club/{id}")
    public ApiResponse<Club> userGet(@PathVariable Long id) {
        return clubService.findById(id)
                .map(ApiResponse::success)
                .orElse(ApiResponse.error(404, "社团不存在"));
    }
}
