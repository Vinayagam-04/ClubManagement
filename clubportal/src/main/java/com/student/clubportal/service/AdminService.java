package com.student.clubportal.service;

import com.student.clubportal.entity.Club;
import com.student.clubportal.entity.User;
import com.student.clubportal.entity.Membership;
import com.student.clubportal.entity.Activity;
import com.student.clubportal.entity.ChatMessageEntity;

import com.student.clubportal.repository.ClubRepository;
import com.student.clubportal.repository.UserRepository;
import com.student.clubportal.repository.MembershipRepository;
import com.student.clubportal.repository.ActivityRepository;
import com.student.clubportal.repository.ChatMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;
import java.lang.RuntimeException;

@Service
@Transactional
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClubRepository clubRepository;
    
    @Autowired
    private MembershipRepository membershipRepository;
    
    @Autowired
    private ActivityRepository activityRepository;
    
    @Autowired
    private ChatMessageRepository chatMessageRepository;

    public List<User> listUsers() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
        // password encoding should be applied before save (handled by controller or elsewhere)
        return userRepository.save(user);
    }

    public User updateUser(User user) {
        // Ensure the user exists
        if (!userRepository.existsById(user.getId())) {
            throw new RuntimeException("User not found with id: " + user.getId());
        }
        return userRepository.save(user);
    }

    public Club createClub(Club club) {
        // If leader is provided, fetch the existing user from database
        if (club.getLeader() != null && club.getLeader().getId() != null) {
            User existingLeader = userRepository.findById(club.getLeader().getId())
                    .orElseThrow(() -> new RuntimeException("Leader user not found with id: " + club.getLeader().getId()));
            club.setLeader(existingLeader);
        }
        return clubRepository.save(club);
    }

    public Club updateClub(Club club) {
        // Ensure the club exists
        if (!clubRepository.existsById(club.getId())) {
            throw new RuntimeException("Club not found with id: " + club.getId());
        }
        
        // If leader is provided, fetch the existing user from database
        if (club.getLeader() != null && club.getLeader().getId() != null) {
            User existingLeader = userRepository.findById(club.getLeader().getId())
                    .orElseThrow(() -> new RuntimeException("Leader user not found with id: " + club.getLeader().getId()));
            club.setLeader(existingLeader);
        }
        
        return clubRepository.save(club);
    }

    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    public void deleteClub(Long clubId) {
        // Check if club exists
        if (!clubRepository.existsById(clubId)) {
            throw new RuntimeException("Club not found with id: " + clubId);
        }
        
        // Delete the club - let the cascade handle related entities
        clubRepository.deleteById(clubId);
    }

    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
    }
}
