package com.student.clubportal.repository;

import com.student.clubportal.entity.Club;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClubRepository extends JpaRepository<Club, Long> {
    Page<Club> findAll(Pageable pageable);
}
