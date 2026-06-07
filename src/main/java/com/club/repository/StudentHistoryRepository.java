package com.club.repository;

import com.club.entity.StudentHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentHistoryRepository extends JpaRepository<StudentHistory, Long> {
    List<StudentHistory> findAllByOrderByDeletedAtDesc();
    List<StudentHistory> findByNameContainingOrStudentNoContainingOrderByDeletedAtDesc(String name, String studentNo);
}
