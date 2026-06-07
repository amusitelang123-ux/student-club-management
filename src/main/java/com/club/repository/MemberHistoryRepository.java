package com.club.repository;

import com.club.entity.MemberHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberHistoryRepository extends JpaRepository<MemberHistory, Long> {
    List<MemberHistory> findAllByOrderByDeletedAtDesc();
    List<MemberHistory> findByRoleContainingOrderByDeletedAtDesc(String role);
}
