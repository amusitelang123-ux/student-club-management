package com.club.service;

import com.club.dto.MemberVO;
import com.club.entity.Club;
import com.club.entity.Member;
import com.club.entity.MemberHistory;
import com.club.entity.Student;
import com.club.repository.ClubRepository;
import com.club.repository.MemberHistoryRepository;
import com.club.repository.MemberRepository;
import com.club.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final MemberHistoryRepository memberHistoryRepository;
    private final StudentRepository studentRepository;
    private final ClubRepository clubRepository;

    public MemberService(MemberRepository memberRepository,
                         MemberHistoryRepository memberHistoryRepository,
                         StudentRepository studentRepository,
                         ClubRepository clubRepository) {
        this.memberRepository = memberRepository;
        this.memberHistoryRepository = memberHistoryRepository;
        this.studentRepository = studentRepository;
        this.clubRepository = clubRepository;
    }

    @Transactional(readOnly = true)
    public List<MemberVO> findAllVO() {
        return memberRepository.findAll().stream().map(MemberVO::from).toList();
    }

    @Transactional(readOnly = true)
    public Optional<Member> findById(Long id) {
        return memberRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<MemberVO> findByStudentIdVO(Long studentId) {
        return memberRepository.findByStudentId(studentId).stream().map(MemberVO::from).toList();
    }

    @Transactional(readOnly = true)
    public List<MemberVO> searchVO(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAllVO();
        }
        return memberRepository.search(keyword).stream().map(MemberVO::from).toList();
    }

    @Transactional(readOnly = true)
    public List<MemberVO> findByClubIdVO(Long clubId) {
        return memberRepository.findByClubId(clubId).stream().map(MemberVO::from).toList();
    }

    @Transactional
    public MemberVO join(Long studentId, Long clubId, String role) {
        if (memberRepository.existsByStudentIdAndClubId(studentId, clubId)) {
            throw new RuntimeException("该学生已加入此社团");
        }
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("学生不存在"));
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new RuntimeException("社团不存在"));

        Member member = new Member();
        member.setStudent(student);
        member.setClub(club);
        member.setRole(role != null ? role : "member");
        member.setJoinDate(java.time.LocalDate.now());
        Member saved = memberRepository.save(member);
        return MemberVO.from(saved);
    }

    @Transactional
    public MemberVO updateRole(Long id, String role) {
        Member m = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("成员记录不存在"));
        m.setRole(role);
        Member saved = memberRepository.save(m);
        return MemberVO.from(saved);
    }

    @Transactional
    public void delete(Long id, String deletedBy) {
        Member m = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("成员记录不存在"));

        MemberHistory history = new MemberHistory();
        history.setMemberId(m.getId());
        history.setStudentId(m.getStudent().getId());
        history.setClubId(m.getClub().getId());
        history.setRole(m.getRole());
        history.setJoinDate(m.getJoinDate());
        history.setOriginalCreateTime(m.getCreateTime());
        history.setOriginalUpdateTime(m.getUpdateTime());
        history.setDeletedBy(deletedBy);
        memberHistoryRepository.save(history);

        memberRepository.delete(m);
    }
}
