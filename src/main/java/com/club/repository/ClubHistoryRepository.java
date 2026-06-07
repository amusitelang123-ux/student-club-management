package com.club.repository;

import com.club.entity.ClubHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClubHistoryRepository extends JpaRepository<ClubHistory, Long> {
    List<ClubHistory> findAllByOrderByDeletedAtDesc();
    List<ClubHistory> findByNameContainingOrClubNoContainingOrderByDeletedAtDesc(String name, String clubNo);
}
