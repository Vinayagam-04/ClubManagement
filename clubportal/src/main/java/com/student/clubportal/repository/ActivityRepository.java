package com.student.clubportal.repository;

import com.student.clubportal.entity.Activity;
import com.student.clubportal.entity.Club;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
    Page<Activity> findByClubId(Long clubId, Pageable pageable);
    List<Activity> findByClubId(Long clubId);
    void deleteByClub(Club club);
}
