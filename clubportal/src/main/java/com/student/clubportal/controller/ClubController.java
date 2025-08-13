package com.student.clubportal.controller;

import com.student.clubportal.dto.ClubDTO;
import com.student.clubportal.entity.Club;
import com.student.clubportal.mapper.DtoMappers;
import com.student.clubportal.service.ClubService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

    @Autowired
    private ClubService clubService;

    @GetMapping
    public ResponseEntity<?> listClubs(@RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        Page<Club> clubs = clubService.listClubs(PageRequest.of(page, size));
        if (clubs.isEmpty()) {
            return ResponseEntity.ok(List.of());
        }
        List<ClubDTO> dto = clubs.stream().map(DtoMappers::toClubDto).collect(Collectors.toList());
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClubDTO> getClub(@PathVariable Long id) {
        Club c = clubService.getClub(id);
        return ResponseEntity.ok(DtoMappers.toClubDto(c));
    }

    @PostMapping
    public ResponseEntity<ClubDTO> createClub(@RequestBody ClubDTO payload) {
        Club c = new Club();
        c.setName(payload.getName());
        c.setDescription(payload.getDescription());
        Club saved = clubService.createClub(c, payload.getLeaderId());
        return ResponseEntity.ok(DtoMappers.toClubDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClubDTO> updateClub(@PathVariable Long id, @RequestBody ClubDTO payload) {
        Club c = new Club();
        c.setName(payload.getName());
        c.setDescription(payload.getDescription());
        Club updated = clubService.updateClub(id, c);
        return ResponseEntity.ok(DtoMappers.toClubDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClub(@PathVariable Long id) {
        clubService.deleteClub(id);
        return ResponseEntity.noContent().build();
    }
}
