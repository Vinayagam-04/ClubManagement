package com.student.clubportal.service;

import com.student.clubportal.entity.*;
import com.student.clubportal.exception.BadRequestException;
import com.student.clubportal.exception.ResourceNotFoundException;
import com.student.clubportal.repository.MembershipRepository;
import com.student.clubportal.repository.ClubRepository;
import com.student.clubportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.Optional;

@Service
@Transactional
public class MembershipService {

    @Autowired
    private MembershipRepository membershipRepository;

    @Autowired
    private ClubRepository clubRepository;

    @Autowired
    private UserRepository userRepository;

    public Membership joinClub(Long userId, Long clubId) {
        User u = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Club c = clubRepository.findById(clubId).orElseThrow(() -> new ResourceNotFoundException("Club not found"));

        Optional<Membership> existing = membershipRepository.findByUserAndClub(u, c);
        if (existing.isPresent()) {
            throw new BadRequestException("Already a member of this club");
        }

        Membership m = new Membership();
        m.setUser(u);
        m.setClub(c);
        m.setStatus(MembershipStatus.APPROVED); // or PENDING based on business rules
        return membershipRepository.save(m);
    }

    public void leaveClub(Long userId, Long clubId) {
        User u = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Club c = clubRepository.findById(clubId).orElseThrow(() -> new ResourceNotFoundException("Club not found"));

        Membership m = membershipRepository.findByUserAndClub(u, c)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found"));
        membershipRepository.delete(m);
    }
}
