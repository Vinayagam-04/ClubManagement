package com.student.clubportal.mapper;

import com.student.clubportal.dto.*;
import com.student.clubportal.entity.*;

import java.util.stream.Collectors;

public class DtoMappers {

    public static UserDTO toUserDto(User u) {
        UserDTO dto = new UserDTO();
        dto.setId(u.getId());
        dto.setUsername(u.getUsername());
        dto.setEmail(u.getEmail());
        dto.setRole(u.getRole().name());
        return dto;
    }

    public static ClubDTO toClubDto(Club c) {
        ClubDTO dto = new ClubDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setDescription(c.getDescription());
        dto.setLeaderId(c.getLeader() != null ? c.getLeader().getId() : null);
        
        // Calculate member count (only approved memberships)
        int memberCount = (int) c.getMemberships().stream()
            .filter(membership -> membership.getStatus() == MembershipStatus.APPROVED)
            .count();
        dto.setMemberCount(memberCount);
        
        return dto;
    }

    public static ActivityDTO toActivityDto(Activity a) {
        ActivityDTO dto = new ActivityDTO();
        dto.setId(a.getId());
        dto.setClubId(a.getClub().getId());
        dto.setTitle(a.getTitle());
        dto.setDescription(a.getDescription());
        dto.setDate(a.getDate());
        return dto;
    }

    public static MembershipDTO toMembershipDto(Membership m) {
        MembershipDTO dto = new MembershipDTO();
        dto.setId(m.getId());
        dto.setUserId(m.getUser().getId());
        dto.setClubId(m.getClub().getId());
        dto.setStatus(m.getStatus().name());
        return dto;
    }
}
