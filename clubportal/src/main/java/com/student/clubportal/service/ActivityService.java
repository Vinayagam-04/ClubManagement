package com.student.clubportal.service;

import com.student.clubportal.entity.Activity;
import com.student.clubportal.entity.Club;
import com.student.clubportal.exception.BadRequestException;
import com.student.clubportal.exception.ResourceNotFoundException;
import com.student.clubportal.repository.ActivityRepository;
import com.student.clubportal.repository.ClubRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ActivityService {

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private ClubRepository clubRepository;

    public Page<Activity> listActivitiesByClub(Long clubId, Pageable pageable) {
        return activityRepository.findByClubId(clubId, pageable);
    }

    public Activity createActivity(Long clubId, Activity activity) {
        Club club = clubRepository.findById(clubId).orElseThrow(() -> new ResourceNotFoundException("Club not found"));
        if (activity.getTitle() == null || activity.getTitle().isBlank()) {
            throw new BadRequestException("Activity title is required");
        }
        activity.setClub(club);
        return activityRepository.save(activity);
    }

    public Activity updateActivity(Long activityId, Activity payload) {
        Activity a = activityRepository.findById(activityId).orElseThrow(() -> new ResourceNotFoundException("Activity not found"));
        a.setTitle(payload.getTitle());
        a.setDescription(payload.getDescription());
        a.setDate(payload.getDate());
        return activityRepository.save(a);
    }

    public void deleteActivity(Long activityId) {
        activityRepository.deleteById(activityId);
    }
}
