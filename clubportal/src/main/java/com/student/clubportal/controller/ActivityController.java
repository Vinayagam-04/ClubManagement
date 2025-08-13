package com.student.clubportal.controller;

import com.student.clubportal.dto.ActivityDTO;
import com.student.clubportal.entity.Activity;
import com.student.clubportal.mapper.DtoMappers;
import com.student.clubportal.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @GetMapping("/club/{clubId}")
    public ResponseEntity<?> listActivities(@PathVariable Long clubId,
                                            @RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "10") int size) {
        var p = activityService.listActivitiesByClub(clubId, PageRequest.of(page, size));
        if (p.isEmpty()) {
            return ResponseEntity.ok(List.of());
        }
        List<ActivityDTO> dtos = p.stream().map(DtoMappers::toActivityDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/club/{clubId}")
    public ResponseEntity<ActivityDTO> createActivity(@PathVariable Long clubId, @RequestBody ActivityDTO payload) {
        Activity a = new Activity();
        a.setTitle(payload.getTitle());
        a.setDescription(payload.getDescription());
        a.setDate(payload.getDate());
        Activity created = activityService.createActivity(clubId, a);
        return ResponseEntity.ok(DtoMappers.toActivityDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ActivityDTO> updateActivity(@PathVariable Long id, @RequestBody ActivityDTO payload) {
        Activity a = new Activity();
        a.setTitle(payload.getTitle());
        a.setDescription(payload.getDescription());
        a.setDate(payload.getDate());
        Activity updated = activityService.updateActivity(id, a);
        return ResponseEntity.ok(DtoMappers.toActivityDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteActivity(@PathVariable Long id) {
        activityService.deleteActivity(id);
        return ResponseEntity.noContent().build();
    }
}
