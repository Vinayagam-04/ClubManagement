package com.student.clubportal.repository;

import com.student.clubportal.entity.Membership;
import com.student.clubportal.entity.User;
import com.student.clubportal.entity.Club;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface MembershipRepository extends JpaRepository<Membership, Long> {
    Optional<Membership> findByUserAndClub(User user, Club club);
    List<Membership> findByClubId(Long clubId);
    void deleteByClub(Club club);
}
