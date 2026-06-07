package com.club.repository;

import com.club.entity.Club;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClubRepository extends JpaRepository<Club, Long> {
    Optional<Club> findByClubNo(String clubNo);
    boolean existsByClubNo(String clubNo);
    List<Club> findByNameContainingOrClubNoContaining(String name, String clubNo);
}
