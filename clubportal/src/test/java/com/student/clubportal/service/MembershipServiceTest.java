package com.student.clubportal.service;

import com.student.clubportal.entity.*;
import com.student.clubportal.exception.ResourceNotFoundException;
import com.student.clubportal.repository.ClubRepository;
import com.student.clubportal.repository.MembershipRepository;
import com.student.clubportal.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MembershipServiceTest {

    @Mock
    private MembershipRepository membershipRepository;

    @Mock
    private ClubRepository clubRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private MembershipService membershipService;

    private User user;
    private Club club;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(1L);
        club = new Club();
        club.setId(1L);
    }

    @Test
    void joinClub_success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(clubRepository.findById(1L)).thenReturn(Optional.of(club));
        when(membershipRepository.findByUserAndClub(user, club)).thenReturn(Optional.empty());

        Membership membership = new Membership();
        membership.setId(1L);
        membership.setUser(user);
        membership.setClub(club);

        when(membershipRepository.save(any(Membership.class))).thenReturn(membership);

        Membership result = membershipService.joinClub(1L, 1L);
        assertEquals(1L, result.getId());
        assertEquals(user, result.getUser());
    }

    @Test
    void joinClub_userNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> membershipService.joinClub(1L, 1L));
    }
}
