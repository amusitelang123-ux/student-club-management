package com.club.dto;

import com.club.entity.Member;

import java.time.LocalDate;

public class MemberVO {
    private Long id;
    private Long studentId;
    private String studentNo;
    private String studentName;
    private Long clubId;
    private String clubNo;
    private String clubName;
    private String role;
    private LocalDate joinDate;

    public static MemberVO from(Member m) {
        MemberVO vo = new MemberVO();
        vo.id = m.getId();
        vo.studentId = m.getStudent().getId();
        vo.studentNo = m.getStudent().getStudentNo();
        vo.studentName = m.getStudent().getName();
        vo.clubId = m.getClub().getId();
        vo.clubNo = m.getClub().getClubNo();
        vo.clubName = m.getClub().getName();
        vo.role = m.getRole();
        vo.joinDate = m.getJoinDate();
        return vo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public Long getClubId() { return clubId; }
    public void setClubId(Long clubId) { this.clubId = clubId; }

    public String getClubNo() { return clubNo; }
    public void setClubNo(String clubNo) { this.clubNo = clubNo; }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
}
