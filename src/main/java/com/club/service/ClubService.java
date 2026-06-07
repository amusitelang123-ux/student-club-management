package com.club.service;

import com.club.entity.Club;
import com.club.entity.ClubHistory;
import com.club.entity.Member;
import com.club.entity.MemberHistory;
import com.club.repository.ClubHistoryRepository;
import com.club.repository.ClubRepository;
import com.club.repository.MemberHistoryRepository;
import com.club.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClubService {

    private final ClubRepository clubRepository;
    private final ClubHistoryRepository clubHistoryRepository;
    private final MemberRepository memberRepository;
    private final MemberHistoryRepository memberHistoryRepository;

    public ClubService(ClubRepository clubRepository,
                       ClubHistoryRepository clubHistoryRepository,
                       MemberRepository memberRepository,
                       MemberHistoryRepository memberHistoryRepository) {
        this.clubRepository = clubRepository;
        this.clubHistoryRepository = clubHistoryRepository;
        this.memberRepository = memberRepository;
        this.memberHistoryRepository = memberHistoryRepository;
    }

    public List<Club> findAll() {
        return clubRepository.findAll();
    }

    public Optional<Club> findById(Long id) {
        return clubRepository.findById(id);
    }

    public List<Club> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return clubRepository.findAll();
        }
        return clubRepository.findByNameContainingOrClubNoContaining(keyword, keyword);
    }

    public Club save(Club club) {
        return clubRepository.save(club);
    }

    public Club update(Long id, Club updated) {
        Club c = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("社团不存在"));
        c.setName(updated.getName());
        c.setDescription(updated.getDescription());
        c.setFounder(updated.getFounder());
        return clubRepository.save(c);
    }

    @Transactional
    public void delete(Long id, String deletedBy) {
        Club c = clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("社团不存在"));

        // 先删除该社团的所有成员记录（写入历史表）
        List<Member> members = memberRepository.findByClubId(id);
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

        ClubHistory history = new ClubHistory();
        history.setClubId(c.getId());
        history.setClubNo(c.getClubNo());
        history.setName(c.getName());
        history.setDescription(c.getDescription());
        history.setFounder(c.getFounder());
        history.setOriginalCreateTime(c.getCreateTime());
        history.setOriginalUpdateTime(c.getUpdateTime());
        history.setDeletedBy(deletedBy);
        clubHistoryRepository.save(history);

        clubRepository.delete(c);
    }
}
