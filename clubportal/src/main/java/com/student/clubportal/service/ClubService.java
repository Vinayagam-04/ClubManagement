package com.student.clubportal.service;

import com.student.clubportal.entity.Club;
import com.student.clubportal.entity.User;
import com.student.clubportal.exception.ResourceNotFoundException;
import com.student.clubportal.repository.ClubRepository;
import com.student.clubportal.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ClubService {

    @Autowired
    private ClubRepository clubRepository;

    @Autowired
    private UserRepository userRepository;

    public Page<Club> listClubs(Pageable pageable) {
        return clubRepository.findAll(pageable);
    }

    public Club createClub(Club club, Long leaderId) {
        if (leaderId != null) {
            User leader = userRepository.findById(leaderId)
                    .orElseThrow(() -> new ResourceNotFoundException("Leader not found"));
            club.setLeader(leader);
        }
        return clubRepository.save(club);
    }

    public Club updateClub(Long clubId, Club payload) {
        Club c = clubRepository.findById(clubId)
                .orElseThrow(() -> new ResourceNotFoundException("Club not found"));
        c.setName(payload.getName());
        c.setDescription(payload.getDescription());
        
        // Preserve the existing leader if not changing
        if (payload.getLeader() != null && payload.getLeader().getId() != null) {
            User leader = userRepository.findById(payload.getLeader().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Leader not found"));
            c.setLeader(leader);
        }
        
        return clubRepository.save(c);
    }

    public void deleteClub(Long clubId) {
        clubRepository.deleteById(clubId);
    }

    public Club getClub(Long id) {
        return clubRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Club not found"));
    }
}
