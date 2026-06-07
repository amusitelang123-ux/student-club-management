package com.club.controller;

import com.club.dto.ApiResponse;
import com.club.entity.ClubHistory;
import com.club.entity.MemberHistory;
import com.club.entity.StudentHistory;
import com.club.service.HistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/history")
public class HistoryController {

    private final HistoryService historyService;

    public HistoryController(HistoryService historyService) {
        this.historyService = historyService;
    }

    @GetMapping("/student")
    public ApiResponse<List<StudentHistory>> studentHistory(
            @RequestParam(required = false) String keyword) {
        return ApiResponse.success(historyService.searchStudentHistory(keyword));
    }

    @PostMapping("/student/{id}/restore")
    public ApiResponse<?> restoreStudent(@PathVariable Long id) {
        try {
            historyService.restoreStudent(id);
            return ApiResponse.success("恢复成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @GetMapping("/club")
    public ApiResponse<List<ClubHistory>> clubHistory(
            @RequestParam(required = false) String keyword) {
        return ApiResponse.success(historyService.searchClubHistory(keyword));
    }

    @PostMapping("/club/{id}/restore")
    public ApiResponse<?> restoreClub(@PathVariable Long id) {
        try {
            historyService.restoreClub(id);
            return ApiResponse.success("恢复成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }

    @GetMapping("/member")
    public ApiResponse<List<MemberHistory>> memberHistory(
            @RequestParam(required = false) String keyword) {
        return ApiResponse.success(historyService.searchMemberHistory(keyword));
    }

    @PostMapping("/member/{id}/restore")
    public ApiResponse<?> restoreMember(@PathVariable Long id) {
        try {
            historyService.restoreMember(id);
            return ApiResponse.success("恢复成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.error(400, e.getMessage());
        }
    }
}
