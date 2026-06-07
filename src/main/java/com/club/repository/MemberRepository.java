package com.club.repository;

import com.club.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByStudentId(Long studentId);
    List<Member> findByClubId(Long clubId);
    boolean existsByStudentIdAndClubId(Long studentId, Long clubId);

    @Query("SELECT m FROM Member m JOIN m.student s JOIN m.club c " +
           "WHERE s.name LIKE %:kw% OR s.studentNo LIKE %:kw% OR c.name LIKE %:kw% OR c.clubNo LIKE %:kw%")
    List<Member> search(@Param("kw") String keyword);
}
