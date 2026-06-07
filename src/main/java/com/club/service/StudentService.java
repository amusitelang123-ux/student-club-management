package com.club.service;

import com.club.entity.Member;
import com.club.entity.MemberHistory;
import com.club.entity.Student;
import com.club.entity.StudentHistory;
import com.club.repository.MemberHistoryRepository;
import com.club.repository.MemberRepository;
import com.club.repository.StudentHistoryRepository;
import com.club.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentHistoryRepository studentHistoryRepository;
    private final MemberRepository memberRepository;
    private final MemberHistoryRepository memberHistoryRepository;

    public StudentService(StudentRepository studentRepository,
                          StudentHistoryRepository studentHistoryRepository,
                          MemberRepository memberRepository,
                          MemberHistoryRepository memberHistoryRepository) {
        this.studentRepository = studentRepository;
        this.studentHistoryRepository = studentHistoryRepository;
        this.memberRepository = memberRepository;
        this.memberHistoryRepository = memberHistoryRepository;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> findByStudentNo(String studentNo) {
        return studentRepository.findByStudentNo(studentNo);
    }

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    public Student update(Long id, Student updated) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("学生不存在"));
        s.setName(updated.getName());
        s.setGender(updated.getGender());
        s.setPhone(updated.getPhone());
        s.setEmail(updated.getEmail());
        s.setClassName(updated.getClassName());
        if (updated.getPassword() != null && !updated.getPassword().isEmpty()) {
            s.setPassword(updated.getPassword());
        }
        return studentRepository.save(s);
    }

    @Transactional
    public void delete(Long id, String deletedBy) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("学生不存在"));

        // 先删除该学生的所有成员记录（写入历史表）
        List<Member> members = memberRepository.findByStudentId(id);
        for (Member m : members) {
            MemberHistory mh = new MemberHistory();
            mh.setMemberId(m.getId());
            mh.setStudentId(m.getStudent().getId());
            mh.setClubId(m.getClub().getId());
            mh.setRole(m.getRole());
            mh.setJoinDate(m.getJoinDate());
            mh.setOriginalCreateTime(m.getCreateTime());
            mh.setOriginalUpdateTime(m.getUpdateTime());
            mh.setDeletedBy(deletedBy);
            memberHistoryRepository.save(mh);
            memberRepository.delete(m);
        }

        StudentHistory history = new StudentHistory();
        history.setStudentId(s.getId());
        history.setStudentNo(s.getStudentNo());
        history.setName(s.getName());
        history.setPassword(s.getPassword());
        history.setGender(s.getGender());
        history.setPhone(s.getPhone());
        history.setEmail(s.getEmail());
        history.setClassName(s.getClassName());
        history.setOriginalCreateTime(s.getCreateTime());
        history.setOriginalUpdateTime(s.getUpdateTime());
        history.setDeletedBy(deletedBy);
        studentHistoryRepository.save(history);

        studentRepository.delete(s);
    }

    public List<Student> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return studentRepository.findAll();
        }
        return studentRepository.findByNameContainingOrStudentNoContaining(keyword, keyword);
    }

    public Student login(String studentNo, String password) {
        return studentRepository.findByStudentNo(studentNo)
                .filter(s -> s.getPassword().equals(password))
                .orElse(null);
    }
}
