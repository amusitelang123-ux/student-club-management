package com.club.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "member_history")
public class MemberHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "club_id")
    private Long clubId;

    @Column(length = 50)
    private String role;

    @Column(name = "join_date")
    private LocalDate joinDate;

    @Column(name = "original_create_time")
    private LocalDateTime originalCreateTime;

    @Column(name = "original_update_time")
    private LocalDateTime originalUpdateTime;

    @Column(name = "deleted_at", nullable = false)
    private LocalDateTime deletedAt;

    @Column(name = "deleted_by", length = 100)
    private String deletedBy;

    @PrePersist
    protected void onCreate() {
        if (deletedAt == null) {
            deletedAt = LocalDateTime.now();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Long getClubId() { return clubId; }
    public void setClubId(Long clubId) { this.clubId = clubId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }

    public LocalDateTime getOriginalCreateTime() { return originalCreateTime; }
    public void setOriginalCreateTime(LocalDateTime originalCreateTime) { this.originalCreateTime = originalCreateTime; }

    public LocalDateTime getOriginalUpdateTime() { return originalUpdateTime; }
    public void setOriginalUpdateTime(LocalDateTime originalUpdateTime) { this.originalUpdateTime = originalUpdateTime; }

    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }

    public String getDeletedBy() { return deletedBy; }
    public void setDeletedBy(String deletedBy) { this.deletedBy = deletedBy; }
}
