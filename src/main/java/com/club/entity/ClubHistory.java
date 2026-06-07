package com.club.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "club_history")
public class ClubHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "club_id", nullable = false)
    private Long clubId;

    @Column(name = "club_no", length = 50)
    private String clubNo;

    @Column(length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String founder;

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

    public Long getClubId() { return clubId; }
    public void setClubId(Long clubId) { this.clubId = clubId; }

    public String getClubNo() { return clubNo; }
    public void setClubNo(String clubNo) { this.clubNo = clubNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFounder() { return founder; }
    public void setFounder(String founder) { this.founder = founder; }

    public LocalDateTime getOriginalCreateTime() { return originalCreateTime; }
    public void setOriginalCreateTime(LocalDateTime originalCreateTime) { this.originalCreateTime = originalCreateTime; }

    public LocalDateTime getOriginalUpdateTime() { return originalUpdateTime; }
    public void setOriginalUpdateTime(LocalDateTime originalUpdateTime) { this.originalUpdateTime = originalUpdateTime; }

    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }

    public String getDeletedBy() { return deletedBy; }
    public void setDeletedBy(String deletedBy) { this.deletedBy = deletedBy; }
}
