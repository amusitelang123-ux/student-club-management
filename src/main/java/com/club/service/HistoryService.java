package com.club.service;

import com.club.entity.*;
import com.club.repository.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HistoryService {

    @PersistenceContext
    private EntityManager em;

    private final StudentHistoryRepository studentHistoryRepository;
    private final ClubHistoryRepository clubHistoryRepository;
    private final MemberHistoryRepository memberHistoryRepository;
    private final StudentRepository studentRepository;
    private final ClubRepository clubRepository;
    private final MemberRepository memberRepository;

    public HistoryService(StudentHistoryRepository studentHistoryRepository,
                          ClubHistoryRepository clubHistoryRepository,
                          MemberHistoryRepository memberHistoryRepository,
                          StudentRepository studentRepository,
                          ClubRepository clubRepository,
                          MemberRepository memberRepository) {
        this.studentHistoryRepository = studentHistoryRepository;
        this.clubHistoryRepository = clubHistoryRepository;
        this.memberHistoryRepository = memberHistoryRepository;
        this.studentRepository = studentRepository;
        this.clubRepository = clubRepository;
        this.memberRepository = memberRepository;
    }

    public List<StudentHistory> getStudentHistory() {
        return studentHistoryRepository.findAllByOrderByDeletedAtDesc();
    }

    public List<StudentHistory> searchStudentHistory(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return studentHistoryRepository.findAllByOrderByDeletedAtDesc();
        }
        return studentHistoryRepository.findByNameContainingOrStudentNoContainingOrderByDeletedAtDesc(keyword, keyword);
    }

    public List<ClubHistory> getClubHistory() {
        return clubHistoryRepository.findAllByOrderByDeletedAtDesc();
    }

    public List<ClubHistory> searchClubHistory(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return clubHistoryRepository.findAllByOrderByDeletedAtDesc();
        }
        return clubHistoryRepository.findByNameContainingOrClubNoContainingOrderByDeletedAtDesc(keyword, keyword);
    }

    public List<MemberHistory> getMemberHistory() {
        return memberHistoryRepository.findAllByOrderByDeletedAtDesc();
    }

    public List<MemberHistory> searchMemberHistory(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return memberHistoryRepository.findAllByOrderByDeletedAtDesc();
        }
        return memberHistoryRepository.findByRoleContainingOrderByDeletedAtDesc(keyword);
    }

    @Transactional
    public void restoreStudent(Long historyId) {
        StudentHistory h = studentHistoryRepository.findById(historyId)
                .orElseThrow(() -> new RuntimeException("历史记录不存在"));

        // 使用原生 SQL 保留原始 ID
        em.createNativeQuery(
            "INSERT INTO student (id, student_no, name, password, gender, phone, email, class_name, create_time, update_time) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
            .setParameter(1, h.getStudentId())
            .setParameter(2, h.getStudentNo())
            .setParameter(3, h.getName())
            .setParameter(4, h.getPassword())
            .setParameter(5, h.getGender())
            .setParameter(6, h.getPhone())
            .setParameter(7, h.getEmail())
            .setParameter(8, h.getClassName())
            .setParameter(9, h.getOriginalCreateTime())
            .setParameter(10, h.getOriginalUpdateTime())
            .executeUpdate();

        studentHistoryRepository.delete(h);
    }

    @Transactional
    public void restoreClub(Long historyId) {
        ClubHistory h = clubHistoryRepository.findById(historyId)
                .orElseThrow(() -> new RuntimeException("历史记录不存在"));

        // 使用原生 SQL 保留原始 ID
        em.createNativeQuery(
            "INSERT INTO club (id, club_no, name, description, founder, create_time, update_time) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)")
            .setParameter(1, h.getClubId())
            .setParameter(2, h.getClubNo())
            .setParameter(3, h.getName())
            .setParameter(4, h.getDescription())
            .setParameter(5, h.getFounder())
            .setParameter(6, h.getOriginalCreateTime())
            .setParameter(7, h.getOriginalUpdateTime())
            .executeUpdate();

        clubHistoryRepository.delete(h);
    }

    @Transactional
    public void restoreMember(Long historyId) {
        MemberHistory h = memberHistoryRepository.findById(historyId)
                .orElseThrow(() -> new RuntimeException("历史记录不存在"));

        if (!studentRepository.existsById(h.getStudentId())) {
            throw new RuntimeException("关联的学生(ID=" + h.getStudentId() + ")不存在，请先恢复该学生");
        }
        if (!clubRepository.existsById(h.getClubId())) {
            throw new RuntimeException("关联的社团(ID=" + h.getClubId() + ")不存在，请先恢复该社团");
        }
        if (memberRepository.existsByStudentIdAndClubId(h.getStudentId(), h.getClubId())) {
            throw new RuntimeException("该成员关系已存在，无需重复恢复");
        }

        // 使用原生 SQL 保留原始 ID
        em.createNativeQuery(
            "INSERT INTO member (id, student_id, club_id, role, join_date, create_time, update_time) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)")
            .setParameter(1, h.getMemberId())
            .setParameter(2, h.getStudentId())
            .setParameter(3, h.getClubId())
            .setParameter(4, h.getRole())
            .setParameter(5, h.getJoinDate())
            .setParameter(6, h.getOriginalCreateTime())
            .setParameter(7, h.getOriginalUpdateTime())
            .executeUpdate();

        memberHistoryRepository.delete(h);
    }
}
