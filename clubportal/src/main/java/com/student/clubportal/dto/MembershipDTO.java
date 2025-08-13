package com.student.clubportal.dto;

public class MembershipDTO {
    private Long id;
    private Long userId;
    private Long clubId;
    private String status; // e.g., PENDING, APPROVED

    public MembershipDTO() {}

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getClubId() { return clubId; }
    public void setClubId(Long clubId) { this.clubId = clubId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
