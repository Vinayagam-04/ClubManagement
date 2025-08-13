package com.student.clubportal.controller;

import com.student.clubportal.entity.Club;
import com.student.clubportal.entity.User;
import com.student.clubportal.dto.ClubDTO;
import com.student.clubportal.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    // User Management
    @GetMapping("/users")
    public ResponseEntity<List<User>> listUsers() {
        List<User> users = adminService.listUsers();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        // Encode the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User created = adminService.createUser(user);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        // Don't update password in this endpoint for security
        user.setId(id);
        User updated = adminService.updateUser(user);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // Club Management
    @PostMapping("/clubs")
    public ResponseEntity<Club> createClub(@RequestBody Club club) {
        Club created = adminService.createClub(club);
        return ResponseEntity.ok(created);
    }

    @DeleteMapping("/clubs/{id}")
    public ResponseEntity<?> deleteClub(@PathVariable Long id) {
        adminService.deleteClub(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/clubs/{id}")
    public ResponseEntity<Club> updateClub(@PathVariable Long id, @RequestBody ClubDTO clubDTO) {
        Club club = new Club();
        club.setId(id);
        club.setName(clubDTO.getName());
        club.setDescription(clubDTO.getDescription());
        
        // Set leader if provided
        if (clubDTO.getLeaderId() != null) {
            User leader = adminService.getUserById(clubDTO.getLeaderId());
            club.setLeader(leader);
        }
        
        Club updated = adminService.updateClub(club);
        return ResponseEntity.ok(updated);
    }
}
