package com.student.clubportal.controller;

import com.student.clubportal.dto.MembershipDTO;
import com.student.clubportal.entity.Membership;
import com.student.clubportal.mapper.DtoMappers;
import com.student.clubportal.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/memberships")
public class MembershipController {

    @Autowired
    private MembershipService membershipService;

    @PostMapping
    public ResponseEntity<MembershipDTO> joinClub(@RequestParam Long userId, @RequestParam Long clubId) {
        Membership m = membershipService.joinClub(userId, clubId);
        return ResponseEntity.ok(DtoMappers.toMembershipDto(m));
    }

    @DeleteMapping
    public ResponseEntity<?> leaveClub(@RequestParam Long userId, @RequestParam Long clubId) {
        membershipService.leaveClub(userId, clubId);
        return ResponseEntity.noContent().build();
    }
}
